package ast.expresiones;

import ast.Expresion;
import ast.ResultadoC3D;
import cuartetas.*;
import errores.GestorErrores;
import errores.TipoError;
import generador.GeneradorC3D;
import semantico.Simbolo;
import semantico.TablaSimbolos;
import semantico.TipoDato;
import semantico.ValidadorTipos;

import java.util.ArrayList;
import java.util.List;

public class LlamadaMetodo extends Expresion {
    public Expresion objetoBase;
    public String idMetodo;
    public List<Expresion> argumentos;

    public LlamadaMetodo(Expresion objetoBase, String idMetodo, List<Expresion> argumentos, int linea, int columna) {
        super(linea, columna);
        this.objetoBase = objetoBase;
        this.idMetodo = idMetodo;
        this.argumentos = argumentos != null ? argumentos : new ArrayList<>();
    }

    @Override
    public Object generar(TablaSimbolos entorno) {
        GeneradorC3D gen = GeneradorC3D.getInstancia();

        ResultadoC3D resBase = (ResultadoC3D) objetoBase.generar(entorno);
        if (resBase == null || resBase.tipo != TipoDato.OBJETO || resBase.tipoStringOriginal == null) {
            GestorErrores.getInstancia().agregarError(
                    TipoError.SEMANTICO, "Intento de llamar al método '" + idMetodo + "' sobre un objeto nulo o inválido.", linea, columna
            );
            return new ResultadoC3D(null, TipoDato.ERROR);
        }

        String nombreClase = resBase.tipoStringOriginal;
        boolean esConstructor = idMetodo.equals(nombreClase);

        // Evaluar argumentos primero para resolver la sobrecarga adecuada
        List<ResultadoC3D> resultadosArgs = new ArrayList<>();
        for (int i = 0; i < argumentos.size(); i++) {
            ResultadoC3D resArg = (ResultadoC3D) argumentos.get(i).generar(entorno);
            if (resArg == null || resArg.tipo == TipoDato.ERROR) {
                return new ResultadoC3D(null, TipoDato.ERROR);
            }
            resultadosArgs.add(resArg);
        }

        List<Simbolo> candidatos = semantico.ValidadorAcceso.obtenerCandidatosMetodo(entorno, nombreClase, idMetodo, esConstructor);
        if (candidatos.isEmpty()) {
            GestorErrores.getInstancia().agregarError(
                    TipoError.SEMANTICO, "El método '" + idMetodo + "' no pertenece a la clase '" + nombreClase + "'.", linea, columna
            );
            return new ResultadoC3D(null, TipoDato.ERROR);
        }

        Simbolo simMetodo = semantico.ValidadorAcceso.resolverSobrecarga(entorno, candidatos, resultadosArgs);
        if (simMetodo == null) {
            GestorErrores.getInstancia().agregarError(
                    TipoError.SEMANTICO,
                    "Ninguna sobrecarga de '" + idMetodo + "' en la clase '" + nombreClase
                            + "' coincide con los " + resultadosArgs.size() + " argumentos enviados.",
                    linea, columna
            );
            return new ResultadoC3D(null, TipoDato.ERROR);
        }

        // Validar encapsulamiento (public, protected, default, private)
        if (!semantico.ValidadorAcceso.puedeAccederMiembro(entorno, simMetodo, esConstructor ? "constructor" : "método", linea, columna)) {
            return new ResultadoC3D(null, TipoDato.ERROR);
        }

        AccesoTemporal t_nuevoP = new AccesoTemporal(gen.generarTemporal());
        gen.agregarCuarteta(new OperacionBinaria3D(
                t_nuevoP, new cuartetas.PunteroGlobal3D("P"), "+", new Literal3D(String.valueOf(entorno.offset))
        ));

        // Inyectar 'this'
        AccesoTemporal t_posThis = new AccesoTemporal(gen.generarTemporal());
        gen.agregarCuarteta(new OperacionBinaria3D(t_posThis, t_nuevoP, "+", new Literal3D("1")));
        gen.agregarCuarteta(new SetStack3D(t_posThis, resBase.valorC3D));

        // Inyectar argumentos
        for (int i = 0; i < resultadosArgs.size(); i++) {
            AccesoTemporal t_posArg = new AccesoTemporal(gen.generarTemporal());
            gen.agregarCuarteta(new OperacionBinaria3D(
                    t_posArg, t_nuevoP, "+", new Literal3D(String.valueOf(i + 2))
            ));
            gen.agregarCuarteta(new SetStack3D(t_posArg, resultadosArgs.get(i).valorC3D));
        }

        String firmaResuelta = (simMetodo.firmaMetodo != null) ? simMetodo.firmaMetodo : idMetodo;

        // --- LLAMADA A CONSTRUCTOR (this(...)) O LLAMADA POLIMÓRFICA (Late Binding / V-Table en offset 0) ---
        if (esConstructor) {
            gen.agregarCuarteta(new Asignacion3D(new PunteroGlobal3D("P"), t_nuevoP));
            gen.agregarCuarteta(new Call3D(nombreClase + "_" + firmaResuelta));
        } else {
            AccesoTemporal t_idRuntime = new AccesoTemporal(gen.generarTemporal());
            gen.agregarCuarteta(new GetHeap3D(t_idRuntime, resBase.valorC3D));

            List<String> firmasDespacho = new ArrayList<>();
            List<String> etiquetasDespacho = new ArrayList<>();
            List<String> clasesRuntime = new ArrayList<>();

            for (ast.instrucciones.DefinicionClase def : gen.obtenerTodasLasDefinicionesClases()) {
                if (semantico.ValidadorAcceso.esSubclaseDe(entorno, def.nombreClase, nombreClase)) {
                    Simbolo simCandidata = entorno.buscarClase(def.nombreClase);
                    if (simCandidata != null && simCandidata.vTableFirmas != null) {
                        int idx = simCandidata.vTableFirmas.indexOf(firmaResuelta);
                        if (idx != -1) {
                            firmasDespacho.add(firmaResuelta);
                            etiquetasDespacho.add(simCandidata.vTableEtiquetasC3D.get(idx));
                            clasesRuntime.add(def.nombreClase);
                        }
                    }
                }
            }

            if (firmasDespacho.isEmpty()) {
                Simbolo simClaseBase = entorno.buscarClase(nombreClase);
                if (simClaseBase != null && simClaseBase.vTableFirmas != null) {
                    firmasDespacho.addAll(simClaseBase.vTableFirmas);
                    etiquetasDespacho.addAll(simClaseBase.vTableEtiquetasC3D);
                }
            }

            gen.agregarCuarteta(new Asignacion3D(new PunteroGlobal3D("P"), t_nuevoP));

            gen.agregarCuarteta(new Call3DPolimorfica(firmaResuelta, t_idRuntime, firmasDespacho, etiquetasDespacho, clasesRuntime));
        }

        // Restaurar P
        AccesoTemporal t_regresarP = new AccesoTemporal(gen.generarTemporal());
        gen.agregarCuarteta(new OperacionBinaria3D(
                t_regresarP, new cuartetas.PunteroGlobal3D("P"), "-", new Literal3D(String.valueOf(entorno.offset))
        ));
        gen.agregarCuarteta(new Asignacion3D(new cuartetas.PunteroGlobal3D("P"), t_regresarP));

        // Capturar valor de retorno
        TipoDato tipoRetorno = ValidadorTipos.parsearTipo(simMetodo.tipo);
        if (tipoRetorno != TipoDato.VOID) {
            AccesoTemporal t_valorRetorno = new AccesoTemporal(gen.generarTemporal());
            gen.agregarCuarteta(new GetStack3D(t_valorRetorno, t_nuevoP));

            ResultadoC3D resFinal = new ResultadoC3D(t_valorRetorno, tipoRetorno);
            if (tipoRetorno == TipoDato.OBJETO) resFinal.tipoStringOriginal = simMetodo.tipo;
            if (simMetodo.dimensionesArreglo != null && !simMetodo.dimensionesArreglo.isEmpty()) {
                resFinal.esArreglo = true;
            }
            return resFinal;
        }

        return new ResultadoC3D(null, TipoDato.VOID);
    }

    private boolean esSubclaseDe(TablaSimbolos entorno, String claseHija, String claseBase) {
        String actual = claseHija;
        while (actual != null && !actual.isEmpty()) {
            if (actual.equals(claseBase)) return true;
            Simbolo simC = entorno.buscarClase(actual);
            actual = (simC != null && "Clase".equals(simC.categoria)) ? simC.clasePadre : null;
        }
        return false;
    }
}