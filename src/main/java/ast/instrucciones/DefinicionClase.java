package ast.instrucciones;

import ast.Instruccion;
import errores.GestorErrores;
import errores.TipoError;
import generador.GeneradorC3D;
import semantico.Simbolo;
import semantico.TablaSimbolos;

import java.util.ArrayList;
import java.util.List;

public class DefinicionClase extends Instruccion {
    public String nombreClase;
    public String clasePadre;
    public String visibilidad;
    public String paquete;
    public List<Instruccion> miembros;

    public DefinicionClase(String nombreClase, String clasePadre, String visibilidad, List<Instruccion> miembros, int linea, int columna) {
        super(linea, columna);
        this.nombreClase = nombreClase;
        this.clasePadre = clasePadre;
        this.visibilidad = visibilidad != null ? visibilidad : "default";
        this.miembros = miembros != null ? miembros : new ArrayList<>();
    }

    @Override
    public Object generar(TablaSimbolos entornoGlobal) {
        if (entornoGlobal.buscar(nombreClase) != null) {
            GestorErrores.getInstancia().agregarError(
                    TipoError.SEMANTICO, "La clase '" + nombreClase + "' ya ha sido definida.", linea, columna
            );
            return null;
        }

        Simbolo simClase = new Simbolo(nombreClase, "Objeto", "Clase", visibilidad, clasePadre);
        simClase.paquete = (this.paquete != null) ? this.paquete : "";
        simClase.clasePropietaria = nombreClase;
        TablaSimbolos entornoClase = new TablaSimbolos(entornoGlobal, "Clase_" + nombreClase);
        GeneradorC3D.getInstancia().guardarEntornoClase(nombreClase, entornoClase);
        GeneradorC3D.getInstancia().guardarDefinicionClase(nombreClase, this);

        // Slot 0 reservado para ID runtime (V-Table / polimorfismo); los atributos inician en offset 1
        int offsetAtributos = 1;
        List<String> vTableFirmas = new ArrayList<>();
        List<String> vTableEtiquetasC3D = new ArrayList<>();

        // HERENCIA: Copiar Atributos y V-Table del Padre
        if (clasePadre != null) {
            Simbolo simPadre = entornoGlobal.buscar(clasePadre);
            if (simPadre != null && "Clase".equals(simPadre.categoria)) {
                offsetAtributos = simPadre.tamano;
                simClase.parametros.addAll(simPadre.parametros);

                for (Simbolo paramPadre : simPadre.parametros) {
                    if (paramPadre.categoria.equals("Atributo")) {
                        entornoClase.tabla.put(paramPadre.id, paramPadre);
                    }
                }

                if (simPadre.vTableFirmas != null) {
                    vTableFirmas.addAll(simPadre.vTableFirmas);
                    vTableEtiquetasC3D.addAll(simPadre.vTableEtiquetasC3D);
                }
            } else {
                GestorErrores.getInstancia().agregarError(TipoError.SEMANTICO, "Clase padre '" + clasePadre + "' no encontrada antes de " + nombreClase, linea, columna);
            }
        }

        // Registrar Atributos Propios y construir V-Table (Polimorfismo + Sobrecarga)
        java.util.Set<String> atributosPropios = new java.util.HashSet<>();
        for (Instruccion miembro : miembros) {
            if (miembro instanceof DeclaracionAtributo) {
                DeclaracionAtributo attr = (DeclaracionAtributo) miembro;
                if (!atributosPropios.add(attr.idVariable)) {
                    GestorErrores.getInstancia().agregarError(
                            TipoError.SEMANTICO,
                            "Atributo duplicado: '" + attr.idVariable + "' ya ha sido definido en '" + nombreClase + "'.",
                            attr.linea, attr.columna
                    );
                    continue;
                }
                String tipoString = attr.tipoObjeto != null ? attr.tipoObjeto : attr.tipo.toString();
                Simbolo simAttr = new Simbolo(attr.idVariable, tipoString, "Atributo", attr.visibilidad, null);
                simAttr.clasePropietaria = nombreClase;

                if (attr.esArreglo) {
                    simAttr.dimensionesArreglo.add(-1);
                    semantico.TablaTipos.getInstancia().registrarTipoArreglo(tipoString, 1);
                }

                simAttr.direccionMemoria = offsetAtributos++;
                simClase.parametros.add(simAttr);
                entornoClase.tabla.put(simAttr.id, simAttr);
            }
            else if (miembro instanceof DefinicionMetodo) {
                DefinicionMetodo met = (DefinicionMetodo) miembro;
                String firmaMetodo = semantico.ValidadorAcceso.construirFirmaMetodo(met.idMetodo, met.parametros);
                String etiquetaC3D = nombreClase + "_" + firmaMetodo;

                if (entornoClase.buscarLocal(firmaMetodo) != null) {
                    GestorErrores.getInstancia().agregarError(
                            TipoError.SEMANTICO,
                            "Firma duplicada: '" + met.idMetodo + "' con los mismos parámetros ya está definido en la clase '" + nombreClase + "'.",
                            met.linea, met.columna
                    );
                    continue;
                }

                String tipoRetornoStr = (met.tipoObjetoRetorno != null) ? met.tipoObjetoRetorno : met.tipoRetorno.toString();
                Simbolo simMetodo = new Simbolo(met.idMetodo, tipoRetornoStr, "Metodo", met.visibilidad, null);
                simMetodo.firmaMetodo = firmaMetodo;
                simMetodo.clasePropietaria = nombreClase;
                if (met.retornaArreglo) {
                    simMetodo.dimensionesArreglo.add(-1);
                }

                // Pre-registrar firma de parámetros ('this' + parámetros formales) para soportar llamadas adelantadas y sobrecarga
                simMetodo.parametros.add(new Simbolo("this", nombreClase, "Variable"));
                if (met.parametros != null) {
                    for (DefinicionFuncion.ParametroFormal p : met.parametros) {
                        String tipoParamStr = (p.tipo == semantico.TipoDato.OBJETO && p.tipoObjeto != null) ? p.tipoObjeto : p.tipo.toString();
                        Simbolo simParam = new Simbolo(p.id, tipoParamStr, "Variable");
                        if (p.esArreglo) {
                            simParam.dimensionesArreglo.add(-1);
                        }
                        simMetodo.parametros.add(simParam);
                    }
                }
                entornoClase.tabla.put(firmaMetodo, simMetodo);

                if (met.idMetodo.equals(nombreClase)) continue;

                int indexOverride = vTableFirmas.indexOf(firmaMetodo);
                if (met.esOverride && indexOverride == -1) {
                    GestorErrores.getInstancia().agregarError(
                            TipoError.SEMANTICO,
                            "@Override inválido: el método '" + met.idMetodo + "' con esa firma no sobrescribe ningún método de la clase padre.",
                            met.linea, met.columna
                    );
                }
                if (indexOverride != -1) {
                    // Validar compatibilidad del tipo de retorno al sobrescribir un método del padre
                    if (clasePadre != null && !clasePadre.isEmpty()) {
                        TablaSimbolos envPadre = GeneradorC3D.getInstancia().obtenerEntornoClase(clasePadre);
                        Simbolo metPadre = (envPadre != null) ? envPadre.buscarLocal(firmaMetodo) : null;
                        if (metPadre != null && metPadre.tipo != null && !metPadre.tipo.equals(tipoRetornoStr)
                                && !semantico.ValidadorAcceso.esSubclaseDe(entornoGlobal, tipoRetornoStr, metPadre.tipo)) {
                            GestorErrores.getInstancia().agregarError(
                                    TipoError.SEMANTICO,
                                    "Sobrescritura inválida en '" + nombreClase + "." + met.idMetodo
                                            + "': el tipo de retorno '" + tipoRetornoStr + "' es incompatible con '" + metPadre.tipo + "' de la clase padre.",
                                    met.linea, met.columna
                            );
                        }
                    }
                    vTableEtiquetasC3D.set(indexOverride, etiquetaC3D);
                } else {
                    vTableFirmas.add(firmaMetodo);
                    vTableEtiquetasC3D.add(etiquetaC3D);
                }
            }
        }

        simClase.tamano = offsetAtributos;
        simClase.vTableFirmas = vTableFirmas;
        simClase.vTableEtiquetasC3D = vTableEtiquetasC3D;
        entornoGlobal.insertar(simClase);
        semantico.TablaTipos.getInstancia().registrarTipoUsuario(simClase);

        return null;
    }

    public void generarCuerpoMetodos(TablaSimbolos entornoGlobal) {
        TablaSimbolos entornoClase = GeneradorC3D.getInstancia().obtenerEntornoClase(nombreClase);
        for (Instruccion miembro : miembros) {
            if (miembro instanceof DefinicionMetodo) {
                miembro.generar(entornoClase);
            }
        }
    }
}