package ast.instrucciones;

import ast.Instruccion;
import cuartetas.Goto3D;
import errores.GestorErrores;
import errores.TipoError;
import generador.GeneradorC3D;
import semantico.TablaSimbolos;

public class NodoContinue extends Instruccion {

    public NodoContinue(int linea, int columna) {
        super(linea, columna);
    }

    @Override
    public Object generar(TablaSimbolos entorno) {
        GeneradorC3D gen = GeneradorC3D.getInstancia();

        String etiquetaInicio = entorno.obtenerEtiquetaContinue();

        if (etiquetaInicio == null) {
            if (!gen.etiquetasContinue.isEmpty()) {
                etiquetaInicio = gen.etiquetasContinue.peek();
            } else {
                GestorErrores.getInstancia().agregarError(
                        TipoError.SEMANTICO, "La instrucción 'continuar', 'perge' o 'continue' solo puede usarse dentro de un ciclo.", linea, columna
                );
                return null;
            }
        }

        gen.agregarCuarteta(new Goto3D(etiquetaInicio));
        return null;
    }
}