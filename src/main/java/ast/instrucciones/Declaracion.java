package ast.instrucciones;

import ast.Expresion;
import ast.Instruccion;
import ast.ResultadoC3D;
import cuartetas.AccesoTemporal;
import cuartetas.Literal3D;
import cuartetas.OperacionBinaria3D;
import cuartetas.SetStack3D;
import errores.GestorErrores;
import errores.TipoError;
import generador.GeneradorC3D;
import semantico.Simbolo;
import semantico.TablaSimbolos;
import semantico.TipoDato;
import semantico.ValidadorTipos;

public class Declaracion extends Instruccion {
    public String idVariable;
    public TipoDato tipo;
    public String tipoObjeto; // Se usa si el tipo es OBJETO (ej. "Cuenta")
    public Expresion valor;
    public boolean esArreglo;
    public java.util.List<Integer> tamanosDimensiones;

    // Constructor básico para primitivos
    public Declaracion(String idVariable, TipoDato tipo, Expresion valor, int linea, int columna) {
        super(linea, columna);
        this.idVariable = idVariable;
        this.tipo = tipo;
        this.valor = valor;
        this.esArreglo = false;
    }

    // Constructor sobrecargado para objetos
    public Declaracion(String idVariable, TipoDato tipo, String tipoObjeto, Expresion valor, int linea, int columna) {
        super(linea, columna);
        this.idVariable = idVariable;
        this.tipo = tipo;
        this.tipoObjeto = tipoObjeto;
        this.valor = valor;
        this.esArreglo = false;
    }

