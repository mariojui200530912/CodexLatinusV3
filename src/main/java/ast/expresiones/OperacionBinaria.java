package ast.expresiones;

import ast.Expresion;
import ast.ResultadoC3D;
import cuartetas.*;
import errores.GestorErrores;
import errores.TipoError;
import generador.GeneradorC3D;
import semantico.TablaSimbolos;
import semantico.TipoDato;
import semantico.ValidadorTipos;

public class OperacionBinaria extends Expresion {
    public Expresion izq;
    public Expresion der;
    public String operador;

    public OperacionBinaria(Expresion izq, Expresion der, String operador, int linea, int columna) {
        super(linea, columna);
        this.izq = izq;
        this.der = der;
        this.operador = operador;
    }

    @Override
    public Object generar(TablaSimbolos entorno) {
        GeneradorC3D gen = GeneradorC3D.getInstancia();

        ResultadoC3D resIzq = (ResultadoC3D) izq.generar(entorno);
        if (resIzq == null || resIzq.tipo == TipoDato.ERROR) {
            return new ResultadoC3D(null, TipoDato.ERROR);
        }

        // Si 'der' contiene una llamada a función/método, respaldar el temporal de 'izq' en el Stack
        // para que llamadas recursivas (ej. actual.dato + sumaRecursiva(actual.siguiente) o fib(n-1) + fib(n-2))
        // no sobrescriban el temporal global antes de completar la operación.
        boolean respaldoEnStack = (resIzq.valorC3D instanceof AccesoTemporal) && contieneLlamada(der);
        int slotRespaldo = -1;
        if (respaldoEnStack) {
            slotRespaldo = entorno.offset;
            entorno.offset++;
            AccesoTemporal tPosRespaldo = new AccesoTemporal(gen.generarTemporal());
            gen.agregarCuarteta(new OperacionBinaria3D(
                    tPosRespaldo, new PunteroGlobal3D("P"), "+", new Literal3D(String.valueOf(slotRespaldo))
            ));
            gen.agregarCuarteta(new SetStack3D(tPosRespaldo, resIzq.valorC3D));
        }

        ResultadoC3D resDer;
        try {
            resDer = (ResultadoC3D) der.generar(entorno);
        } finally {
            if (respaldoEnStack) {
                entorno.offset--;
            }
        }

        if (resDer == null || resDer.tipo == TipoDato.ERROR) {
            return new ResultadoC3D(null, TipoDato.ERROR);
        }

        if (respaldoEnStack) {
            AccesoTemporal tPosRecup = new AccesoTemporal(gen.generarTemporal());
            gen.agregarCuarteta(new OperacionBinaria3D(
                    tPosRecup, new PunteroGlobal3D("P"), "+", new Literal3D(String.valueOf(slotRespaldo))
            ));
            AccesoTemporal tIzqRecuperado = new AccesoTemporal(gen.generarTemporal());
            gen.agregarCuarteta(new GetStack3D(tIzqRecuperado, tPosRecup));
            resIzq.valorC3D = tIzqRecuperado;
        }

        TipoDato tipoResultante = TipoDato.ERROR;

        // VALIDACION SEMANTICA SEGUN EL OPERADOR
        switch (operador) {
            case "+":
                tipoResultante = ValidadorTipos.operarSuma(resIzq.tipo, resDer.tipo);
                break;
            case "-":
            case "*":
            case "/":
            case "%":
                tipoResultante = ValidadorTipos.operarAritmetica(resIzq.tipo, resDer.tipo);
                break;
            case ">":
            case "<":
            case ">=":
            case "<=":
                tipoResultante = ValidadorTipos.operarRelacional(resIzq.tipo, resDer.tipo);
                break;
            case "==":
            case "!=":
                tipoResultante = ValidadorTipos.operarIgualdad(resIzq.tipo, resDer.tipo);
                break;
            case "&&":
            case "||":
                if (resIzq.tipo == TipoDato.BOOLEANO && resDer.tipo == TipoDato.BOOLEANO) {
                    tipoResultante = TipoDato.BOOLEANO;
                }
                break;
        }

        // Reporte de Error Sematico si la combinacion es invalida
        if (tipoResultante == TipoDato.ERROR) {
            GestorErrores.getInstancia().agregarError(
                    TipoError.SEMANTICO,
                    "Incompatibilidad de tipos en operación '" + operador + "': No se puede operar " + resIzq.tipo + " con " + resDer.tipo,
                    linea, columna
            );
            return new ResultadoC3D(null, TipoDato.ERROR);
        }

        // Validación estática de división o módulo entre cero literal
        if (("/".equals(operador) || "%".equals(operador)) && resDer.valorC3D instanceof Literal3D) {
            try {
                if (Double.parseDouble(resDer.valorC3D.obtenerValor()) == 0.0) {
                    GestorErrores.getInstancia().agregarError(
                            TipoError.SEMANTICO,
                            "Error aritmético: división o módulo por cero literal.",
                            linea, columna
                    );
                    return new ResultadoC3D(null, TipoDato.ERROR);
                }
            } catch (NumberFormatException ignored) {}
        }

        // GENERACION DE CODIGO INTERMEDIO (C3D)
        AccesoTemporal temporalResultado = new AccesoTemporal(gen.generarTemporal());

        if (esAritmetico(operador)) {
            if (operador.equals("+") && (resIzq.tipo == TipoDato.CADENA || resDer.tipo == TipoDato.CADENA)) {
                gen.agregarCuarteta(new Concat3D(
                        temporalResultado, resIzq.valorC3D, resDer.valorC3D,
                        resIzq.tipo.toString(), resDer.tipo.toString()
                ));
                return new ResultadoC3D(temporalResultado, TipoDato.CADENA);
            }

            boolean esFlotante = (tipoResultante == TipoDato.DECIMAL) && !"%".equals(operador);
            Operando3D opIzq = resIzq.valorC3D;
            Operando3D opDer = resDer.valorC3D;

            if (esFlotante) {
                if (resIzq.tipo != TipoDato.DECIMAL) {
                    AccesoTemporal tConv = new AccesoTemporal(gen.generarTemporal());
                    gen.agregarCuarteta(new Casteo3D(tConv, opIzq, "DECIMAL"));
                    opIzq = tConv;
                }
                if (resDer.tipo != TipoDato.DECIMAL) {
                    AccesoTemporal tConv = new AccesoTemporal(gen.generarTemporal());
                    gen.agregarCuarteta(new Casteo3D(tConv, opDer, "DECIMAL"));
                    opDer = tConv;
                }
            }

            gen.agregarCuarteta(new OperacionBinaria3D(
                    temporalResultado, opIzq, operador, opDer, esFlotante
            ));
            return new ResultadoC3D(temporalResultado, tipoResultante);
        }
        else {
            String etiquetaVerdadera = gen.generarEtiqueta();
            String etiquetaFalsa = gen.generarEtiqueta();
            String etiquetaSalida = gen.generarEtiqueta();

            if (esRelacionalOIgualdad(operador)) {
                boolean esCompFlotante = (resIzq.tipo == TipoDato.DECIMAL || resDer.tipo == TipoDato.DECIMAL);
                Operando3D opIzq = resIzq.valorC3D;
                Operando3D opDer = resDer.valorC3D;

                if (esCompFlotante) {
                    if (resIzq.tipo != TipoDato.DECIMAL) {
                        AccesoTemporal tConv = new AccesoTemporal(gen.generarTemporal());
                        gen.agregarCuarteta(new Casteo3D(tConv, opIzq, "DECIMAL"));
                        opIzq = tConv;
                    }
                    if (resDer.tipo != TipoDato.DECIMAL) {
                        AccesoTemporal tConv = new AccesoTemporal(gen.generarTemporal());
                        gen.agregarCuarteta(new Casteo3D(tConv, opDer, "DECIMAL"));
                        opDer = tConv;
                    }
                }
                gen.agregarCuarteta(new Condicional3D(opIzq, opDer, operador, etiquetaVerdadera, esCompFlotante));
            } else if (operador.equals("&&")) {
                gen.agregarCuarteta(new OperacionBinaria3D(temporalResultado, resIzq.valorC3D, "*", resDer.valorC3D));
                gen.agregarCuarteta(new Condicional3D(temporalResultado, new Literal3D("1"), "==", etiquetaVerdadera));
            } else if (operador.equals("||")) {
                gen.agregarCuarteta(new OperacionBinaria3D(temporalResultado, resIzq.valorC3D, "+", resDer.valorC3D));
                gen.agregarCuarteta(new Condicional3D(temporalResultado, new Literal3D("0"), ">", etiquetaVerdadera));
            }

            gen.agregarCuarteta(new Goto3D(etiquetaFalsa));

            // Bloque Verdadero
            gen.agregarCuarteta(new DefinicionEtiqueta3D(etiquetaVerdadera));
            gen.agregarCuarteta(new Asignacion3D(temporalResultado, new Literal3D("1")));
            gen.agregarCuarteta(new Goto3D(etiquetaSalida));

            // Bloque Falso
            gen.agregarCuarteta(new DefinicionEtiqueta3D(etiquetaFalsa));
            gen.agregarCuarteta(new Asignacion3D(temporalResultado, new Literal3D("0")));

            // Salida
            gen.agregarCuarteta(new DefinicionEtiqueta3D(etiquetaSalida));

            return new ResultadoC3D(temporalResultado, TipoDato.BOOLEANO);
        }
    }

