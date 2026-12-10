package ast.instrucciones;

import ast.Expresion;
import ast.Instruccion;
import ast.ResultadoC3D;
import ast.expresiones.AccesoPropiedad;
import ast.expresiones.AccesoVariable;
import cuartetas.AccesoTemporal;
import cuartetas.Literal3D;
import cuartetas.OperacionBinaria3D;
import cuartetas.SetHeap3D;
import cuartetas.SetStack3D;
import errores.GestorErrores;
import errores.TipoError;
import generador.GeneradorC3D;
import semantico.TablaSimbolos;
import semantico.TipoDato;

public class NodoIncrementoDecremento extends Instruccion {
    public Expresion destino;
    public String operador; // "++" o "--"

    public NodoIncrementoDecremento(Expresion destino, String operador, int linea, int columna) {
        super(linea, columna);
        this.destino = destino;
        this.operador = operador;
    }

    @Override
    public Object generar(TablaSimbolos entorno) {
        GeneradorC3D gen = GeneradorC3D.getInstancia();

        // Obtener el valor actual (R-Value)
        ResultadoC3D resValorAntiguo = (ResultadoC3D) destino.generar(entorno);

        if (resValorAntiguo == null || (resValorAntiguo.tipo != TipoDato.ENTERO && resValorAntiguo.tipo != TipoDato.DECIMAL)) {
            GestorErrores.getInstancia().agregarError(
                    TipoError.SEMANTICO, "El operador '" + operador + "' solo se puede aplicar a variables numéricas.", linea, columna
            );
            return null;
        }

        // Obtener la dirección de memoria (L-Value)
        if (destino instanceof AccesoVariable) ((AccesoVariable) destino).esDestino = true;
        else if (destino instanceof AccesoPropiedad) ((AccesoPropiedad) destino).esDestino = true;
        else if (destino instanceof ast.expresiones.AccesoArreglo) ((ast.expresiones.AccesoArreglo) destino).esDestino = true;
        else {
            GestorErrores.getInstancia().agregarError(
                    TipoError.SEMANTICO, "El operador '" + operador + "' requiere un destino asignable válido.", linea, columna
            );
            return null;
        }

        ResultadoC3D resDireccion;
        try {
            resDireccion = (ResultadoC3D) destino.generar(entorno);
        } finally {
            if (destino instanceof AccesoVariable) ((AccesoVariable) destino).esDestino = false;
            else if (destino instanceof AccesoPropiedad) ((AccesoPropiedad) destino).esDestino = false;
            else if (destino instanceof ast.expresiones.AccesoArreglo) ((ast.expresiones.AccesoArreglo) destino).esDestino = false;
        }

        if (resDireccion == null || resDireccion.tipo == TipoDato.ERROR) {
            return null;
        }

        // Operar (+1 o -1)
        String opC3D = operador.equals("++") ? "+" : "-";
        boolean esFlotante = (resValorAntiguo.tipo == TipoDato.DECIMAL);
        AccesoTemporal t_nuevoValor = new AccesoTemporal(gen.generarTemporal());

        gen.agregarCuarteta(new OperacionBinaria3D(
                t_nuevoValor, resValorAntiguo.valorC3D, opC3D, new Literal3D(esFlotante ? "1.0" : "1"), esFlotante
        ));

        // Guardar de vuelta
        if (destino instanceof AccesoVariable) {
            String idVar = ((AccesoVariable) destino).id;
            semantico.Simbolo sim = entorno.buscar(idVar);
            boolean esAtributo = sim != null && "Atributo".equals(sim.categoria);
            if (esAtributo) {
                gen.agregarCuarteta(new SetHeap3D(resDireccion.valorC3D, t_nuevoValor));
            } else {
                gen.agregarCuarteta(new SetStack3D(resDireccion.valorC3D, t_nuevoValor));
            }
        } else {
            gen.agregarCuarteta(new SetHeap3D(resDireccion.valorC3D, t_nuevoValor));
        }

        return null;
    }
}