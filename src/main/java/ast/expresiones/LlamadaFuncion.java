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

public class LlamadaFuncion extends Expresion {
    public String idFuncion;
    public List<Expresion> argumentos;
    public TipoDato tipoEsperadoLectura;

    public LlamadaFuncion(String idFuncion, List<Expresion> argumentos, int linea, int columna) {
        super(linea, columna);
        this.idFuncion = idFuncion;
        this.argumentos = argumentos != null ? argumentos : new ArrayList<>();
    }

    @Override
    public Object generar(TablaSimbolos entorno) {
        GeneradorC3D gen = GeneradorC3D.getInstancia();
        if (idFuncion.equals("leer") || idFuncion.equals("readln")) {
            TipoDato tipoLectura = (tipoEsperadoLectura != null && tipoEsperadoLectura != TipoDato.NULO
                    && tipoEsperadoLectura != TipoDato.ERROR && tipoEsperadoLectura != TipoDato.OBJETO)
                    ? tipoEsperadoLectura
                    : TipoDato.ENTERO;
            String formato = "i";
            if (tipoLectura == TipoDato.DECIMAL) formato = "f";
            else if (tipoLectura == TipoDato.CARACTER) formato = "c";
            else if (tipoLectura == TipoDato.CADENA) formato = "s";

            AccesoTemporal t_val = new AccesoTemporal(gen.generarTemporal());
            gen.agregarCuarteta(new Read3D(t_val, formato));
            return new ResultadoC3D(t_val, tipoLectura);
        }

        if (idFuncion.equals("imprimir")) {
            for (Expresion arg : argumentos) {
                ResultadoC3D resArg = (ResultadoC3D) arg.generar(entorno);
                if (resArg == null || resArg.tipo == TipoDato.ERROR) continue;
                String formato = "i";
                if (resArg.tipo == TipoDato.DECIMAL) {
                    formato = "f";
                } else if (resArg.tipo == TipoDato.CADENA) {
                    formato = "s";
                } else if (resArg.tipo == TipoDato.CARACTER) {
                    formato = "c";
                } else if (resArg.tipo == TipoDato.BOOLEANO) {
                    formato = "i";
                }
                gen.agregarCuarteta(new Print3D(formato, resArg.valorC3D));
            }
            gen.agregarCuarteta(new Print3D("c", new Literal3D("10")));
            return new ResultadoC3D(null, TipoDato.VOID);
        }

        Simbolo simFuncion = entorno.buscar(idFuncion);

        // Si estamos dentro de un método en Zetariano y se invoca un método de la misma clase sin 'this.'
        if (simFuncion == null || !"Funcion".equals(simFuncion.categoria)) {
            Simbolo simThis = entorno.buscar("this");
            if (simThis != null && simThis.tipo != null) {
                if ("this".equals(idFuncion)) {
                    // Llamada encadenada a constructor propio this(...) (soporta sobrecarga)
                    String nombreClase = simThis.tipo;
                    if (!semantico.ValidadorAcceso.obtenerCandidatosMetodo(entorno, nombreClase, nombreClase, true).isEmpty()) {
                        return new LlamadaMetodo(new AccesoVariable("this", linea, columna), nombreClase, argumentos, linea, columna).generar(entorno);
                    }
                } else {
                    // Buscar si existe como método (o sobrecarga) en la clase actual o en sus clases padre
                    if (!semantico.ValidadorAcceso.obtenerCandidatosMetodo(entorno, simThis.tipo, idFuncion, false).isEmpty()) {
                        return new LlamadaMetodo(new AccesoVariable("this", linea, columna), idFuncion, argumentos, linea, columna).generar(entorno);
                    }
                }
            }

            GestorErrores.getInstancia().agregarError(
                    TipoError.SEMANTICO, "La función '" + idFuncion + "' no existe o no ha sido declarada.", linea, columna
            );
            return new ResultadoC3D(null, TipoDato.ERROR);
        }

        if (argumentos.size() != simFuncion.parametros.size()) {
            GestorErrores.getInstancia().agregarError(
                    TipoError.SEMANTICO,
                    "La función '" + idFuncion + "' espera " + simFuncion.parametros.size() + " argumentos, pero se enviaron " + argumentos.size() + ".",
                    linea, columna
            );
            return new ResultadoC3D(null, TipoDato.ERROR);
        }

        List<ResultadoC3D> resultadosArgs = new ArrayList<>();
        for (Expresion arg : argumentos) {
            resultadosArgs.add((ResultadoC3D) arg.generar(entorno));
        }

        AccesoTemporal t_nuevoP = new AccesoTemporal(gen.generarTemporal());
        gen.agregarCuarteta(new OperacionBinaria3D(
                t_nuevoP, new cuartetas.PunteroGlobal3D("P"), "+", new Literal3D(String.valueOf(entorno.offset))
        ));

        for (int i = 0; i < resultadosArgs.size(); i++) {
            ResultadoC3D resArg = resultadosArgs.get(i);
            Simbolo paramFormal = simFuncion.parametros.get(i);

            TipoDato tipoEsperado = ValidadorTipos.parsearTipo(paramFormal.tipo);
            String tipoObjetoEsperado = paramFormal.tipo;
            boolean esArrayEsperado = paramFormal.dimensionesArreglo != null && !paramFormal.dimensionesArreglo.isEmpty();

            boolean esAsignacionValida;
            if (esArrayEsperado) {
                esAsignacionValida = (resArg.tipo == TipoDato.NULO) || (resArg.esArreglo && ValidadorTipos.validarAsignacion(tipoEsperado, resArg.tipo));
            } else if (resArg.esArreglo) {
                esAsignacionValida = false;
            } else {
                esAsignacionValida = ValidadorTipos.validarAsignacion(tipoEsperado, resArg.tipo);
            }

            if (!esAsignacionValida) {
                GestorErrores.getInstancia().agregarError(
                        TipoError.SEMANTICO,
                        "Incompatibilidad de tipos en argumento " + (i + 1) + " de '" + idFuncion + "': Se esperaba '" + tipoObjetoEsperado + (esArrayEsperado ? "[]" : "") + "' pero se envió '" + resArg.tipo + (resArg.esArreglo ? "[]" : "") + "'.",
                        linea, columna
                );
                return new ResultadoC3D(null, TipoDato.ERROR);
            }

            if (tipoEsperado == TipoDato.OBJETO && resArg.tipo == TipoDato.OBJETO) {
                if (resArg.tipoStringOriginal != null) {
                    boolean esCompatible = false;
                    String claseActual = resArg.tipoStringOriginal;

                    while (claseActual != null && !claseActual.isEmpty()) {
                        if (claseActual.equals(tipoObjetoEsperado)) {
                            esCompatible = true;
                            break;
                        }
                        Simbolo simClaseActual = entorno.buscarClase(claseActual);
                        if (simClaseActual != null && "Clase".equals(simClaseActual.categoria)) {
                            claseActual = simClaseActual.clasePadre;
                        } else {
                            break;
                        }
                    }

                    if (!esCompatible) {
                        GestorErrores.getInstancia().agregarError(
                                TipoError.SEMANTICO,
                                "Incompatibilidad de clases en argumento " + (i + 1) + ": No se puede enviar un objeto de clase '" + resArg.tipoStringOriginal + "' como parámetro de tipo '" + tipoObjetoEsperado + "'.",
                                linea, columna
                        );
                        return new ResultadoC3D(null, TipoDato.ERROR);
                    }
                }
            }

            AccesoTemporal t_posArg = new AccesoTemporal(gen.generarTemporal());

            gen.agregarCuarteta(new OperacionBinaria3D(
                    t_posArg, t_nuevoP, "+", new Literal3D(String.valueOf(i + 1))
            ));
            gen.agregarCuarteta(new SetStack3D(t_posArg, resArg.valorC3D));
        }

        gen.agregarCuarteta(new Asignacion3D(new cuartetas.PunteroGlobal3D("P"), t_nuevoP));

        gen.agregarCuarteta(new Call3D(idFuncion));

        AccesoTemporal t_regresarP = new AccesoTemporal(gen.generarTemporal());
        gen.agregarCuarteta(new OperacionBinaria3D(
                t_regresarP, new cuartetas.PunteroGlobal3D("P"), "-", new Literal3D(String.valueOf(entorno.offset))
        ));
        gen.agregarCuarteta(new Asignacion3D(new cuartetas.PunteroGlobal3D("P"), t_regresarP));

        TipoDato tipoRetorno = ValidadorTipos.parsearTipo(simFuncion.tipo);
        if (tipoRetorno != TipoDato.VOID) {
            AccesoTemporal t_valorRetorno = new AccesoTemporal(gen.generarTemporal());
            gen.agregarCuarteta(new GetStack3D(t_valorRetorno, t_nuevoP));

            ResultadoC3D resFinal = new ResultadoC3D(t_valorRetorno, tipoRetorno);
            if (tipoRetorno == TipoDato.OBJETO) resFinal.tipoStringOriginal = simFuncion.tipo;
            if (simFuncion.dimensionesArreglo != null && !simFuncion.dimensionesArreglo.isEmpty()) {
                resFinal.esArreglo = true;
            }
            return resFinal;
        }

        return new ResultadoC3D(null, TipoDato.VOID);
    }
}