    private boolean esAritmetico(String op) {
        return op.equals("+") || op.equals("-") || op.equals("*") || op.equals("/") || op.equals("%");
    }

    private boolean contieneLlamada(Expresion e) {
        if (e == null) return false;
        if (e instanceof LlamadaFuncion || e instanceof LlamadaMetodo || e instanceof InstanciaObjeto) {
            return true;
        }
        if (e instanceof OperacionBinaria) {
            OperacionBinaria ob = (OperacionBinaria) e;
            return contieneLlamada(ob.izq) || contieneLlamada(ob.der);
        }
        if (e instanceof OperacionUnaria) {
            return contieneLlamada(((OperacionUnaria) e).expr);
        }
        if (e instanceof Casteo) {
            return contieneLlamada(((Casteo) e).expresion);
        }
        if (e instanceof OperadorTernario) {
            OperadorTernario ot = (OperadorTernario) e;
            return contieneLlamada(ot.condicion) || contieneLlamada(ot.exprVerdadera) || contieneLlamada(ot.exprFalsa);
        }
        if (e instanceof AccesoPropiedad) {
            return contieneLlamada(((AccesoPropiedad) e).objetoBase);
        }
        if (e instanceof AccesoArreglo) {
            AccesoArreglo aa = (AccesoArreglo) e;
            if (contieneLlamada(aa.arregloBase)) return true;
            if (aa.indices != null) {
                for (Expresion idx : aa.indices) {
                    if (contieneLlamada(idx)) return true;
                }
            }
            return false;
        }
        if (e instanceof AccesoLongitud) {
            return contieneLlamada(((AccesoLongitud) e).base);
        }
        return false;
    }

    private boolean esRelacionalOIgualdad(String op) {
        return op.equals(">") || op.equals("<") || op.equals(">=") || op.equals("<=") || op.equals("==") || op.equals("!=");
    }
}