    @Override
    public Object generar(TablaSimbolos entorno) {
        GeneradorC3D gen = GeneradorC3D.getInstancia();

        // Evitar redeclaración en el mismo bloque o en bloques padres del mismo método/función (regla de Java)
        if (entorno.tabla.containsKey(idVariable) || entorno.existeVariableLocalEnAmbito(idVariable)) {
            GestorErrores.getInstancia().agregarError(
                    TipoError.SEMANTICO,
                    "La variable '" + idVariable + "' ya ha sido declarada en este ámbito o en un bloque superior.",
                    linea, columna
            );
            return null;
        }
        ResultadoC3D resValor = null;
        if (valor != null) {
            Expresion exprValor = valor;
            if (exprValor instanceof ast.expresiones.LlamadaFuncion) {
                ast.expresiones.LlamadaFuncion lf = (ast.expresiones.LlamadaFuncion) exprValor;
                if ("leer".equals(lf.idFuncion) || "readln".equals(lf.idFuncion)) {
                    lf.tipoEsperadoLectura = this.tipo;
                }
            } else if (exprValor instanceof ast.expresiones.InstanciaEstructura) {
                ast.expresiones.InstanciaEstructura inst = (ast.expresiones.InstanciaEstructura) exprValor;
                if (this.esArreglo) {
                    exprValor = new ast.expresiones.ArregloLiteral(inst.valores, inst.linea, inst.columna);
                } else if (this.tipo == TipoDato.OBJETO && this.tipoObjeto != null) {
                    inst.nombreEstructura = this.tipoObjeto;
                }
            }
            resValor = (ResultadoC3D) exprValor.generar(entorno);
        }

        if (this.tipo == TipoDato.NULO && resValor != null && resValor.tipo != TipoDato.ERROR) {
            this.tipo = resValor.tipo;
            this.tipoObjeto = resValor.tipoStringOriginal;
        }

        if (this.tipo == TipoDato.OBJETO && this.tipoObjeto != null
                && entorno.buscarClase(this.tipoObjeto) == null) {
            if (resValor == null || resValor.tipo != TipoDato.ERROR) {
                GestorErrores.getInstancia().agregarError(
                        TipoError.SEMANTICO,
                        "El tipo o clase '" + this.tipoObjeto + "' no está definido.",
                        linea, columna
                );
            }
            return null;
        }

        String tipoString = (tipo == TipoDato.OBJETO && tipoObjeto != null) ? tipoObjeto : tipo.toString();
        Simbolo simNuevaVariable = new Simbolo(idVariable, tipoString, "Variable");
        if (this.esArreglo) {
            if (this.tamanosDimensiones != null && !this.tamanosDimensiones.isEmpty()) {
                for (Integer tam : this.tamanosDimensiones) {
                    if (tam != null && tam <= 0 && tam != -1) {
                        GestorErrores.getInstancia().agregarError(
                                TipoError.SEMANTICO,
                                "El tamaño declarado del arreglo '" + idVariable + "' debe ser mayor que 0 (se encontró: " + tam + ").",
                                linea, columna
                        );
                    }
                    simNuevaVariable.dimensionesArreglo.add(tam != null ? tam : -1);
                }
                if (valor instanceof ast.expresiones.ArregloLiteral) {
                    int tamDecl = this.tamanosDimensiones.get(0);
                    int cantElems = ((ast.expresiones.ArregloLiteral) valor).elementos.size();
                    if (tamDecl > 0 && cantElems > tamDecl) {
                        GestorErrores.getInstancia().agregarError(
                                TipoError.SEMANTICO,
                                "El arreglo '" + idVariable + "' fue declarado con tamaño " + tamDecl
                                        + ", pero el inicializador tiene " + cantElems + " elementos.",
                                linea, columna
                        );
                    }
                }
            } else if (valor instanceof ast.expresiones.ArregloLiteral) {
                simNuevaVariable.dimensionesArreglo.add(((ast.expresiones.ArregloLiteral) valor).elementos.size());
            } else if (valor instanceof ast.expresiones.InstanciaArreglo) {
                ast.expresiones.InstanciaArreglo instArr = (ast.expresiones.InstanciaArreglo) valor;
                if (instArr.dimensiones != null && !instArr.dimensiones.isEmpty()) {
                    for (Expresion dim : instArr.dimensiones) {
                        Integer tamConst = ast.expresiones.AccesoArreglo.extraerConstanteEntera(dim);
                        simNuevaVariable.dimensionesArreglo.add(tamConst != null ? tamConst : -1);
                    }
                } else {
                    simNuevaVariable.dimensionesArreglo.add(-1);
                }
            } else {
                simNuevaVariable.dimensionesArreglo.add(-1);
            }
            semantico.TablaTipos.getInstancia().registrarTipoArreglo(tipoString, Math.max(1, simNuevaVariable.dimensionesArreglo.size()));
        }

        entorno.insertar(simNuevaVariable);

        AccesoTemporal t_posicion = new AccesoTemporal(gen.generarTemporal());
        gen.agregarCuarteta(new OperacionBinaria3D(
                t_posicion, new cuartetas.PunteroGlobal3D("P"), "+", new Literal3D(String.valueOf(simNuevaVariable.direccionMemoria))
        ));

        if (resValor != null && resValor.tipo != TipoDato.ERROR) {
            if (!ValidadorTipos.validarCompatibilidadCompleta(
                    entorno, this.tipo, this.tipoObjeto, this.esArreglo, resValor,
                    "en declaración de '" + idVariable + "'", linea, columna)) {
                return null;
            }

            cuartetas.Operando3D valorFinal = resValor.valorC3D;
            if (!this.esArreglo && this.tipo == TipoDato.DECIMAL && resValor.tipo != TipoDato.DECIMAL) {
                AccesoTemporal tConv = new AccesoTemporal(gen.generarTemporal());
                gen.agregarCuarteta(new cuartetas.Casteo3D(tConv, valorFinal, "DECIMAL"));
                valorFinal = tConv;
            }
            gen.agregarCuarteta(new SetStack3D(t_posicion, valorFinal));
        } else {
            gen.agregarCuarteta(new SetStack3D(t_posicion, new Literal3D(!this.esArreglo && this.tipo == TipoDato.DECIMAL ? "0.0" : "0")));
        }

        return null;
    }
}