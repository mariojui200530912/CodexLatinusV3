// Generated from C:/Users/Hp/IntelliJProjects/CodexLatinusV3/src/main/antlr4/lenguajeY/LenguajeY.g4 by ANTLR 4.13.2
package gramaticas.y;

    import java.util.Stack;
    import java.util.LinkedList;
    import java.util.Queue;

import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class LenguajeYLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		DEF_ESTRUCTURAS=1, DEF_FUNCIONES=2, ESTRUCTURA=3, DEFINIR=4, FUNCION=5, 
		RETORNAR=6, ROMPER=7, SI=8, ENTONCES=9, SINO=10, CONTRARIO=11, ELEGIR=12, 
		CASO=13, SIEMPRE=14, PARA=15, MIENTRAS=16, HACER=17, CONTINUAR=18, VERDADERO=19, 
		FALSO=20, IMPRIMIR_RES=21, LEER_RES=22, T_ENTERO=23, T_CADENA=24, T_FLOTANTE=25, 
		T_CARACTER=26, T_BOOL=27, DOSPUNTOS=28, FLECHA=29, IGUAL=30, COMA=31, 
		PAREN_A=32, PAREN_C=33, CORCHETE_A=34, CORCHETE_C=35, LLAVE_A=36, LLAVE_C=37, 
		PUNTOCOMA=38, PUNTO=39, MAS_MAS=40, MENOS_MENOS=41, MAS=42, MENOS=43, 
		MULT=44, DIV=45, MODULO=46, MAYOR=47, MENOR=48, MAYOR_IG=49, MENOR_IG=50, 
		IGUAL_IGUAL=51, NOT_IGUAL=52, AND=53, OR=54, NOT=55, ID=56, ENTERO=57, 
		FLOTANTE_LITERAL=58, CADENA=59, CARACTER_LITERAL=60, COMENTARIO_LINEA=61, 
		COMENTARIO_BLOQUE=62, NEWLINE=63, WS=64;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"DEF_ESTRUCTURAS", "DEF_FUNCIONES", "ESTRUCTURA", "DEFINIR", "FUNCION", 
			"RETORNAR", "ROMPER", "SI", "ENTONCES", "SINO", "CONTRARIO", "ELEGIR", 
			"CASO", "SIEMPRE", "PARA", "MIENTRAS", "HACER", "CONTINUAR", "VERDADERO", 
			"FALSO", "IMPRIMIR_RES", "LEER_RES", "T_ENTERO", "T_CADENA", "T_FLOTANTE", 
			"T_CARACTER", "T_BOOL", "DOSPUNTOS", "FLECHA", "IGUAL", "COMA", "PAREN_A", 
			"PAREN_C", "CORCHETE_A", "CORCHETE_C", "LLAVE_A", "LLAVE_C", "PUNTOCOMA", 
			"PUNTO", "MAS_MAS", "MENOS_MENOS", "MAS", "MENOS", "MULT", "DIV", "MODULO", 
			"MAYOR", "MENOR", "MAYOR_IG", "MENOR_IG", "IGUAL_IGUAL", "NOT_IGUAL", 
			"AND", "OR", "NOT", "ID", "ENTERO", "FLOTANTE_LITERAL", "CADENA", "CARACTER_LITERAL", 
			"COMENTARIO_LINEA", "COMENTARIO_BLOQUE", "NEWLINE", "WS"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'%estructuras'", "'%funciones'", "'estructura'", "'definir'", 
			"'funcion'", "'retornar'", "'romper'", "'si'", "'entonces'", "'sino'", 
			"'contrario'", "'elegir'", "'caso'", "'siempre'", "'para'", "'mientras'", 
			"'hacer'", "'continuar'", "'verdadero'", "'falso'", "'imprimir'", "'leer'", 
			"'entero'", "'cadena'", "'flotante'", "'caracter'", "'bool'", "':'", 
			"'->'", "'='", "','", "'('", "')'", "'['", "']'", "'{'", "'}'", "';'", 
			"'.'", "'++'", "'--'", "'+'", "'-'", "'*'", "'/'", "'%'", "'>'", "'<'", 
			"'>='", "'<='", "'=='", "'!='", "'&&'", "'||'", "'!'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "DEF_ESTRUCTURAS", "DEF_FUNCIONES", "ESTRUCTURA", "DEFINIR", "FUNCION", 
			"RETORNAR", "ROMPER", "SI", "ENTONCES", "SINO", "CONTRARIO", "ELEGIR", 
			"CASO", "SIEMPRE", "PARA", "MIENTRAS", "HACER", "CONTINUAR", "VERDADERO", 
			"FALSO", "IMPRIMIR_RES", "LEER_RES", "T_ENTERO", "T_CADENA", "T_FLOTANTE", 
			"T_CARACTER", "T_BOOL", "DOSPUNTOS", "FLECHA", "IGUAL", "COMA", "PAREN_A", 
			"PAREN_C", "CORCHETE_A", "CORCHETE_C", "LLAVE_A", "LLAVE_C", "PUNTOCOMA", 
			"PUNTO", "MAS_MAS", "MENOS_MENOS", "MAS", "MENOS", "MULT", "DIV", "MODULO", 
			"MAYOR", "MENOR", "MAYOR_IG", "MENOR_IG", "IGUAL_IGUAL", "NOT_IGUAL", 
			"AND", "OR", "NOT", "ID", "ENTERO", "FLOTANTE_LITERAL", "CADENA", "CARACTER_LITERAL", 
			"COMENTARIO_LINEA", "COMENTARIO_BLOQUE", "NEWLINE", "WS"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}


	    private Stack<Integer> indents = new Stack<>();
	    private Queue<Token> pendingTokens = new LinkedList<>();
	    private int opened = 0;
	    private int lastTokenType = 0;

	    {
	        indents.push(0);
	    }

	    @Override
	    public void reset() {
	        super.reset();
	        pendingTokens.clear();
	        indents.clear();
	        indents.push(0);
	        opened = 0;
	        lastTokenType = 0;
	    }

	    @Override
	    public Token nextToken() {
	        if (!pendingTokens.isEmpty()) {
	            Token next = pendingTokens.poll();
	            lastTokenType = next.getType();
	            return next;
	        }

	        Token t = super.nextToken();

	        if (t.getType() == Token.EOF) {
	            if (lastTokenType != 0 && lastTokenType != NEWLINE && lastTokenType != LenguajeYParser.DEDENT) {
	                pendingTokens.add(crearToken(NEWLINE, "\n"));
	            }
	            while (indents.size() > 1) {
	                indents.pop();
	                pendingTokens.add(crearToken(LenguajeYParser.DEDENT, "<DEDENT>"));
	            }
	            pendingTokens.add(t);
	            Token next = pendingTokens.poll();
	            lastTokenType = next.getType();
	            return next;
	        }

	        lastTokenType = t.getType();
	        return t;
	    }

	    private Token crearToken(int tipo, String texto) {
	        return _factory.create(
	            new Pair<>(this, _input),
	            tipo,
	            texto,
	            _channel,
	            _tokenStartCharIndex,
	            _tokenStartCharIndex - 1,
	            _tokenStartLine,
	            _tokenStartCharPositionInLine
	        );
	    }

	    private void procesarTextoIndentacion(String texto) {
	        int lastNewline = texto.lastIndexOf('\n');
	        String indentacion = texto.substring(lastNewline + 1);

	        int espacios = 0;
	        for (char c : indentacion.toCharArray()) {
	            if (c == '\t') espacios += 4;
	            else if (c == ' ') espacios += 1;
	        }

	        procesarIndentacion(espacios);
	    }

	    private void procesarIndentacion(int espacios) {
	        int nivelActual = indents.peek();
	        if (espacios > nivelActual) {
	            indents.push(espacios);
	            pendingTokens.add(crearToken(LenguajeYParser.INDENT, "<INDENT>"));
	        } else if (espacios < nivelActual) {
	            while (indents.size() > 1 && espacios < indents.peek()) {
	                indents.pop();
	                pendingTokens.add(crearToken(LenguajeYParser.DEDENT, "<DEDENT>"));
	            }
	            if (indents.peek() != espacios) {
	                getErrorListenerDispatch().syntaxError(
	                    this,
	                    null,
	                    _tokenStartLine,
	                    _tokenStartCharPositionInLine,
	                    "Error de indentación: nivel de dedentación inconsistente (" + espacios + " espacios)",
	                    null
	                );
	            }
	        }
	    }


	public LenguajeYLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "LenguajeY.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	@Override
	public void action(RuleContext _localctx, int ruleIndex, int actionIndex) {
		switch (ruleIndex) {
		case 31:
			PAREN_A_action((RuleContext)_localctx, actionIndex);
			break;
		case 32:
			PAREN_C_action((RuleContext)_localctx, actionIndex);
			break;
		case 33:
			CORCHETE_A_action((RuleContext)_localctx, actionIndex);
			break;
		case 34:
			CORCHETE_C_action((RuleContext)_localctx, actionIndex);
			break;
		case 35:
			LLAVE_A_action((RuleContext)_localctx, actionIndex);
			break;
		case 36:
			LLAVE_C_action((RuleContext)_localctx, actionIndex);
			break;
		case 62:
			NEWLINE_action((RuleContext)_localctx, actionIndex);
			break;
		}
	}
	private void PAREN_A_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 0:
			 opened++; 
			break;
		}
	}
	private void PAREN_C_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 1:
			 if (opened > 0) opened--; 
			break;
		}
	}
	private void CORCHETE_A_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 2:
			 opened++; 
			break;
		}
	}
	private void CORCHETE_C_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 3:
			 if (opened > 0) opened--; 
			break;
		}
	}
	private void LLAVE_A_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 4:
			 opened++; 
			break;
		}
	}
	private void LLAVE_C_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 5:
			 if (opened > 0) opened--; 
			break;
		}
	}
	private void NEWLINE_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 6:

			    if (opened > 0) {
			        skip();
			    } else {
			        int next = _input.LA(1);
			        if (next == EOF) {
			            // Al final del archivo solo cerramos la línea; nextToken() emitirá los DEDENT.
			        } else if (next == '/' && _input.LA(2) == '/') {
			            skip();
			        } else if (next == '/' && _input.LA(2) == '*') {
			            int k = 3;
			            while (_input.LA(k) != EOF && !(_input.LA(k) == '*' && _input.LA(k + 1) == '/')) {
			                k++;
			            }
			            if (_input.LA(k) != EOF) {
			                k += 2;
			                while (_input.LA(k) == ' ' || _input.LA(k) == '\t') {
			                    k++;
			                }
			            }
			            int afterComment = _input.LA(k);
			            if (afterComment == '\r' || afterComment == '\n' || afterComment == EOF) {
			                skip();
			            } else {
			                procesarTextoIndentacion(getText());
			            }
			        } else {
			            procesarTextoIndentacion(getText());
			        }
			    }

			break;
		}
	}

	public static final String _serializedATN =
		"\u0004\u0000@\u01f5\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002\u0001"+
		"\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004"+
		"\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007"+
		"\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b"+
		"\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002"+
		"\u000f\u0007\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002"+
		"\u0012\u0007\u0012\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002"+
		"\u0015\u0007\u0015\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002"+
		"\u0018\u0007\u0018\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002"+
		"\u001b\u0007\u001b\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002"+
		"\u001e\u0007\u001e\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007"+
		"!\u0002\"\u0007\"\u0002#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007"+
		"&\u0002\'\u0007\'\u0002(\u0007(\u0002)\u0007)\u0002*\u0007*\u0002+\u0007"+
		"+\u0002,\u0007,\u0002-\u0007-\u0002.\u0007.\u0002/\u0007/\u00020\u0007"+
		"0\u00021\u00071\u00022\u00072\u00023\u00073\u00024\u00074\u00025\u0007"+
		"5\u00026\u00076\u00027\u00077\u00028\u00078\u00029\u00079\u0002:\u0007"+
		":\u0002;\u0007;\u0002<\u0007<\u0002=\u0007=\u0002>\u0007>\u0002?\u0007"+
		"?\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0001"+
		"\f\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000f\u0001"+
		"\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001"+
		"\u0010\u0001\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001"+
		"\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0013\u0001\u0013\u0001"+
		"\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0014\u0001\u0014\u0001"+
		"\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001"+
		"\u0014\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001"+
		"\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001"+
		"\u0016\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0001\u0017\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001"+
		"\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001"+
		"\u001a\u0001\u001b\u0001\u001b\u0001\u001c\u0001\u001c\u0001\u001c\u0001"+
		"\u001d\u0001\u001d\u0001\u001e\u0001\u001e\u0001\u001f\u0001\u001f\u0001"+
		"\u001f\u0001 \u0001 \u0001 \u0001!\u0001!\u0001!\u0001\"\u0001\"\u0001"+
		"\"\u0001#\u0001#\u0001#\u0001$\u0001$\u0001$\u0001%\u0001%\u0001&\u0001"+
		"&\u0001\'\u0001\'\u0001\'\u0001(\u0001(\u0001(\u0001)\u0001)\u0001*\u0001"+
		"*\u0001+\u0001+\u0001,\u0001,\u0001-\u0001-\u0001.\u0001.\u0001/\u0001"+
		"/\u00010\u00010\u00010\u00011\u00011\u00011\u00012\u00012\u00012\u0001"+
		"3\u00013\u00013\u00014\u00014\u00014\u00015\u00015\u00015\u00016\u0001"+
		"6\u00017\u00017\u00057\u019e\b7\n7\f7\u01a1\t7\u00018\u00048\u01a4\b8"+
		"\u000b8\f8\u01a5\u00019\u00049\u01a9\b9\u000b9\f9\u01aa\u00019\u00019"+
		"\u00049\u01af\b9\u000b9\f9\u01b0\u0001:\u0001:\u0001:\u0001:\u0005:\u01b7"+
		"\b:\n:\f:\u01ba\t:\u0001:\u0001:\u0001;\u0001;\u0001;\u0001;\u0003;\u01c2"+
		"\b;\u0001;\u0001;\u0001<\u0001<\u0001<\u0001<\u0005<\u01ca\b<\n<\f<\u01cd"+
		"\t<\u0001<\u0001<\u0001=\u0001=\u0001=\u0001=\u0005=\u01d5\b=\n=\f=\u01d8"+
		"\t=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001>\u0003>\u01e0\b>\u0001>\u0001"+
		">\u0005>\u01e4\b>\n>\f>\u01e7\t>\u0004>\u01e9\b>\u000b>\f>\u01ea\u0001"+
		">\u0001>\u0001?\u0004?\u01f0\b?\u000b?\f?\u01f1\u0001?\u0001?\u0001\u01d6"+
		"\u0000@\u0001\u0001\u0003\u0002\u0005\u0003\u0007\u0004\t\u0005\u000b"+
		"\u0006\r\u0007\u000f\b\u0011\t\u0013\n\u0015\u000b\u0017\f\u0019\r\u001b"+
		"\u000e\u001d\u000f\u001f\u0010!\u0011#\u0012%\u0013\'\u0014)\u0015+\u0016"+
		"-\u0017/\u00181\u00193\u001a5\u001b7\u001c9\u001d;\u001e=\u001f? A!C\""+
		"E#G$I%K&M\'O(Q)S*U+W,Y-[.]/_0a1c2e3g4i5k6m7o8q9s:u;w<y={>}?\u007f@\u0001"+
		"\u0000\u0007\u000f\u0000AZ__az\u00c1\u00c1\u00c9\u00c9\u00cd\u00cd\u00d1"+
		"\u00d1\u00d3\u00d3\u00da\u00da\u00e1\u00e1\u00e9\u00e9\u00ed\u00ed\u00f1"+
		"\u00f1\u00f3\u00f3\u00fa\u00fa\u0010\u000009AZ__az\u00c1\u00c1\u00c9\u00c9"+
		"\u00cd\u00cd\u00d1\u00d1\u00d3\u00d3\u00da\u00da\u00e1\u00e1\u00e9\u00e9"+
		"\u00ed\u00ed\u00f1\u00f1\u00f3\u00f3\u00fa\u00fa\u0001\u000009\u0004\u0000"+
		"\n\n\r\r\"\"\\\\\u0004\u0000\n\n\r\r\'\'\\\\\u0002\u0000\n\n\r\r\u0002"+
		"\u0000\t\t  \u0201\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0003\u0001"+
		"\u0000\u0000\u0000\u0000\u0005\u0001\u0000\u0000\u0000\u0000\u0007\u0001"+
		"\u0000\u0000\u0000\u0000\t\u0001\u0000\u0000\u0000\u0000\u000b\u0001\u0000"+
		"\u0000\u0000\u0000\r\u0001\u0000\u0000\u0000\u0000\u000f\u0001\u0000\u0000"+
		"\u0000\u0000\u0011\u0001\u0000\u0000\u0000\u0000\u0013\u0001\u0000\u0000"+
		"\u0000\u0000\u0015\u0001\u0000\u0000\u0000\u0000\u0017\u0001\u0000\u0000"+
		"\u0000\u0000\u0019\u0001\u0000\u0000\u0000\u0000\u001b\u0001\u0000\u0000"+
		"\u0000\u0000\u001d\u0001\u0000\u0000\u0000\u0000\u001f\u0001\u0000\u0000"+
		"\u0000\u0000!\u0001\u0000\u0000\u0000\u0000#\u0001\u0000\u0000\u0000\u0000"+
		"%\u0001\u0000\u0000\u0000\u0000\'\u0001\u0000\u0000\u0000\u0000)\u0001"+
		"\u0000\u0000\u0000\u0000+\u0001\u0000\u0000\u0000\u0000-\u0001\u0000\u0000"+
		"\u0000\u0000/\u0001\u0000\u0000\u0000\u00001\u0001\u0000\u0000\u0000\u0000"+
		"3\u0001\u0000\u0000\u0000\u00005\u0001\u0000\u0000\u0000\u00007\u0001"+
		"\u0000\u0000\u0000\u00009\u0001\u0000\u0000\u0000\u0000;\u0001\u0000\u0000"+
		"\u0000\u0000=\u0001\u0000\u0000\u0000\u0000?\u0001\u0000\u0000\u0000\u0000"+
		"A\u0001\u0000\u0000\u0000\u0000C\u0001\u0000\u0000\u0000\u0000E\u0001"+
		"\u0000\u0000\u0000\u0000G\u0001\u0000\u0000\u0000\u0000I\u0001\u0000\u0000"+
		"\u0000\u0000K\u0001\u0000\u0000\u0000\u0000M\u0001\u0000\u0000\u0000\u0000"+
		"O\u0001\u0000\u0000\u0000\u0000Q\u0001\u0000\u0000\u0000\u0000S\u0001"+
		"\u0000\u0000\u0000\u0000U\u0001\u0000\u0000\u0000\u0000W\u0001\u0000\u0000"+
		"\u0000\u0000Y\u0001\u0000\u0000\u0000\u0000[\u0001\u0000\u0000\u0000\u0000"+
		"]\u0001\u0000\u0000\u0000\u0000_\u0001\u0000\u0000\u0000\u0000a\u0001"+
		"\u0000\u0000\u0000\u0000c\u0001\u0000\u0000\u0000\u0000e\u0001\u0000\u0000"+
		"\u0000\u0000g\u0001\u0000\u0000\u0000\u0000i\u0001\u0000\u0000\u0000\u0000"+
		"k\u0001\u0000\u0000\u0000\u0000m\u0001\u0000\u0000\u0000\u0000o\u0001"+
		"\u0000\u0000\u0000\u0000q\u0001\u0000\u0000\u0000\u0000s\u0001\u0000\u0000"+
		"\u0000\u0000u\u0001\u0000\u0000\u0000\u0000w\u0001\u0000\u0000\u0000\u0000"+
		"y\u0001\u0000\u0000\u0000\u0000{\u0001\u0000\u0000\u0000\u0000}\u0001"+
		"\u0000\u0000\u0000\u0000\u007f\u0001\u0000\u0000\u0000\u0001\u0081\u0001"+
		"\u0000\u0000\u0000\u0003\u008e\u0001\u0000\u0000\u0000\u0005\u0099\u0001"+
		"\u0000\u0000\u0000\u0007\u00a4\u0001\u0000\u0000\u0000\t\u00ac\u0001\u0000"+
		"\u0000\u0000\u000b\u00b4\u0001\u0000\u0000\u0000\r\u00bd\u0001\u0000\u0000"+
		"\u0000\u000f\u00c4\u0001\u0000\u0000\u0000\u0011\u00c7\u0001\u0000\u0000"+
		"\u0000\u0013\u00d0\u0001\u0000\u0000\u0000\u0015\u00d5\u0001\u0000\u0000"+
		"\u0000\u0017\u00df\u0001\u0000\u0000\u0000\u0019\u00e6\u0001\u0000\u0000"+
		"\u0000\u001b\u00eb\u0001\u0000\u0000\u0000\u001d\u00f3\u0001\u0000\u0000"+
		"\u0000\u001f\u00f8\u0001\u0000\u0000\u0000!\u0101\u0001\u0000\u0000\u0000"+
		"#\u0107\u0001\u0000\u0000\u0000%\u0111\u0001\u0000\u0000\u0000\'\u011b"+
		"\u0001\u0000\u0000\u0000)\u0121\u0001\u0000\u0000\u0000+\u012a\u0001\u0000"+
		"\u0000\u0000-\u012f\u0001\u0000\u0000\u0000/\u0136\u0001\u0000\u0000\u0000"+
		"1\u013d\u0001\u0000\u0000\u00003\u0146\u0001\u0000\u0000\u00005\u014f"+
		"\u0001\u0000\u0000\u00007\u0154\u0001\u0000\u0000\u00009\u0156\u0001\u0000"+
		"\u0000\u0000;\u0159\u0001\u0000\u0000\u0000=\u015b\u0001\u0000\u0000\u0000"+
		"?\u015d\u0001\u0000\u0000\u0000A\u0160\u0001\u0000\u0000\u0000C\u0163"+
		"\u0001\u0000\u0000\u0000E\u0166\u0001\u0000\u0000\u0000G\u0169\u0001\u0000"+
		"\u0000\u0000I\u016c\u0001\u0000\u0000\u0000K\u016f\u0001\u0000\u0000\u0000"+
		"M\u0171\u0001\u0000\u0000\u0000O\u0173\u0001\u0000\u0000\u0000Q\u0176"+
		"\u0001\u0000\u0000\u0000S\u0179\u0001\u0000\u0000\u0000U\u017b\u0001\u0000"+
		"\u0000\u0000W\u017d\u0001\u0000\u0000\u0000Y\u017f\u0001\u0000\u0000\u0000"+
		"[\u0181\u0001\u0000\u0000\u0000]\u0183\u0001\u0000\u0000\u0000_\u0185"+
		"\u0001\u0000\u0000\u0000a\u0187\u0001\u0000\u0000\u0000c\u018a\u0001\u0000"+
		"\u0000\u0000e\u018d\u0001\u0000\u0000\u0000g\u0190\u0001\u0000\u0000\u0000"+
		"i\u0193\u0001\u0000\u0000\u0000k\u0196\u0001\u0000\u0000\u0000m\u0199"+
		"\u0001\u0000\u0000\u0000o\u019b\u0001\u0000\u0000\u0000q\u01a3\u0001\u0000"+
		"\u0000\u0000s\u01a8\u0001\u0000\u0000\u0000u\u01b2\u0001\u0000\u0000\u0000"+
		"w\u01bd\u0001\u0000\u0000\u0000y\u01c5\u0001\u0000\u0000\u0000{\u01d0"+
		"\u0001\u0000\u0000\u0000}\u01e8\u0001\u0000\u0000\u0000\u007f\u01ef\u0001"+
		"\u0000\u0000\u0000\u0081\u0082\u0005%\u0000\u0000\u0082\u0083\u0005e\u0000"+
		"\u0000\u0083\u0084\u0005s\u0000\u0000\u0084\u0085\u0005t\u0000\u0000\u0085"+
		"\u0086\u0005r\u0000\u0000\u0086\u0087\u0005u\u0000\u0000\u0087\u0088\u0005"+
		"c\u0000\u0000\u0088\u0089\u0005t\u0000\u0000\u0089\u008a\u0005u\u0000"+
		"\u0000\u008a\u008b\u0005r\u0000\u0000\u008b\u008c\u0005a\u0000\u0000\u008c"+
		"\u008d\u0005s\u0000\u0000\u008d\u0002\u0001\u0000\u0000\u0000\u008e\u008f"+
		"\u0005%\u0000\u0000\u008f\u0090\u0005f\u0000\u0000\u0090\u0091\u0005u"+
		"\u0000\u0000\u0091\u0092\u0005n\u0000\u0000\u0092\u0093\u0005c\u0000\u0000"+
		"\u0093\u0094\u0005i\u0000\u0000\u0094\u0095\u0005o\u0000\u0000\u0095\u0096"+
		"\u0005n\u0000\u0000\u0096\u0097\u0005e\u0000\u0000\u0097\u0098\u0005s"+
		"\u0000\u0000\u0098\u0004\u0001\u0000\u0000\u0000\u0099\u009a\u0005e\u0000"+
		"\u0000\u009a\u009b\u0005s\u0000\u0000\u009b\u009c\u0005t\u0000\u0000\u009c"+
		"\u009d\u0005r\u0000\u0000\u009d\u009e\u0005u\u0000\u0000\u009e\u009f\u0005"+
		"c\u0000\u0000\u009f\u00a0\u0005t\u0000\u0000\u00a0\u00a1\u0005u\u0000"+
		"\u0000\u00a1\u00a2\u0005r\u0000\u0000\u00a2\u00a3\u0005a\u0000\u0000\u00a3"+
		"\u0006\u0001\u0000\u0000\u0000\u00a4\u00a5\u0005d\u0000\u0000\u00a5\u00a6"+
		"\u0005e\u0000\u0000\u00a6\u00a7\u0005f\u0000\u0000\u00a7\u00a8\u0005i"+
		"\u0000\u0000\u00a8\u00a9\u0005n\u0000\u0000\u00a9\u00aa\u0005i\u0000\u0000"+
		"\u00aa\u00ab\u0005r\u0000\u0000\u00ab\b\u0001\u0000\u0000\u0000\u00ac"+
		"\u00ad\u0005f\u0000\u0000\u00ad\u00ae\u0005u\u0000\u0000\u00ae\u00af\u0005"+
		"n\u0000\u0000\u00af\u00b0\u0005c\u0000\u0000\u00b0\u00b1\u0005i\u0000"+
		"\u0000\u00b1\u00b2\u0005o\u0000\u0000\u00b2\u00b3\u0005n\u0000\u0000\u00b3"+
		"\n\u0001\u0000\u0000\u0000\u00b4\u00b5\u0005r\u0000\u0000\u00b5\u00b6"+
		"\u0005e\u0000\u0000\u00b6\u00b7\u0005t\u0000\u0000\u00b7\u00b8\u0005o"+
		"\u0000\u0000\u00b8\u00b9\u0005r\u0000\u0000\u00b9\u00ba\u0005n\u0000\u0000"+
		"\u00ba\u00bb\u0005a\u0000\u0000\u00bb\u00bc\u0005r\u0000\u0000\u00bc\f"+
		"\u0001\u0000\u0000\u0000\u00bd\u00be\u0005r\u0000\u0000\u00be\u00bf\u0005"+
		"o\u0000\u0000\u00bf\u00c0\u0005m\u0000\u0000\u00c0\u00c1\u0005p\u0000"+
		"\u0000\u00c1\u00c2\u0005e\u0000\u0000\u00c2\u00c3\u0005r\u0000\u0000\u00c3"+
		"\u000e\u0001\u0000\u0000\u0000\u00c4\u00c5\u0005s\u0000\u0000\u00c5\u00c6"+
		"\u0005i\u0000\u0000\u00c6\u0010\u0001\u0000\u0000\u0000\u00c7\u00c8\u0005"+
		"e\u0000\u0000\u00c8\u00c9\u0005n\u0000\u0000\u00c9\u00ca\u0005t\u0000"+
		"\u0000\u00ca\u00cb\u0005o\u0000\u0000\u00cb\u00cc\u0005n\u0000\u0000\u00cc"+
		"\u00cd\u0005c\u0000\u0000\u00cd\u00ce\u0005e\u0000\u0000\u00ce\u00cf\u0005"+
		"s\u0000\u0000\u00cf\u0012\u0001\u0000\u0000\u0000\u00d0\u00d1\u0005s\u0000"+
		"\u0000\u00d1\u00d2\u0005i\u0000\u0000\u00d2\u00d3\u0005n\u0000\u0000\u00d3"+
		"\u00d4\u0005o\u0000\u0000\u00d4\u0014\u0001\u0000\u0000\u0000\u00d5\u00d6"+
		"\u0005c\u0000\u0000\u00d6\u00d7\u0005o\u0000\u0000\u00d7\u00d8\u0005n"+
		"\u0000\u0000\u00d8\u00d9\u0005t\u0000\u0000\u00d9\u00da\u0005r\u0000\u0000"+
		"\u00da\u00db\u0005a\u0000\u0000\u00db\u00dc\u0005r\u0000\u0000\u00dc\u00dd"+
		"\u0005i\u0000\u0000\u00dd\u00de\u0005o\u0000\u0000\u00de\u0016\u0001\u0000"+
		"\u0000\u0000\u00df\u00e0\u0005e\u0000\u0000\u00e0\u00e1\u0005l\u0000\u0000"+
		"\u00e1\u00e2\u0005e\u0000\u0000\u00e2\u00e3\u0005g\u0000\u0000\u00e3\u00e4"+
		"\u0005i\u0000\u0000\u00e4\u00e5\u0005r\u0000\u0000\u00e5\u0018\u0001\u0000"+
		"\u0000\u0000\u00e6\u00e7\u0005c\u0000\u0000\u00e7\u00e8\u0005a\u0000\u0000"+
		"\u00e8\u00e9\u0005s\u0000\u0000\u00e9\u00ea\u0005o\u0000\u0000\u00ea\u001a"+
		"\u0001\u0000\u0000\u0000\u00eb\u00ec\u0005s\u0000\u0000\u00ec\u00ed\u0005"+
		"i\u0000\u0000\u00ed\u00ee\u0005e\u0000\u0000\u00ee\u00ef\u0005m\u0000"+
		"\u0000\u00ef\u00f0\u0005p\u0000\u0000\u00f0\u00f1\u0005r\u0000\u0000\u00f1"+
		"\u00f2\u0005e\u0000\u0000\u00f2\u001c\u0001\u0000\u0000\u0000\u00f3\u00f4"+
		"\u0005p\u0000\u0000\u00f4\u00f5\u0005a\u0000\u0000\u00f5\u00f6\u0005r"+
		"\u0000\u0000\u00f6\u00f7\u0005a\u0000\u0000\u00f7\u001e\u0001\u0000\u0000"+
		"\u0000\u00f8\u00f9\u0005m\u0000\u0000\u00f9\u00fa\u0005i\u0000\u0000\u00fa"+
		"\u00fb\u0005e\u0000\u0000\u00fb\u00fc\u0005n\u0000\u0000\u00fc\u00fd\u0005"+
		"t\u0000\u0000\u00fd\u00fe\u0005r\u0000\u0000\u00fe\u00ff\u0005a\u0000"+
		"\u0000\u00ff\u0100\u0005s\u0000\u0000\u0100 \u0001\u0000\u0000\u0000\u0101"+
		"\u0102\u0005h\u0000\u0000\u0102\u0103\u0005a\u0000\u0000\u0103\u0104\u0005"+
		"c\u0000\u0000\u0104\u0105\u0005e\u0000\u0000\u0105\u0106\u0005r\u0000"+
		"\u0000\u0106\"\u0001\u0000\u0000\u0000\u0107\u0108\u0005c\u0000\u0000"+
		"\u0108\u0109\u0005o\u0000\u0000\u0109\u010a\u0005n\u0000\u0000\u010a\u010b"+
		"\u0005t\u0000\u0000\u010b\u010c\u0005i\u0000\u0000\u010c\u010d\u0005n"+
		"\u0000\u0000\u010d\u010e\u0005u\u0000\u0000\u010e\u010f\u0005a\u0000\u0000"+
		"\u010f\u0110\u0005r\u0000\u0000\u0110$\u0001\u0000\u0000\u0000\u0111\u0112"+
		"\u0005v\u0000\u0000\u0112\u0113\u0005e\u0000\u0000\u0113\u0114\u0005r"+
		"\u0000\u0000\u0114\u0115\u0005d\u0000\u0000\u0115\u0116\u0005a\u0000\u0000"+
		"\u0116\u0117\u0005d\u0000\u0000\u0117\u0118\u0005e\u0000\u0000\u0118\u0119"+
		"\u0005r\u0000\u0000\u0119\u011a\u0005o\u0000\u0000\u011a&\u0001\u0000"+
		"\u0000\u0000\u011b\u011c\u0005f\u0000\u0000\u011c\u011d\u0005a\u0000\u0000"+
		"\u011d\u011e\u0005l\u0000\u0000\u011e\u011f\u0005s\u0000\u0000\u011f\u0120"+
		"\u0005o\u0000\u0000\u0120(\u0001\u0000\u0000\u0000\u0121\u0122\u0005i"+
		"\u0000\u0000\u0122\u0123\u0005m\u0000\u0000\u0123\u0124\u0005p\u0000\u0000"+
		"\u0124\u0125\u0005r\u0000\u0000\u0125\u0126\u0005i\u0000\u0000\u0126\u0127"+
		"\u0005m\u0000\u0000\u0127\u0128\u0005i\u0000\u0000\u0128\u0129\u0005r"+
		"\u0000\u0000\u0129*\u0001\u0000\u0000\u0000\u012a\u012b\u0005l\u0000\u0000"+
		"\u012b\u012c\u0005e\u0000\u0000\u012c\u012d\u0005e\u0000\u0000\u012d\u012e"+
		"\u0005r\u0000\u0000\u012e,\u0001\u0000\u0000\u0000\u012f\u0130\u0005e"+
		"\u0000\u0000\u0130\u0131\u0005n\u0000\u0000\u0131\u0132\u0005t\u0000\u0000"+
		"\u0132\u0133\u0005e\u0000\u0000\u0133\u0134\u0005r\u0000\u0000\u0134\u0135"+
		"\u0005o\u0000\u0000\u0135.\u0001\u0000\u0000\u0000\u0136\u0137\u0005c"+
		"\u0000\u0000\u0137\u0138\u0005a\u0000\u0000\u0138\u0139\u0005d\u0000\u0000"+
		"\u0139\u013a\u0005e\u0000\u0000\u013a\u013b\u0005n\u0000\u0000\u013b\u013c"+
		"\u0005a\u0000\u0000\u013c0\u0001\u0000\u0000\u0000\u013d\u013e\u0005f"+
		"\u0000\u0000\u013e\u013f\u0005l\u0000\u0000\u013f\u0140\u0005o\u0000\u0000"+
		"\u0140\u0141\u0005t\u0000\u0000\u0141\u0142\u0005a\u0000\u0000\u0142\u0143"+
		"\u0005n\u0000\u0000\u0143\u0144\u0005t\u0000\u0000\u0144\u0145\u0005e"+
		"\u0000\u0000\u01452\u0001\u0000\u0000\u0000\u0146\u0147\u0005c\u0000\u0000"+
		"\u0147\u0148\u0005a\u0000\u0000\u0148\u0149\u0005r\u0000\u0000\u0149\u014a"+
		"\u0005a\u0000\u0000\u014a\u014b\u0005c\u0000\u0000\u014b\u014c\u0005t"+
		"\u0000\u0000\u014c\u014d\u0005e\u0000\u0000\u014d\u014e\u0005r\u0000\u0000"+
		"\u014e4\u0001\u0000\u0000\u0000\u014f\u0150\u0005b\u0000\u0000\u0150\u0151"+
		"\u0005o\u0000\u0000\u0151\u0152\u0005o\u0000\u0000\u0152\u0153\u0005l"+
		"\u0000\u0000\u01536\u0001\u0000\u0000\u0000\u0154\u0155\u0005:\u0000\u0000"+
		"\u01558\u0001\u0000\u0000\u0000\u0156\u0157\u0005-\u0000\u0000\u0157\u0158"+
		"\u0005>\u0000\u0000\u0158:\u0001\u0000\u0000\u0000\u0159\u015a\u0005="+
		"\u0000\u0000\u015a<\u0001\u0000\u0000\u0000\u015b\u015c\u0005,\u0000\u0000"+
		"\u015c>\u0001\u0000\u0000\u0000\u015d\u015e\u0005(\u0000\u0000\u015e\u015f"+
		"\u0006\u001f\u0000\u0000\u015f@\u0001\u0000\u0000\u0000\u0160\u0161\u0005"+
		")\u0000\u0000\u0161\u0162\u0006 \u0001\u0000\u0162B\u0001\u0000\u0000"+
		"\u0000\u0163\u0164\u0005[\u0000\u0000\u0164\u0165\u0006!\u0002\u0000\u0165"+
		"D\u0001\u0000\u0000\u0000\u0166\u0167\u0005]\u0000\u0000\u0167\u0168\u0006"+
		"\"\u0003\u0000\u0168F\u0001\u0000\u0000\u0000\u0169\u016a\u0005{\u0000"+
		"\u0000\u016a\u016b\u0006#\u0004\u0000\u016bH\u0001\u0000\u0000\u0000\u016c"+
		"\u016d\u0005}\u0000\u0000\u016d\u016e\u0006$\u0005\u0000\u016eJ\u0001"+
		"\u0000\u0000\u0000\u016f\u0170\u0005;\u0000\u0000\u0170L\u0001\u0000\u0000"+
		"\u0000\u0171\u0172\u0005.\u0000\u0000\u0172N\u0001\u0000\u0000\u0000\u0173"+
		"\u0174\u0005+\u0000\u0000\u0174\u0175\u0005+\u0000\u0000\u0175P\u0001"+
		"\u0000\u0000\u0000\u0176\u0177\u0005-\u0000\u0000\u0177\u0178\u0005-\u0000"+
		"\u0000\u0178R\u0001\u0000\u0000\u0000\u0179\u017a\u0005+\u0000\u0000\u017a"+
		"T\u0001\u0000\u0000\u0000\u017b\u017c\u0005-\u0000\u0000\u017cV\u0001"+
		"\u0000\u0000\u0000\u017d\u017e\u0005*\u0000\u0000\u017eX\u0001\u0000\u0000"+
		"\u0000\u017f\u0180\u0005/\u0000\u0000\u0180Z\u0001\u0000\u0000\u0000\u0181"+
		"\u0182\u0005%\u0000\u0000\u0182\\\u0001\u0000\u0000\u0000\u0183\u0184"+
		"\u0005>\u0000\u0000\u0184^\u0001\u0000\u0000\u0000\u0185\u0186\u0005<"+
		"\u0000\u0000\u0186`\u0001\u0000\u0000\u0000\u0187\u0188\u0005>\u0000\u0000"+
		"\u0188\u0189\u0005=\u0000\u0000\u0189b\u0001\u0000\u0000\u0000\u018a\u018b"+
		"\u0005<\u0000\u0000\u018b\u018c\u0005=\u0000\u0000\u018cd\u0001\u0000"+
		"\u0000\u0000\u018d\u018e\u0005=\u0000\u0000\u018e\u018f\u0005=\u0000\u0000"+
		"\u018ff\u0001\u0000\u0000\u0000\u0190\u0191\u0005!\u0000\u0000\u0191\u0192"+
		"\u0005=\u0000\u0000\u0192h\u0001\u0000\u0000\u0000\u0193\u0194\u0005&"+
		"\u0000\u0000\u0194\u0195\u0005&\u0000\u0000\u0195j\u0001\u0000\u0000\u0000"+
		"\u0196\u0197\u0005|\u0000\u0000\u0197\u0198\u0005|\u0000\u0000\u0198l"+
		"\u0001\u0000\u0000\u0000\u0199\u019a\u0005!\u0000\u0000\u019an\u0001\u0000"+
		"\u0000\u0000\u019b\u019f\u0007\u0000\u0000\u0000\u019c\u019e\u0007\u0001"+
		"\u0000\u0000\u019d\u019c\u0001\u0000\u0000\u0000\u019e\u01a1\u0001\u0000"+
		"\u0000\u0000\u019f\u019d\u0001\u0000\u0000\u0000\u019f\u01a0\u0001\u0000"+
		"\u0000\u0000\u01a0p\u0001\u0000\u0000\u0000\u01a1\u019f\u0001\u0000\u0000"+
		"\u0000\u01a2\u01a4\u0007\u0002\u0000\u0000\u01a3\u01a2\u0001\u0000\u0000"+
		"\u0000\u01a4\u01a5\u0001\u0000\u0000\u0000\u01a5\u01a3\u0001\u0000\u0000"+
		"\u0000\u01a5\u01a6\u0001\u0000\u0000\u0000\u01a6r\u0001\u0000\u0000\u0000"+
		"\u01a7\u01a9\u0007\u0002\u0000\u0000\u01a8\u01a7\u0001\u0000\u0000\u0000"+
		"\u01a9\u01aa\u0001\u0000\u0000\u0000\u01aa\u01a8\u0001\u0000\u0000\u0000"+
		"\u01aa\u01ab\u0001\u0000\u0000\u0000\u01ab\u01ac\u0001\u0000\u0000\u0000"+
		"\u01ac\u01ae\u0005.\u0000\u0000\u01ad\u01af\u0007\u0002\u0000\u0000\u01ae"+
		"\u01ad\u0001\u0000\u0000\u0000\u01af\u01b0\u0001\u0000\u0000\u0000\u01b0"+
		"\u01ae\u0001\u0000\u0000\u0000\u01b0\u01b1\u0001\u0000\u0000\u0000\u01b1"+
		"t\u0001\u0000\u0000\u0000\u01b2\u01b8\u0005\"\u0000\u0000\u01b3\u01b7"+
		"\b\u0003\u0000\u0000\u01b4\u01b5\u0005\\\u0000\u0000\u01b5\u01b7\t\u0000"+
		"\u0000\u0000\u01b6\u01b3\u0001\u0000\u0000\u0000\u01b6\u01b4\u0001\u0000"+
		"\u0000\u0000\u01b7\u01ba\u0001\u0000\u0000\u0000\u01b8\u01b6\u0001\u0000"+
		"\u0000\u0000\u01b8\u01b9\u0001\u0000\u0000\u0000\u01b9\u01bb\u0001\u0000"+
		"\u0000\u0000\u01ba\u01b8\u0001\u0000\u0000\u0000\u01bb\u01bc\u0005\"\u0000"+
		"\u0000\u01bcv\u0001\u0000\u0000\u0000\u01bd\u01c1\u0005\'\u0000\u0000"+
		"\u01be\u01c2\b\u0004\u0000\u0000\u01bf\u01c0\u0005\\\u0000\u0000\u01c0"+
		"\u01c2\t\u0000\u0000\u0000\u01c1\u01be\u0001\u0000\u0000\u0000\u01c1\u01bf"+
		"\u0001\u0000\u0000\u0000\u01c2\u01c3\u0001\u0000\u0000\u0000\u01c3\u01c4"+
		"\u0005\'\u0000\u0000\u01c4x\u0001\u0000\u0000\u0000\u01c5\u01c6\u0005"+
		"/\u0000\u0000\u01c6\u01c7\u0005/\u0000\u0000\u01c7\u01cb\u0001\u0000\u0000"+
		"\u0000\u01c8\u01ca\b\u0005\u0000\u0000\u01c9\u01c8\u0001\u0000\u0000\u0000"+
		"\u01ca\u01cd\u0001\u0000\u0000\u0000\u01cb\u01c9\u0001\u0000\u0000\u0000"+
		"\u01cb\u01cc\u0001\u0000\u0000\u0000\u01cc\u01ce\u0001\u0000\u0000\u0000"+
		"\u01cd\u01cb\u0001\u0000\u0000\u0000\u01ce\u01cf\u0006<\u0006\u0000\u01cf"+
		"z\u0001\u0000\u0000\u0000\u01d0\u01d1\u0005/\u0000\u0000\u01d1\u01d2\u0005"+
		"*\u0000\u0000\u01d2\u01d6\u0001\u0000\u0000\u0000\u01d3\u01d5\t\u0000"+
		"\u0000\u0000\u01d4\u01d3\u0001\u0000\u0000\u0000\u01d5\u01d8\u0001\u0000"+
		"\u0000\u0000\u01d6\u01d7\u0001\u0000\u0000\u0000\u01d6\u01d4\u0001\u0000"+
		"\u0000\u0000\u01d7\u01d9\u0001\u0000\u0000\u0000\u01d8\u01d6\u0001\u0000"+
		"\u0000\u0000\u01d9\u01da\u0005*\u0000\u0000\u01da\u01db\u0005/\u0000\u0000"+
		"\u01db\u01dc\u0001\u0000\u0000\u0000\u01dc\u01dd\u0006=\u0006\u0000\u01dd"+
		"|\u0001\u0000\u0000\u0000\u01de\u01e0\u0005\r\u0000\u0000\u01df\u01de"+
		"\u0001\u0000\u0000\u0000\u01df\u01e0\u0001\u0000\u0000\u0000\u01e0\u01e1"+
		"\u0001\u0000\u0000\u0000\u01e1\u01e5\u0005\n\u0000\u0000\u01e2\u01e4\u0007"+
		"\u0006\u0000\u0000\u01e3\u01e2\u0001\u0000\u0000\u0000\u01e4\u01e7\u0001"+
		"\u0000\u0000\u0000\u01e5\u01e3\u0001\u0000\u0000\u0000\u01e5\u01e6\u0001"+
		"\u0000\u0000\u0000\u01e6\u01e9\u0001\u0000\u0000\u0000\u01e7\u01e5\u0001"+
		"\u0000\u0000\u0000\u01e8\u01df\u0001\u0000\u0000\u0000\u01e9\u01ea\u0001"+
		"\u0000\u0000\u0000\u01ea\u01e8\u0001\u0000\u0000\u0000\u01ea\u01eb\u0001"+
		"\u0000\u0000\u0000\u01eb\u01ec\u0001\u0000\u0000\u0000\u01ec\u01ed\u0006"+
		">\u0007\u0000\u01ed~\u0001\u0000\u0000\u0000\u01ee\u01f0\u0007\u0006\u0000"+
		"\u0000\u01ef\u01ee\u0001\u0000\u0000\u0000\u01f0\u01f1\u0001\u0000\u0000"+
		"\u0000\u01f1\u01ef\u0001\u0000\u0000\u0000\u01f1\u01f2\u0001\u0000\u0000"+
		"\u0000\u01f2\u01f3\u0001\u0000\u0000\u0000\u01f3\u01f4\u0006?\u0006\u0000"+
		"\u01f4\u0080\u0001\u0000\u0000\u0000\u000e\u0000\u019f\u01a5\u01aa\u01b0"+
		"\u01b6\u01b8\u01c1\u01cb\u01d6\u01df\u01e5\u01ea\u01f1\b\u0001\u001f\u0000"+
		"\u0001 \u0001\u0001!\u0002\u0001\"\u0003\u0001#\u0004\u0001$\u0005\u0006"+
		"\u0000\u0000\u0001>\u0006";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}