package ast;

import ast.expresiones.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Utilidades compartidas entre los CustomVisitors de Lenguaje Y?, Zetariano y Pig Latin
 * para evitar código duplicado en escapes, llamadas, accesos a arreglos y aplanado de bloques.
 */
public final class VisitorUtils {

    private VisitorUtils() {}

    /**
     * Agrega una Instruccion o una List<Instruccion> al bloque destino ignorando nulos.
     */
    public static void agregarInstruccion(List<Instruccion> destino, Object resultado) {
        if (resultado == null) return;
        if (resultado instanceof List<?>) {
            for (Object item : (List<?>) resultado) {
                if (item instanceof Instruccion) {
                    destino.add((Instruccion) item);
                }
            }
        } else if (resultado instanceof Instruccion) {
            destino.add((Instruccion) resultado);
        }
    }

    /**
     * Convierte una expresión base (AccesoPropiedad o AccesoVariable) en LlamadaMetodo o LlamadaFuncion.
     */
    public static Expresion construirLlamada(Expresion base, List<Expresion> args, int linea, int col) {
        if (base instanceof AccesoPropiedad) {
            AccesoPropiedad prop = (AccesoPropiedad) base;
            return new LlamadaMetodo(prop.objetoBase, prop.idPropiedad, args, linea, col);
        } else if (base instanceof AccesoVariable) {
            AccesoVariable var = (AccesoVariable) base;
            return new LlamadaFuncion(var.id, args, linea, col);
        }
        return null;
    }

    /**
     * Encadena un índice de arreglo sobre la expresión base, agrupando índices contiguos (ej. m[i][j]).
     */
    public static Expresion agregarIndiceArreglo(Expresion actual, Expresion indice, int linea, int col) {
        if (actual instanceof AccesoArreglo) {
            ((AccesoArreglo) actual).indices.add(indice);
            return actual;
        }
        List<Expresion> listaIndices = new ArrayList<>();
        listaIndices.add(indice);
        return new AccesoArreglo(actual, listaIndices, linea, col);
    }

    /**
     * Procesa secuencias de escape (\n, \t, \r, \", \', \\, \0) en literales de cadena o carácter.
     */
    public static String procesarEscapes(String texto) {
        if (texto == null || texto.indexOf('\\') == -1) return texto;
        StringBuilder sb = new StringBuilder(texto.length());
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c == '\\' && i + 1 < texto.length()) {
                char sig = texto.charAt(++i);
                switch (sig) {
                    case 'n': sb.append('\n'); break;
                    case 't': sb.append('\t'); break;
                    case 'r': sb.append('\r'); break;
                    case '"': sb.append('"'); break;
                    case '\'': sb.append('\''); break;
                    case '\\': sb.append('\\'); break;
                    case '0': sb.append('\0'); break;
                    default: sb.append(sig); break;
                }
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
