package semantico;

import ast.Instruccion;
import ast.instrucciones.DefinicionClase;
import ast.instrucciones.ImportarArchivo;
import ast.piglatin.PigLatinCustomVisitor;
import ast.y.LenguajeYCustomVisitor;
import ast.zetariano.ZetarianoCustomVisitor;
import errores.GestorErrores;
import errores.TipoError;
import gramaticas.pigLatin.PigLatinLexer;
import gramaticas.pigLatin.PigLatinParser;
import gramaticas.y.LenguajeYLexer;
import gramaticas.y.LenguajeYParser;
import gramaticas.zetariano.ZetarianoLexer;
import gramaticas.zetariano.ZetarianoParser;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.*;
import java.util.function.Consumer;

public class ResolutorModulos {

    // Parsea un archivo (.pig, .z o .y) conectando los error listeners ANTES de invocar al parser.
    @SuppressWarnings("unchecked")
    public static List<Instruccion> parsearArchivo(File archivo) {
        try {
            String codigo = Files.readString(archivo.toPath());
            GestorErrores.getInstancia().setArchivoActual(archivo.getName());
            CharStream input = CharStreams.fromString(codigo);

            BaseErrorListener errorListener = new BaseErrorListener() {
                @Override
                public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
                                        int line, int charPositionInLine, String msg, RecognitionException e) {
                    GestorErrores.getInstancia().agregarError(
                            TipoError.SINTACTICO, msg, line, charPositionInLine, archivo.getName()
                    );
                }
            };

            String nombre = archivo.getName().toLowerCase();
            if (nombre.endsWith(".pig")) {
                PigLatinLexer lexer = new PigLatinLexer(input);
                lexer.removeErrorListeners();
                lexer.addErrorListener(errorListener);
                PigLatinParser parser = new PigLatinParser(new CommonTokenStream(lexer));
                parser.removeErrorListeners();
                parser.addErrorListener(errorListener);
                ParseTree arbol = parser.programa();
                if (parser.getNumberOfSyntaxErrors() > 0) return null;
                return (List<Instruccion>) new PigLatinCustomVisitor().visit(arbol);
            } else if (nombre.endsWith(".z")) {
                ZetarianoLexer lexer = new ZetarianoLexer(input);
                lexer.removeErrorListeners();
                lexer.addErrorListener(errorListener);
                ZetarianoParser parser = new ZetarianoParser(new CommonTokenStream(lexer));
                parser.removeErrorListeners();
                parser.addErrorListener(errorListener);
                ParseTree arbol = parser.programa();
                if (parser.getNumberOfSyntaxErrors() > 0) return null;
                return (List<Instruccion>) new ZetarianoCustomVisitor().visit(arbol);
            } else if (nombre.endsWith(".y")) {
                LenguajeYLexer lexer = new LenguajeYLexer(input);
                lexer.removeErrorListeners();
                lexer.addErrorListener(errorListener);
                LenguajeYParser parser = new LenguajeYParser(new CommonTokenStream(lexer));
                parser.removeErrorListeners();
                parser.addErrorListener(errorListener);
                ParseTree arbol = parser.programa();
                if (parser.getNumberOfSyntaxErrors() > 0) return null;
                return (List<Instruccion>) new LenguajeYCustomVisitor().visit(arbol);
            } else {
                GestorErrores.getInstancia().agregarError(
                        TipoError.SEMANTICO, "Extensión de archivo no soportada: " + archivo.getName(), 0, 0, archivo.getName()
                );
                return null;
            }
        } catch (IOException ex) {
            GestorErrores.getInstancia().agregarError(
                    TipoError.SEMANTICO, "Error al leer archivo '" + archivo.getName() + "': " + ex.getMessage(), 0, 0, archivo.getName()
            );
            return null;
        }
    }

    // Resuelve todas las dependencias (directas, transitivas entre .z y comodines .*) parte de .pig ordena por herencia
    public static List<Instruccion> resolverProyecto(File archivoPrincipal, File directorioRaiz, Consumer<String> logger) {
        List<Instruccion> astPrincipal = parsearArchivo(archivoPrincipal);
        if (astPrincipal == null) {
            return null;
        }

        Set<String> archivosProcesados = new HashSet<>();
        archivosProcesados.add(obtenerRutaCanonica(archivoPrincipal));

        Queue<File> colaPendientes = new ArrayDeque<>();
        List<Instruccion> astDependencias = new ArrayList<>();

        encolarImportaciones(astPrincipal, archivoPrincipal, directorioRaiz, archivosProcesados, colaPendientes, logger);

        while (!colaPendientes.isEmpty()) {
            File archivoDep = colaPendientes.poll();
            List<Instruccion> astDep = parsearArchivo(archivoDep);
            if (astDep == null) continue;

            astDependencias.addAll(astDep);

            // Resuelve importaciones transitivas (.z -> .z y .*) y clases padre del mismo paquete
            if (archivoDep.getName().toLowerCase().endsWith(".z")) {
                validarPaqueteContraUbicacion(astDep, archivoDep, directorioRaiz, archivoPrincipal.getParentFile());
                encolarImportaciones(astDep, archivoDep, directorioRaiz, archivosProcesados, colaPendientes, logger);
                encolarPadresMismoPaquete(astDep, archivoDep, archivosProcesados, colaPendientes, logger);
            }
        }

        List<DefinicionClase> clases = new ArrayList<>();
        List<Instruccion> resto = new ArrayList<>();

        for (Instruccion inst : astDependencias) {
            if (inst instanceof DefinicionClase) {
                clases.add((DefinicionClase) inst);
            } else if (!(inst instanceof ImportarArchivo)) {
                resto.add(inst);
            }
        }
        for (Instruccion inst : astPrincipal) {
            if (inst instanceof DefinicionClase) {
                clases.add((DefinicionClase) inst);
            } else if (!(inst instanceof ImportarArchivo)) {
                resto.add(inst);
            }
        }

        List<DefinicionClase> clasesOrdenadas = ordenarClasesPorHerencia(clases);

        List<Instruccion> astGlobal = new ArrayList<>();
        astGlobal.addAll(clasesOrdenadas);
        astGlobal.addAll(resto);
        return astGlobal;
    }

    private static void encolarImportaciones(List<Instruccion> ast, File archivoOrigen, File directorioRaiz,
                                             Set<String> procesados, Queue<File> cola, Consumer<String> logger) {
        boolean origenEsZ = archivoOrigen.getName().toLowerCase().endsWith(".z");

        for (Instruccion inst : ast) {
            if (!(inst instanceof ImportarArchivo)) continue;
            ImportarArchivo imp = (ImportarArchivo) inst;
            String ruta = imp.rutaRelativa;

            // Importación con comodín
            if (ruta.endsWith(File.separator + "*") || ruta.endsWith("/*")) {
                String dirRel = ruta.substring(0, ruta.length() - 2);
                File carpeta = resolverArchivoODirectorio(directorioRaiz, archivoOrigen.getParentFile(), dirRel);
                if (carpeta == null || !carpeta.isDirectory()) {
                    GestorErrores.getInstancia().agregarError(
                            TipoError.SEMANTICO,
                            "No se encontró el paquete importado: " + ruta,
                            imp.linea, imp.columna, archivoOrigen.getName()
                    );
                    continue;
                }

                File[] hijos = carpeta.listFiles((dir, name) -> name.toLowerCase().endsWith(".z"));
                if (hijos != null) {
                    Arrays.sort(hijos, Comparator.comparing(File::getName));
                    for (File archivoZ : hijos) {
                        agregarSiNoProcesado(archivoZ, procesados, cola, logger);
                    }
                }
                continue;
            }

            // archivos .z solo pueden importar otros .z
            if (origenEsZ && !ruta.toLowerCase().endsWith(".z")) {
                GestorErrores.getInstancia().agregarError(
                        TipoError.SEMANTICO,
                        "Un archivo Zetariano (.z) solo puede importar otros archivos .z: " + ruta,
                        imp.linea, imp.columna, archivoOrigen.getName()
                );
                continue;
            }

            File archivoDep = resolverArchivoODirectorio(directorioRaiz, archivoOrigen.getParentFile(), ruta);
            if (archivoDep == null || !archivoDep.isFile()) {
                GestorErrores.getInstancia().agregarError(
                        TipoError.SEMANTICO,
                        "No se encontró el módulo importado: " + ruta,
                        imp.linea, imp.columna, archivoOrigen.getName()
                );
                continue;
            }

            agregarSiNoProcesado(archivoDep, procesados, cola, logger);
        }
    }

    private static void encolarPadresMismoPaquete(List<Instruccion> ast, File archivoOrigen,
                                                  Set<String> procesados, Queue<File> cola, Consumer<String> logger) {
        Set<String> clasesEnArchivo = new HashSet<>();
        for (Instruccion inst : ast) {
            if (inst instanceof DefinicionClase) {
                clasesEnArchivo.add(((DefinicionClase) inst).nombreClase);
            }
        }

        File carpetaActual = archivoOrigen.getParentFile();
        if (carpetaActual == null) return;

        for (Instruccion inst : ast) {
            if (inst instanceof DefinicionClase) {
                DefinicionClase clase = (DefinicionClase) inst;
                if (clase.clasePadre != null && !clasesEnArchivo.contains(clase.clasePadre)) {
                    File posiblePadre = new File(carpetaActual, clase.clasePadre + ".z");
                    if (posiblePadre.isFile()) {
                        agregarSiNoProcesado(posiblePadre, procesados, cola, logger);
                    }
                }
            }
        }
    }

    private static File resolverArchivoODirectorio(File directorioRaiz, File carpetaOrigen, String rutaRelativa) {
        if (directorioRaiz != null) {
            File candidato = new File(directorioRaiz, rutaRelativa);
            if (candidato.exists()) return candidato;
        }
        if (carpetaOrigen != null) {
            File candidato = new File(carpetaOrigen, rutaRelativa);
            if (candidato.exists()) return candidato;
        }
        return null;
    }

    private static void agregarSiNoProcesado(File archivo, Set<String> procesados, Queue<File> cola, Consumer<String> logger) {
        String canonica = obtenerRutaCanonica(archivo);
        if (procesados.add(canonica)) {
            if (logger != null) {
                logger.accept("-> Vinculando dependencia: " + archivo.getName());
            }
            cola.add(archivo);
        }
    }

    // Valida que el 'package' declarado en un archivo .z coincida con su ubicación
    private static void validarPaqueteContraUbicacion(List<Instruccion> astDep, File archivoDep,
                                                      File directorioRaiz, File carpetaPrincipal) {
        DefinicionClase primeraClase = null;
        for (Instruccion inst : astDep) {
            if (inst instanceof DefinicionClase) {
                primeraClase = (DefinicionClase) inst;
                break;
            }
        }
        if (primeraClase == null || primeraClase.paquete == null || primeraClase.paquete.isEmpty()) {
            return;
        }

        String paqDeclarado = primeraClase.paquete;
        File carpetaArchivo = archivoDep.getParentFile();
        String paqDesdeRaiz = calcularPaqueteRelativo(directorioRaiz, carpetaArchivo);
        String paqDesdePrincipal = calcularPaqueteRelativo(carpetaPrincipal, carpetaArchivo);

        boolean coincideRaiz = paqDeclarado.equals(paqDesdeRaiz);
        boolean coincidePrincipal = paqDeclarado.equals(paqDesdePrincipal);
        if (!coincideRaiz && !coincidePrincipal) {
            String esperado = (paqDesdePrincipal != null) ? paqDesdePrincipal : paqDesdeRaiz;
            String esperadoTexto = (esperado == null || esperado.isEmpty())
                    ? "(raíz / sin paquete)"
                    : "'" + esperado + "'";
            GestorErrores.getInstancia().agregarError(
                    TipoError.SEMANTICO,
                    "El paquete declarado '" + paqDeclarado + "' no coincide con la ubicación del archivo '"
                            + archivoDep.getName() + "' en el árbol de trabajo (se esperaba: " + esperadoTexto + ").",
                    primeraClase.linea, primeraClase.columna, archivoDep.getName()
            );
        }
    }

    private static String calcularPaqueteRelativo(File base, File carpetaArchivo) {
        if (base == null || carpetaArchivo == null) return null;
        try {
            java.nio.file.Path pathBase = base.getCanonicalFile().toPath().normalize();
            java.nio.file.Path pathCarpeta = carpetaArchivo.getCanonicalFile().toPath().normalize();
            if (!pathCarpeta.startsWith(pathBase)) {
                return null;
            }
            java.nio.file.Path rel = pathBase.relativize(pathCarpeta);
            String texto = rel.toString();
            if (texto.isEmpty()) return "";
            return texto.replace(File.separatorChar, '.').replace('/', '.').replace('\\', '.');
        } catch (IOException e) {
            return null;
        }
    }

    private static String obtenerRutaCanonica(File archivo) {
        try {
            return archivo.getCanonicalPath();
        } catch (IOException e) {
            return archivo.getAbsolutePath();
        }
    }

    // Ordena las clases para que toda superclase se registre antes que sus subclases. Detecta herencia circular reportando error semántico.
    
    public static List<DefinicionClase> ordenarClasesPorHerencia(List<DefinicionClase> clases) {
        Map<String, DefinicionClase> porNombre = new LinkedHashMap<>();
        for (DefinicionClase c : clases) {
            porNombre.putIfAbsent(c.nombreClase, c);
        }

        List<DefinicionClase> resultado = new ArrayList<>();
        // 0 = no visitado, 1 = visitando (en pila), 2 = visitado
        Map<String, Integer> estado = new HashMap<>();

        for (DefinicionClase c : clases) {
            visitarClaseTopo(c, porNombre, estado, resultado);
        }
        return resultado;
    }

    private static void visitarClaseTopo(DefinicionClase clase, Map<String, DefinicionClase> porNombre,
                                         Map<String, Integer> estado, List<DefinicionClase> resultado) {
        int est = estado.getOrDefault(clase.nombreClase, 0);
        if (est == 2) return;
        if (est == 1) {
            GestorErrores.getInstancia().agregarError(
                    TipoError.SEMANTICO,
                    "Herencia circular detectada que involucra a la clase '" + clase.nombreClase + "'.",
                    clase.linea, clase.columna,
                    (clase.archivoOrigen != null) ? clase.archivoOrigen : GestorErrores.getInstancia().getArchivoActual()
            );
            return;
        }

        estado.put(clase.nombreClase, 1);

        if (clase.clasePadre != null && porNombre.containsKey(clase.clasePadre)) {
            visitarClaseTopo(porNombre.get(clase.clasePadre), porNombre, estado, resultado);
        }

        estado.put(clase.nombreClase, 2);
        resultado.add(clase);
    }
}
