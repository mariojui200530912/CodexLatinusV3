package ast;
import semantico.TablaSimbolos;

public abstract class Instruccion {
    public int linea;
    public int columna;
    public String archivoOrigen;

    public Instruccion(int linea, int columna) {
        this.linea = linea;
        this.columna = columna;
        this.archivoOrigen = errores.GestorErrores.getInstancia().getArchivoActual();
    }

    public abstract Object generar(TablaSimbolos entorno);
}