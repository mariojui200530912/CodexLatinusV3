package generador;

import ast.Instruccion;
import ast.instrucciones.DefinicionClase;
import ast.instrucciones.DefinicionFuncion;
import ast.instrucciones.DefinicionMetodo;
import ast.instrucciones.ImportarArchivo;
import cuartetas.Cuarteta;
import cuartetas.DefinicionEtiqueta3D;
import cuartetas.Goto3D;
import errores.GestorErrores;
import semantico.AnalizadorFlujo;
import semantico.ResolutorModulos;
import semantico.TablaSimbolos;
import semantico.TablaTipos;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

// Orquestador central del compilador multi-lenguaje (.pig / .z / .y).

public class Compilador {

    public static class ResultadoCompilacion {
        public boolean exitoso;
        public TablaSimbolos entornoGlobal;
        public List<String[]> filasCuartetas = new ArrayList<>();
        public String textoCuartetas = "";
        public String codigoC = "";
        public String codigoRiscV = "";
        public File archivoCuartetas;
        public File archivoC;
        public File archivoRiscV;
        public String errorEscritura;
    }

    public static ResultadoCompilacion compilarProyecto(File archivoPrincipal, File directorioRaiz, Consumer<String> logger) {
        ResultadoCompilacion res = new ResultadoCompilacion();

        GeneradorC3D gen = GeneradorC3D.getInstancia();
        gen.limpiar();
        GestorErrores.getInstancia().limpiarErrores();
        TablaTipos.getInstancia().reiniciar();

        List<Instruccion> astGlobal = ResolutorModulos.resolverProyecto(archivoPrincipal, directorioRaiz, logger);
        if (astGlobal == null || GestorErrores.getInstancia().hayErrores()) {
            res.exitoso = false;
            return res;
        }

        TablaSimbolos entornoGlobal = new TablaSimbolos(null, "Global");
        res.entornoGlobal = entornoGlobal;

        // PASADA 1: Registrar Clases y Estructuras
        for (Instruccion inst : astGlobal) {
            if (inst instanceof DefinicionClase) {
                actualizarArchivoActual(inst);
                inst.generar(entornoGlobal);
            }
        }

        // Prólogo C3D: Salto al main
        gen.agregarCuarteta(new Goto3D("inicio_main"));

        // PASADA 2: Generar cuerpo de funciones y métodos
        gen.iniciarGeneracionFuncion();
        for (Instruccion inst : astGlobal) {
            if (inst instanceof DefinicionClase) {
                actualizarArchivoActual(inst);
                ((DefinicionClase) inst).generarCuerpoMetodos(entornoGlobal);
            } else if (inst instanceof DefinicionFuncion || inst instanceof DefinicionMetodo) {
                actualizarArchivoActual(inst);
                inst.generar(entornoGlobal);
            }
        }
        gen.finalizarGeneracionFuncion();

        // PASADA 3: Generar MAIN (.pig)
        GestorErrores.getInstancia().setArchivoActual(archivoPrincipal.getName());
        gen.agregarCuarteta(new DefinicionEtiqueta3D("inicio_main"));
        List<Instruccion> instruccionesMain = new ArrayList<>();
        for (Instruccion inst : astGlobal) {
            if (inst != null
                    && !(inst instanceof DefinicionClase)
                    && !(inst instanceof DefinicionFuncion)
                    && !(inst instanceof DefinicionMetodo)
                    && !(inst instanceof ImportarArchivo)) {
                instruccionesMain.add(inst);
                actualizarArchivoActual(inst);
                inst.generar(entornoGlobal);
            }
        }
        GestorErrores.getInstancia().setArchivoActual(archivoPrincipal.getName());
        AnalizadorFlujo.validarBloquePrincipal(instruccionesMain);

        if (GestorErrores.getInstancia().hayErrores()) {
            res.exitoso = false;
            return res;
        }

        // Generar Cuartetas, Código C y Ensamblador RISC-V
        List<Cuarteta> cuartetas = gen.getCuartetas();
        res.filasCuartetas = FormateadorCuartetas.aTabla(cuartetas);
        res.textoCuartetas = FormateadorCuartetas.obtenerTextoCuartetas(cuartetas);
        res.codigoC = new TraductorC(gen.getContadorTemporales())
                .traducir(gen.getCodigoFunciones(), gen.getCodigoMain());
        res.codigoRiscV = new TraductorRiscV(gen.getContadorTemporales())
                .traducir(cuartetas);

        if (directorioRaiz != null) {
            try {
                res.archivoCuartetas = new File(directorioRaiz, "salida_cuartetas.txt");
                res.archivoC = new File(directorioRaiz, "salida_c3d.c");
                res.archivoRiscV = new File(directorioRaiz, "salida_riscv.s");

                Files.writeString(res.archivoCuartetas.toPath(), res.textoCuartetas);
                Files.writeString(res.archivoC.toPath(), res.codigoC);
                Files.writeString(res.archivoRiscV.toPath(), res.codigoRiscV);
            } catch (IOException ex) {
                res.errorEscritura = ex.getMessage();
            }
        }

        res.exitoso = true;
        return res;
    }

    private static void actualizarArchivoActual(Instruccion inst) {
        if (inst != null && inst.archivoOrigen != null) {
            GestorErrores.getInstancia().setArchivoActual(inst.archivoOrigen);
        }
    }
}
