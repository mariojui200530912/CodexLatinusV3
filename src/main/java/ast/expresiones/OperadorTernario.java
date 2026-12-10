package ast.expresiones;

import ast.Expresion;
import ast.ResultadoC3D;
import cuartetas.AccesoTemporal;
import cuartetas.Asignacion3D;
import cuartetas.Condicional3D;
import cuartetas.DefinicionEtiqueta3D;
import cuartetas.Goto3D;
import cuartetas.Literal3D;
import errores.GestorErrores;
import errores.TipoError;
import generador.GeneradorC3D;
import semantico.TablaSimbolos;
import semantico.TipoDato;

public class OperadorTernario extends Expresion {
    public Expresion condicion;
    public Expresion exprVerdadera;
    public Expresion exprFalsa;

    public OperadorTernario(Expresion condicion, Expresion exprVerdadera, Expresion exprFalsa, int linea, int columna) {
        super(linea, columna);
        this.condicion = condicion;
        this.exprVerdadera = exprVerdadera;
        this.exprFalsa = exprFalsa;
    }

    @Override
    public Object generar(TablaSimbolos entorno) {
        GeneradorC3D gen = GeneradorC3D.getInstancia();

        ResultadoC3D resCond = (ResultadoC3D) condicion.generar(entorno);
        if (resCond == null || resCond.tipo == TipoDato.ERROR) {
            return new ResultadoC3D(null, TipoDato.ERROR);
        }
        if (resCond.tipo != TipoDato.BOOLEANO) {
            GestorErrores.getInstancia().agregarError(TipoError.SEMANTICO, "La condición del operador ternario debe ser booleana.", linea, columna);
            return new ResultadoC3D(null, TipoDato.ERROR);
        }

        String L_Verdadero = gen.generarEtiqueta();
        String L_Falso = gen.generarEtiqueta();
        String L_Salida = gen.generarEtiqueta();

        AccesoTemporal t_resultado = new AccesoTemporal(gen.generarTemporal());

        gen.agregarCuarteta(new Condicional3D(resCond.valorC3D, new Literal3D("1"), "==", L_Verdadero));
        gen.agregarCuarteta(new Goto3D(L_Falso));

        // Bloque Verdadero
        gen.agregarCuarteta(new DefinicionEtiqueta3D(L_Verdadero));
        ResultadoC3D resV = (ResultadoC3D) exprVerdadera.generar(entorno);
        if (resV != null && resV.tipo != TipoDato.ERROR) {
            gen.agregarCuarteta(new Asignacion3D(t_resultado, resV.valorC3D));
        }
        gen.agregarCuarteta(new Goto3D(L_Salida));

        // Bloque Falso
        gen.agregarCuarteta(new DefinicionEtiqueta3D(L_Falso));
        ResultadoC3D resF = (ResultadoC3D) exprFalsa.generar(entorno);
        if (resF != null && resF.tipo != TipoDato.ERROR) {
            gen.agregarCuarteta(new Asignacion3D(t_resultado, resF.valorC3D));
        }

        gen.agregarCuarteta(new DefinicionEtiqueta3D(L_Salida));

        if (resV == null || resF == null || resV.tipo == TipoDato.ERROR || resF.tipo == TipoDato.ERROR) {
            return new ResultadoC3D(null, TipoDato.ERROR);
        }

        TipoDato tipoFinal = resV.tipo;
        String tipoObjFinal = resV.tipoStringOriginal;
        boolean esArrFinal = resV.esArreglo;

        if (resV.tipo == TipoDato.NULO && (resF.tipo == TipoDato.OBJETO || resF.esArreglo)) {
            tipoFinal = resF.tipo;
            tipoObjFinal = resF.tipoStringOriginal;
            esArrFinal = resF.esArreglo;
        } else if (resF.tipo == TipoDato.NULO && (resV.tipo == TipoDato.OBJETO || resV.esArreglo)) {
            // mantener resV
        } else if ((resV.tipo == TipoDato.ENTERO && resF.tipo == TipoDato.DECIMAL)
                || (resV.tipo == TipoDato.DECIMAL && resF.tipo == TipoDato.ENTERO)) {
            tipoFinal = TipoDato.DECIMAL;
        } else if (resV.tipo != resF.tipo || resV.esArreglo != resF.esArreglo) {
            GestorErrores.getInstancia().agregarError(
                    TipoError.SEMANTICO,
                    "Incompatibilidad de tipos en el operador ternario: rama verdadera '" + resV.tipo
                            + "' vs rama falsa '" + resF.tipo + "'.",
                    linea, columna
            );
            return new ResultadoC3D(null, TipoDato.ERROR);
        }

        ResultadoC3D resFinal = new ResultadoC3D(t_resultado, tipoFinal);
        resFinal.tipoStringOriginal = tipoObjFinal;
        resFinal.esArreglo = esArrFinal;
        return resFinal;
    }
}