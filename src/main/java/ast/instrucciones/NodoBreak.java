package ast.instrucciones;

import ast.Instruccion;
import cuartetas.Goto3D;
import errores.GestorErrores;
import errores.TipoError;
import generador.GeneradorC3D;
import semantico.TablaSimbolos;

public class NodoBreak extends Instruccion {

    public NodoBreak(int linea, int columna) {
        super(linea, columna);
    }

    @Override
    public Object generar(TablaSimbolos entorno) {
        GeneradorC3D gen = GeneradorC3D.getInstancia();

        String etiquetaSalida = entorno.obtenerEtiquetaBreak();

        if (etiquetaSalida == null) {
            if (!gen.etiquetasBreak.isEmpty()) {
                etiquetaSalida = gen.etiquetasBreak.peek();
            } else {
                GestorErrores.getInstancia().agregarError(
                        TipoError.SEMANTICO, "La instrucción 'romper' o 'break' solo puede usarse dentro de un ciclo o elegir/switch.", linea, columna
                );
                return null;
            }
        }

        gen.agregarCuarteta(new Goto3D(etiquetaSalida));
        return null;
    }
}