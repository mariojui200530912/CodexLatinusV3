package gui;

import gramaticas.pigLatin.PigLatinLexer;
import gramaticas.y.LenguajeYLexer;
import gramaticas.y.LenguajeYParser;
import gramaticas.zetariano.ZetarianoLexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.Token;
import org.fxmisc.richtext.model.StyleSpans;
import org.fxmisc.richtext.model.StyleSpansBuilder;

import java.util.Collection;
import java.util.Collections;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ResaltadorSintactico {

    private static final Pattern PATRON_COMENTARIOS_COMUN = Pattern.compile("//[^\\r\\n]*|/\\*[\\s\\S]*?\\*/");
    private static final Pattern PATRON_COMENTARIOS_PIG = Pattern.compile("//[^\\r\\n]*|/\\*[\\s\\S]*?\\*/|##[\\s\\S]*?##");

    public static StyleSpans<Collection<String>> calcularResaltado(String texto, String lenguaje) {
        StyleSpansBuilder<Collection<String>> spansBuilder = new StyleSpansBuilder<>();

        if (texto == null || texto.isEmpty()) {
            spansBuilder.add(Collections.emptyList(), 0);
            return spansBuilder.create();
        }

        String lang = (lenguaje != null) ? lenguaje.toLowerCase() : "texto_plano";
        if (!lang.equals("piglatin") && !lang.equals("y") && !lang.equals("zetariano")) {
            spansBuilder.add(Collections.singleton("default"), texto.length());
            return spansBuilder.create();
        }

        CharStream input = CharStreams.fromString(texto);
        Lexer lexer;
        switch (lang) {
            case "piglatin": lexer = new PigLatinLexer(input); break;
            case "y":        lexer = new LenguajeYLexer(input); break;
            default:         lexer = new ZetarianoLexer(input); break;
        }

        lexer.removeErrorListeners();
        Token token;
        int ultimoFin = 0;
        int longitudTexto = texto.length();

        while ((token = lexer.nextToken()).getType() != Token.EOF) {
            if (lang.equals("y") &&
                    (token.getType() == LenguajeYParser.INDENT || token.getType() == LenguajeYParser.DEDENT)) {
                continue;
            }

            int inicioToken = token.getStartIndex();
            int finToken = token.getStopIndex() + 1;

            // Ignorar tokens sintéticos (p. ej. NEWLINE generado al EOF) o fuera de rango
            if (inicioToken < ultimoFin || finToken <= inicioToken || inicioToken >= longitudTexto) {
                continue;
            }
            if (finToken > longitudTexto) {
                finToken = longitudTexto;
            }

            if (inicioToken > ultimoFin) {
                agregarHuecoConComentarios(spansBuilder, texto, ultimoFin, inicioToken, lang.equals("piglatin"));
            }

            String claseCss = obtenerClaseCss(token.getType(), lang);
            spansBuilder.add(Collections.singleton(claseCss), finToken - inicioToken);
            ultimoFin = finToken;
        }

        if (ultimoFin < longitudTexto) {
            agregarHuecoConComentarios(spansBuilder, texto, ultimoFin, longitudTexto, lang.equals("piglatin"));
        }

        return spansBuilder.create();
    }

    /**
     * Como los lexers envían comentarios a -> skip, los comentarios quedan en los huecos entre tokens.
     * Aquí coloreamos //, /* ... * / y ## ... ## en verde sin modificar las gramáticas.
     */
    private static void agregarHuecoConComentarios(StyleSpansBuilder<Collection<String>> spansBuilder,
                                                   String texto, int desde, int hasta, boolean esPigLatin) {
        String fragmento = texto.substring(desde, hasta);
        Pattern patron = esPigLatin ? PATRON_COMENTARIOS_PIG : PATRON_COMENTARIOS_COMUN;
        Matcher m = patron.matcher(fragmento);
        int cursor = 0;

        while (m.find()) {
            if (m.start() > cursor) {
                spansBuilder.add(Collections.singleton("default"), m.start() - cursor);
            }
            spansBuilder.add(Collections.singleton("comment"), m.end() - m.start());
            cursor = m.end();
        }

        if (cursor < fragmento.length()) {
            spansBuilder.add(Collections.singleton("default"), fragmento.length() - cursor);
        }
    }

    private static String obtenerClaseCss(int tipoToken, String lenguaje) {
        if (lenguaje.equals("zetariano")) {
            if (tipoToken == ZetarianoLexer.PACKAGE || tipoToken == ZetarianoLexer.IMPORT ||
                    tipoToken == ZetarianoLexer.PUBLIC || tipoToken == ZetarianoLexer.PRIVATE ||
                    tipoToken == ZetarianoLexer.PROTECTED || tipoToken == ZetarianoLexer.CLASS ||
                    tipoToken == ZetarianoLexer.EXTENDS || tipoToken == ZetarianoLexer.OVERRIDE ||
                    tipoToken == ZetarianoLexer.VOID || tipoToken == ZetarianoLexer.THIS ||
                    tipoToken == ZetarianoLexer.IF || tipoToken == ZetarianoLexer.ELSE ||
                    tipoToken == ZetarianoLexer.WHILE || tipoToken == ZetarianoLexer.DO ||
                    tipoToken == ZetarianoLexer.FOR || tipoToken == ZetarianoLexer.SWITCH ||
                    tipoToken == ZetarianoLexer.CASE || tipoToken == ZetarianoLexer.DEFAULT ||
                    tipoToken == ZetarianoLexer.BREAK || tipoToken == ZetarianoLexer.CONTINUE ||
                    tipoToken == ZetarianoLexer.RETURN || tipoToken == ZetarianoLexer.NEW ||
                    tipoToken == ZetarianoLexer.INT || tipoToken == ZetarianoLexer.DOUBLE ||
                    tipoToken == ZetarianoLexer.FLOAT || tipoToken == ZetarianoLexer.CHAR ||
                    tipoToken == ZetarianoLexer.BOOLEAN || tipoToken == ZetarianoLexer.STRING ||
                    tipoToken == ZetarianoLexer.TRUE || tipoToken == ZetarianoLexer.FALSE ||
                    tipoToken == ZetarianoLexer.NULL_LITERAL) {
                return "keyword";
            } else if (tipoToken == ZetarianoLexer.CADENA || tipoToken == ZetarianoLexer.CARACTER_LITERAL) {
                return "string";
            } else if (tipoToken == ZetarianoLexer.ENTERO_LITERAL || tipoToken == ZetarianoLexer.DOUBLE_LITERAL ||
                    tipoToken == ZetarianoLexer.FLOAT_LITERAL) {
                return "number";
            } else if (tipoToken == ZetarianoLexer.COMENTARIO_LINEA || tipoToken == ZetarianoLexer.COMENTARIO_BLOQUE) {
                return "comment";
            }
        } else if (lenguaje.equals("y")) {
            if (tipoToken == LenguajeYLexer.DEF_ESTRUCTURAS || tipoToken == LenguajeYLexer.DEF_FUNCIONES ||
                    tipoToken == LenguajeYLexer.ESTRUCTURA || tipoToken == LenguajeYLexer.DEFINIR ||
                    tipoToken == LenguajeYLexer.FUNCION || tipoToken == LenguajeYLexer.SI ||
                    tipoToken == LenguajeYLexer.ENTONCES || tipoToken == LenguajeYLexer.SINO ||
                    tipoToken == LenguajeYLexer.CONTRARIO || tipoToken == LenguajeYLexer.ELEGIR ||
                    tipoToken == LenguajeYLexer.CASO || tipoToken == LenguajeYLexer.SIEMPRE ||
                    tipoToken == LenguajeYLexer.MIENTRAS || tipoToken == LenguajeYLexer.HACER ||
                    tipoToken == LenguajeYLexer.PARA || tipoToken == LenguajeYLexer.ROMPER ||
                    tipoToken == LenguajeYLexer.CONTINUAR || tipoToken == LenguajeYLexer.T_ENTERO ||
                    tipoToken == LenguajeYLexer.T_CADENA || tipoToken == LenguajeYLexer.T_FLOTANTE ||
                    tipoToken == LenguajeYLexer.T_CARACTER || tipoToken == LenguajeYLexer.T_BOOL ||
                    tipoToken == LenguajeYLexer.VERDADERO || tipoToken == LenguajeYLexer.FALSO ||
                    tipoToken == LenguajeYLexer.RETORNAR || tipoToken == LenguajeYLexer.IMPRIMIR_RES ||
                    tipoToken == LenguajeYLexer.LEER_RES) {
                return "keyword";
            } else if (tipoToken == LenguajeYLexer.CADENA || tipoToken == LenguajeYLexer.CARACTER_LITERAL) {
                return "string";
            } else if (tipoToken == LenguajeYLexer.ENTERO || tipoToken == LenguajeYLexer.FLOTANTE_LITERAL) {
                return "number";
            } else if (tipoToken == LenguajeYLexer.COMENTARIO_LINEA || tipoToken == LenguajeYLexer.COMENTARIO_BLOQUE) {
                return "comment";
            }
        } else if (lenguaje.equals("piglatin")) {
            if (tipoToken == PigLatinLexer.IMPORT || tipoToken == PigLatinLexer.VARIABILES ||
                    tipoToken == PigLatinLexer.MAIOR || tipoToken == PigLatinLexer.FINIS_MAIN ||
                    tipoToken == PigLatinLexer.FINIS || tipoToken == PigLatinLexer.ESTO ||
                    tipoToken == PigLatinLexer.SERIES || tipoToken == PigLatinLexer.NOVUS ||
                    tipoToken == PigLatinLexer.NULL_LIT || tipoToken == PigLatinLexer.SI ||
                    tipoToken == PigLatinLexer.ALITER || tipoToken == PigLatinLexer.DUM ||
                    tipoToken == PigLatinLexer.FACERE || tipoToken == PigLatinLexer.PER ||
                    tipoToken == PigLatinLexer.INTERRUMPE || tipoToken == PigLatinLexer.PERGE ||
                    tipoToken == PigLatinLexer.NUMERUS || tipoToken == PigLatinLexer.DECIMALIS ||
                    tipoToken == PigLatinLexer.TEXTUM || tipoToken == PigLatinLexer.BOOL ||
                    tipoToken == PigLatinLexer.LITTERA || tipoToken == PigLatinLexer.VERUM ||
                    tipoToken == PigLatinLexer.FALSUS) {
                return "keyword";
            } else if (tipoToken == PigLatinLexer.CADENA || tipoToken == PigLatinLexer.CARACTER_LIT) {
                return "string";
            } else if (tipoToken == PigLatinLexer.ENTERO || tipoToken == PigLatinLexer.DECIMAL_LIT) {
                return "number";
            } else if (tipoToken == PigLatinLexer.COMENTARIO_LINEA || tipoToken == PigLatinLexer.COMENTARIO_BLOQUE ||
                    tipoToken == PigLatinLexer.COMENTARIO_PIG) {
                return "comment";
            }
        }
        return "default";
    }
}
