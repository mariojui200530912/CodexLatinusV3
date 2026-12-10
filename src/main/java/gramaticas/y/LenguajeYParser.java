// Generated from C:/Users/Hp/IntelliJProjects/CodexLatinusV3/src/main/antlr4/lenguajeY/LenguajeY.g4 by ANTLR 4.13.2
package gramaticas.y;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class LenguajeYParser extends Parser {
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
		COMENTARIO_BLOQUE=62, NEWLINE=63, WS=64, INDENT=65, DEDENT=66;
	public static final int
		RULE_programa = 0, RULE_seccionEstructuras = 1, RULE_estructuraDef = 2, 
		RULE_atributo = 3, RULE_seccionFunciones = 4, RULE_funcionDef = 5, RULE_parametros = 6, 
		RULE_parametro = 7, RULE_tipoDato = 8, RULE_instruccion = 9, RULE_declaracionLocal = 10, 
		RULE_acceso = 11, RULE_ifStmt = 12, RULE_switchStmt = 13, RULE_casoStmt = 14, 
		RULE_defaultStmt = 15, RULE_forStmt = 16, RULE_whileStmt = 17, RULE_doWhileStmt = 18, 
		RULE_argumentos = 19, RULE_expresion = 20;
	private static String[] makeRuleNames() {
		return new String[] {
			"programa", "seccionEstructuras", "estructuraDef", "atributo", "seccionFunciones", 
			"funcionDef", "parametros", "parametro", "tipoDato", "instruccion", "declaracionLocal", 
			"acceso", "ifStmt", "switchStmt", "casoStmt", "defaultStmt", "forStmt", 
			"whileStmt", "doWhileStmt", "argumentos", "expresion"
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
			"COMENTARIO_LINEA", "COMENTARIO_BLOQUE", "NEWLINE", "WS", "INDENT", "DEDENT"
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

	@Override
	public String getGrammarFileName() { return "LenguajeY.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public LenguajeYParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramaContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(LenguajeYParser.EOF, 0); }
		public SeccionEstructurasContext seccionEstructuras() {
			return getRuleContext(SeccionEstructurasContext.class,0);
		}
		public SeccionFuncionesContext seccionFunciones() {
			return getRuleContext(SeccionFuncionesContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(LenguajeYParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(LenguajeYParser.NEWLINE, i);
		}
		public ProgramaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_programa; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterPrograma(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitPrograma(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitPrograma(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramaContext programa() throws RecognitionException {
		ProgramaContext _localctx = new ProgramaContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_programa);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(45);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(42);
				match(NEWLINE);
				}
				}
				setState(47);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(59);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DEF_ESTRUCTURAS:
				{
				setState(48);
				seccionEstructuras();
				setState(52);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(49);
						match(NEWLINE);
						}
						} 
					}
					setState(54);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
				}
				setState(56);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==DEF_FUNCIONES) {
					{
					setState(55);
					seccionFunciones();
					}
				}

				}
				break;
			case DEF_FUNCIONES:
				{
				setState(58);
				seccionFunciones();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(64);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(61);
				match(NEWLINE);
				}
				}
				setState(66);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(67);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SeccionEstructurasContext extends ParserRuleContext {
		public TerminalNode DEF_ESTRUCTURAS() { return getToken(LenguajeYParser.DEF_ESTRUCTURAS, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(LenguajeYParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(LenguajeYParser.NEWLINE, i);
		}
		public List<EstructuraDefContext> estructuraDef() {
			return getRuleContexts(EstructuraDefContext.class);
		}
		public EstructuraDefContext estructuraDef(int i) {
			return getRuleContext(EstructuraDefContext.class,i);
		}
		public SeccionEstructurasContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_seccionEstructuras; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterSeccionEstructuras(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitSeccionEstructuras(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitSeccionEstructuras(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SeccionEstructurasContext seccionEstructuras() throws RecognitionException {
		SeccionEstructurasContext _localctx = new SeccionEstructurasContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_seccionEstructuras);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(69);
			match(DEF_ESTRUCTURAS);
			setState(70);
			match(NEWLINE);
			setState(75);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					setState(73);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case ESTRUCTURA:
						{
						setState(71);
						estructuraDef();
						}
						break;
					case NEWLINE:
						{
						setState(72);
						match(NEWLINE);
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					} 
				}
				setState(77);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EstructuraDefContext extends ParserRuleContext {
		public TerminalNode ESTRUCTURA() { return getToken(LenguajeYParser.ESTRUCTURA, 0); }
		public TerminalNode ID() { return getToken(LenguajeYParser.ID, 0); }
		public TerminalNode DOSPUNTOS() { return getToken(LenguajeYParser.DOSPUNTOS, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(LenguajeYParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(LenguajeYParser.NEWLINE, i);
		}
		public TerminalNode INDENT() { return getToken(LenguajeYParser.INDENT, 0); }
		public TerminalNode DEDENT() { return getToken(LenguajeYParser.DEDENT, 0); }
		public List<AtributoContext> atributo() {
			return getRuleContexts(AtributoContext.class);
		}
		public AtributoContext atributo(int i) {
			return getRuleContext(AtributoContext.class,i);
		}
		public EstructuraDefContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_estructuraDef; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterEstructuraDef(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitEstructuraDef(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitEstructuraDef(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EstructuraDefContext estructuraDef() throws RecognitionException {
		EstructuraDefContext _localctx = new EstructuraDefContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_estructuraDef);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(78);
			match(ESTRUCTURA);
			setState(79);
			match(ID);
			setState(80);
			match(DOSPUNTOS);
			setState(81);
			match(NEWLINE);
			setState(82);
			match(INDENT);
			setState(87);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -9151314442556801024L) != 0)) {
				{
				setState(85);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case T_ENTERO:
				case T_CADENA:
				case T_FLOTANTE:
				case T_CARACTER:
				case T_BOOL:
				case ID:
					{
					setState(83);
					atributo();
					}
					break;
				case NEWLINE:
					{
					setState(84);
					match(NEWLINE);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(89);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(90);
			match(DEDENT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AtributoContext extends ParserRuleContext {
		public TipoDatoContext tipoDato() {
			return getRuleContext(TipoDatoContext.class,0);
		}
		public TerminalNode ID() { return getToken(LenguajeYParser.ID, 0); }
		public TerminalNode NEWLINE() { return getToken(LenguajeYParser.NEWLINE, 0); }
		public List<TerminalNode> CORCHETE_A() { return getTokens(LenguajeYParser.CORCHETE_A); }
		public TerminalNode CORCHETE_A(int i) {
			return getToken(LenguajeYParser.CORCHETE_A, i);
		}
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public List<TerminalNode> CORCHETE_C() { return getTokens(LenguajeYParser.CORCHETE_C); }
		public TerminalNode CORCHETE_C(int i) {
			return getToken(LenguajeYParser.CORCHETE_C, i);
		}
		public AtributoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_atributo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterAtributo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitAtributo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitAtributo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AtributoContext atributo() throws RecognitionException {
		AtributoContext _localctx = new AtributoContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_atributo);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(92);
			tipoDato();
			setState(93);
			match(ID);
			setState(100);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==CORCHETE_A) {
				{
				{
				setState(94);
				match(CORCHETE_A);
				setState(95);
				expresion(0);
				setState(96);
				match(CORCHETE_C);
				}
				}
				setState(102);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(103);
			match(NEWLINE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SeccionFuncionesContext extends ParserRuleContext {
		public TerminalNode DEF_FUNCIONES() { return getToken(LenguajeYParser.DEF_FUNCIONES, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(LenguajeYParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(LenguajeYParser.NEWLINE, i);
		}
		public List<FuncionDefContext> funcionDef() {
			return getRuleContexts(FuncionDefContext.class);
		}
		public FuncionDefContext funcionDef(int i) {
			return getRuleContext(FuncionDefContext.class,i);
		}
		public SeccionFuncionesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_seccionFunciones; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterSeccionFunciones(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitSeccionFunciones(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitSeccionFunciones(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SeccionFuncionesContext seccionFunciones() throws RecognitionException {
		SeccionFuncionesContext _localctx = new SeccionFuncionesContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_seccionFunciones);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(105);
			match(DEF_FUNCIONES);
			setState(106);
			match(NEWLINE);
			setState(111);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,11,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					setState(109);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case DEFINIR:
						{
						setState(107);
						funcionDef();
						}
						break;
					case NEWLINE:
						{
						setState(108);
						match(NEWLINE);
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					} 
				}
				setState(113);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,11,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FuncionDefContext extends ParserRuleContext {
		public TerminalNode DEFINIR() { return getToken(LenguajeYParser.DEFINIR, 0); }
		public TerminalNode ID() { return getToken(LenguajeYParser.ID, 0); }
		public TerminalNode PAREN_A() { return getToken(LenguajeYParser.PAREN_A, 0); }
		public TerminalNode PAREN_C() { return getToken(LenguajeYParser.PAREN_C, 0); }
		public TerminalNode DOSPUNTOS() { return getToken(LenguajeYParser.DOSPUNTOS, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(LenguajeYParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(LenguajeYParser.NEWLINE, i);
		}
		public TerminalNode INDENT() { return getToken(LenguajeYParser.INDENT, 0); }
		public TerminalNode DEDENT() { return getToken(LenguajeYParser.DEDENT, 0); }
		public TerminalNode FUNCION() { return getToken(LenguajeYParser.FUNCION, 0); }
		public ParametrosContext parametros() {
			return getRuleContext(ParametrosContext.class,0);
		}
		public TerminalNode FLECHA() { return getToken(LenguajeYParser.FLECHA, 0); }
		public TipoDatoContext tipoDato() {
			return getRuleContext(TipoDatoContext.class,0);
		}
		public List<InstruccionContext> instruccion() {
			return getRuleContexts(InstruccionContext.class);
		}
		public InstruccionContext instruccion(int i) {
			return getRuleContext(InstruccionContext.class,i);
		}
		public FuncionDefContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_funcionDef; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterFuncionDef(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitFuncionDef(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitFuncionDef(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FuncionDefContext funcionDef() throws RecognitionException {
		FuncionDefContext _localctx = new FuncionDefContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_funcionDef);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(114);
			match(DEFINIR);
			setState(116);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==FUNCION) {
				{
				setState(115);
				match(FUNCION);
				}
			}

			setState(118);
			match(ID);
			setState(119);
			match(PAREN_A);
			setState(121);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 72057680197320704L) != 0)) {
				{
				setState(120);
				parametros();
				}
			}

			setState(123);
			match(PAREN_C);
			setState(126);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==FLECHA) {
				{
				setState(124);
				match(FLECHA);
				setState(125);
				tipoDato();
				}
			}

			setState(128);
			match(DOSPUNTOS);
			setState(129);
			match(NEWLINE);
			setState(130);
			match(INDENT);
			setState(135);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -9151314442550013496L) != 0)) {
				{
				setState(133);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case ESTRUCTURA:
				case RETORNAR:
				case ROMPER:
				case SI:
				case ELEGIR:
				case PARA:
				case MIENTRAS:
				case HACER:
				case CONTINUAR:
				case IMPRIMIR_RES:
				case LEER_RES:
				case T_ENTERO:
				case T_CADENA:
				case T_FLOTANTE:
				case T_CARACTER:
				case T_BOOL:
				case ID:
					{
					setState(131);
					instruccion();
					}
					break;
				case NEWLINE:
					{
					setState(132);
					match(NEWLINE);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(137);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(138);
			match(DEDENT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParametrosContext extends ParserRuleContext {
		public List<ParametroContext> parametro() {
			return getRuleContexts(ParametroContext.class);
		}
		public ParametroContext parametro(int i) {
			return getRuleContext(ParametroContext.class,i);
		}
		public List<TerminalNode> COMA() { return getTokens(LenguajeYParser.COMA); }
		public TerminalNode COMA(int i) {
			return getToken(LenguajeYParser.COMA, i);
		}
		public ParametrosContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parametros; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterParametros(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitParametros(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitParametros(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParametrosContext parametros() throws RecognitionException {
		ParametrosContext _localctx = new ParametrosContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_parametros);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(140);
			parametro();
			setState(145);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMA) {
				{
				{
				setState(141);
				match(COMA);
				setState(142);
				parametro();
				}
				}
				setState(147);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParametroContext extends ParserRuleContext {
		public TipoDatoContext tipoDato() {
			return getRuleContext(TipoDatoContext.class,0);
		}
		public TerminalNode ID() { return getToken(LenguajeYParser.ID, 0); }
		public TerminalNode LLAVE_A() { return getToken(LenguajeYParser.LLAVE_A, 0); }
		public TerminalNode LLAVE_C() { return getToken(LenguajeYParser.LLAVE_C, 0); }
		public List<TerminalNode> CORCHETE_A() { return getTokens(LenguajeYParser.CORCHETE_A); }
		public TerminalNode CORCHETE_A(int i) {
			return getToken(LenguajeYParser.CORCHETE_A, i);
		}
		public List<TerminalNode> CORCHETE_C() { return getTokens(LenguajeYParser.CORCHETE_C); }
		public TerminalNode CORCHETE_C(int i) {
			return getToken(LenguajeYParser.CORCHETE_C, i);
		}
		public ParametroContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parametro; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterParametro(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitParametro(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitParametro(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParametroContext parametro() throws RecognitionException {
		ParametroContext _localctx = new ParametroContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_parametro);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(156);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CORCHETE_A:
				{
				setState(150); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(148);
					match(CORCHETE_A);
					setState(149);
					match(CORCHETE_C);
					}
					}
					setState(152); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==CORCHETE_A );
				}
				break;
			case LLAVE_A:
				{
				setState(154);
				match(LLAVE_A);
				setState(155);
				match(LLAVE_C);
				}
				break;
			case T_ENTERO:
			case T_CADENA:
			case T_FLOTANTE:
			case T_CARACTER:
			case T_BOOL:
			case ID:
				break;
			default:
				break;
			}
			setState(158);
			tipoDato();
			setState(159);
			match(ID);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TipoDatoContext extends ParserRuleContext {
		public TerminalNode T_ENTERO() { return getToken(LenguajeYParser.T_ENTERO, 0); }
		public TerminalNode T_CADENA() { return getToken(LenguajeYParser.T_CADENA, 0); }
		public TerminalNode T_FLOTANTE() { return getToken(LenguajeYParser.T_FLOTANTE, 0); }
		public TerminalNode T_CARACTER() { return getToken(LenguajeYParser.T_CARACTER, 0); }
		public TerminalNode T_BOOL() { return getToken(LenguajeYParser.T_BOOL, 0); }
		public TerminalNode ID() { return getToken(LenguajeYParser.ID, 0); }
		public TipoDatoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tipoDato; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterTipoDato(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitTipoDato(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitTipoDato(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TipoDatoContext tipoDato() throws RecognitionException {
		TipoDatoContext _localctx = new TipoDatoContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_tipoDato);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(161);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 72057594297974784L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InstruccionContext extends ParserRuleContext {
		public InstruccionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_instruccion; }
	 
		public InstruccionContext() { }
		public void copyFrom(InstruccionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InstRetornoContext extends InstruccionContext {
		public TerminalNode RETORNAR() { return getToken(LenguajeYParser.RETORNAR, 0); }
		public TerminalNode NEWLINE() { return getToken(LenguajeYParser.NEWLINE, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode PUNTOCOMA() { return getToken(LenguajeYParser.PUNTOCOMA, 0); }
		public InstRetornoContext(InstruccionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterInstRetorno(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitInstRetorno(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitInstRetorno(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InstForContext extends InstruccionContext {
		public ForStmtContext forStmt() {
			return getRuleContext(ForStmtContext.class,0);
		}
		public InstForContext(InstruccionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterInstFor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitInstFor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitInstFor(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InstSwitchContext extends InstruccionContext {
		public SwitchStmtContext switchStmt() {
			return getRuleContext(SwitchStmtContext.class,0);
		}
		public InstSwitchContext(InstruccionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterInstSwitch(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitInstSwitch(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitInstSwitch(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InstLeerContext extends InstruccionContext {
		public TerminalNode LEER_RES() { return getToken(LenguajeYParser.LEER_RES, 0); }
		public TerminalNode PAREN_A() { return getToken(LenguajeYParser.PAREN_A, 0); }
		public TerminalNode PAREN_C() { return getToken(LenguajeYParser.PAREN_C, 0); }
		public TerminalNode NEWLINE() { return getToken(LenguajeYParser.NEWLINE, 0); }
		public TerminalNode PUNTOCOMA() { return getToken(LenguajeYParser.PUNTOCOMA, 0); }
		public InstLeerContext(InstruccionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterInstLeer(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitInstLeer(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitInstLeer(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InstEstructuraContext extends InstruccionContext {
		public EstructuraDefContext estructuraDef() {
			return getRuleContext(EstructuraDefContext.class,0);
		}
		public InstEstructuraContext(InstruccionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterInstEstructura(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitInstEstructura(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitInstEstructura(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InstContinuarContext extends InstruccionContext {
		public TerminalNode CONTINUAR() { return getToken(LenguajeYParser.CONTINUAR, 0); }
		public TerminalNode NEWLINE() { return getToken(LenguajeYParser.NEWLINE, 0); }
		public TerminalNode PUNTOCOMA() { return getToken(LenguajeYParser.PUNTOCOMA, 0); }
		public InstContinuarContext(InstruccionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterInstContinuar(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitInstContinuar(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitInstContinuar(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InstWhileContext extends InstruccionContext {
		public WhileStmtContext whileStmt() {
			return getRuleContext(WhileStmtContext.class,0);
		}
		public InstWhileContext(InstruccionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterInstWhile(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitInstWhile(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitInstWhile(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InstLlamadaContext extends InstruccionContext {
		public TerminalNode ID() { return getToken(LenguajeYParser.ID, 0); }
		public TerminalNode PAREN_A() { return getToken(LenguajeYParser.PAREN_A, 0); }
		public TerminalNode PAREN_C() { return getToken(LenguajeYParser.PAREN_C, 0); }
		public TerminalNode NEWLINE() { return getToken(LenguajeYParser.NEWLINE, 0); }
		public ArgumentosContext argumentos() {
			return getRuleContext(ArgumentosContext.class,0);
		}
		public TerminalNode PUNTOCOMA() { return getToken(LenguajeYParser.PUNTOCOMA, 0); }
		public InstLlamadaContext(InstruccionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterInstLlamada(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitInstLlamada(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitInstLlamada(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InstIfContext extends InstruccionContext {
		public IfStmtContext ifStmt() {
			return getRuleContext(IfStmtContext.class,0);
		}
		public InstIfContext(InstruccionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterInstIf(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitInstIf(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitInstIf(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InstDeclaracionContext extends InstruccionContext {
		public DeclaracionLocalContext declaracionLocal() {
			return getRuleContext(DeclaracionLocalContext.class,0);
		}
		public TerminalNode NEWLINE() { return getToken(LenguajeYParser.NEWLINE, 0); }
		public TerminalNode PUNTOCOMA() { return getToken(LenguajeYParser.PUNTOCOMA, 0); }
		public InstDeclaracionContext(InstruccionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterInstDeclaracion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitInstDeclaracion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitInstDeclaracion(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InstDoWhileContext extends InstruccionContext {
		public DoWhileStmtContext doWhileStmt() {
			return getRuleContext(DoWhileStmtContext.class,0);
		}
		public InstDoWhileContext(InstruccionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterInstDoWhile(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitInstDoWhile(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitInstDoWhile(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InstImprimirContext extends InstruccionContext {
		public TerminalNode IMPRIMIR_RES() { return getToken(LenguajeYParser.IMPRIMIR_RES, 0); }
		public TerminalNode PAREN_A() { return getToken(LenguajeYParser.PAREN_A, 0); }
		public TerminalNode PAREN_C() { return getToken(LenguajeYParser.PAREN_C, 0); }
		public TerminalNode NEWLINE() { return getToken(LenguajeYParser.NEWLINE, 0); }
		public ArgumentosContext argumentos() {
			return getRuleContext(ArgumentosContext.class,0);
		}
		public TerminalNode PUNTOCOMA() { return getToken(LenguajeYParser.PUNTOCOMA, 0); }
		public InstImprimirContext(InstruccionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterInstImprimir(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitInstImprimir(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitInstImprimir(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InstAsignacionContext extends InstruccionContext {
		public AccesoContext acceso() {
			return getRuleContext(AccesoContext.class,0);
		}
		public TerminalNode IGUAL() { return getToken(LenguajeYParser.IGUAL, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode NEWLINE() { return getToken(LenguajeYParser.NEWLINE, 0); }
		public TerminalNode PUNTOCOMA() { return getToken(LenguajeYParser.PUNTOCOMA, 0); }
		public InstAsignacionContext(InstruccionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterInstAsignacion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitInstAsignacion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitInstAsignacion(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InstDecContext extends InstruccionContext {
		public AccesoContext acceso() {
			return getRuleContext(AccesoContext.class,0);
		}
		public TerminalNode MENOS_MENOS() { return getToken(LenguajeYParser.MENOS_MENOS, 0); }
		public TerminalNode NEWLINE() { return getToken(LenguajeYParser.NEWLINE, 0); }
		public TerminalNode PUNTOCOMA() { return getToken(LenguajeYParser.PUNTOCOMA, 0); }
		public InstDecContext(InstruccionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterInstDec(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitInstDec(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitInstDec(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InstRomperContext extends InstruccionContext {
		public TerminalNode ROMPER() { return getToken(LenguajeYParser.ROMPER, 0); }
		public TerminalNode NEWLINE() { return getToken(LenguajeYParser.NEWLINE, 0); }
		public TerminalNode PUNTOCOMA() { return getToken(LenguajeYParser.PUNTOCOMA, 0); }
		public InstRomperContext(InstruccionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterInstRomper(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitInstRomper(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitInstRomper(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InstIncContext extends InstruccionContext {
		public AccesoContext acceso() {
			return getRuleContext(AccesoContext.class,0);
		}
		public TerminalNode MAS_MAS() { return getToken(LenguajeYParser.MAS_MAS, 0); }
		public TerminalNode NEWLINE() { return getToken(LenguajeYParser.NEWLINE, 0); }
		public TerminalNode PUNTOCOMA() { return getToken(LenguajeYParser.PUNTOCOMA, 0); }
		public InstIncContext(InstruccionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterInstInc(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitInstInc(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitInstInc(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InstruccionContext instruccion() throws RecognitionException {
		InstruccionContext _localctx = new InstruccionContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_instruccion);
		int _la;
		try {
			setState(242);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,33,_ctx) ) {
			case 1:
				_localctx = new InstEstructuraContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(163);
				estructuraDef();
				}
				break;
			case 2:
				_localctx = new InstDeclaracionContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(164);
				declaracionLocal();
				setState(166);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==PUNTOCOMA) {
					{
					setState(165);
					match(PUNTOCOMA);
					}
				}

				setState(168);
				match(NEWLINE);
				}
				break;
			case 3:
				_localctx = new InstAsignacionContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(170);
				acceso();
				setState(171);
				match(IGUAL);
				setState(172);
				expresion(0);
				setState(174);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==PUNTOCOMA) {
					{
					setState(173);
					match(PUNTOCOMA);
					}
				}

				setState(176);
				match(NEWLINE);
				}
				break;
			case 4:
				_localctx = new InstIncContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(178);
				acceso();
				setState(179);
				match(MAS_MAS);
				setState(181);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==PUNTOCOMA) {
					{
					setState(180);
					match(PUNTOCOMA);
					}
				}

				setState(183);
				match(NEWLINE);
				}
				break;
			case 5:
				_localctx = new InstDecContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(185);
				acceso();
				setState(186);
				match(MENOS_MENOS);
				setState(188);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==PUNTOCOMA) {
					{
					setState(187);
					match(PUNTOCOMA);
					}
				}

				setState(190);
				match(NEWLINE);
				}
				break;
			case 6:
				_localctx = new InstLlamadaContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(192);
				match(ID);
				setState(193);
				match(PAREN_A);
				setState(195);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2269827479354474496L) != 0)) {
					{
					setState(194);
					argumentos();
					}
				}

				setState(197);
				match(PAREN_C);
				setState(199);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==PUNTOCOMA) {
					{
					setState(198);
					match(PUNTOCOMA);
					}
				}

				setState(201);
				match(NEWLINE);
				}
				break;
			case 7:
				_localctx = new InstRetornoContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(202);
				match(RETORNAR);
				setState(204);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2269827479354474496L) != 0)) {
					{
					setState(203);
					expresion(0);
					}
				}

				setState(207);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==PUNTOCOMA) {
					{
					setState(206);
					match(PUNTOCOMA);
					}
				}

				setState(209);
				match(NEWLINE);
				}
				break;
			case 8:
				_localctx = new InstRomperContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(210);
				match(ROMPER);
				setState(212);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==PUNTOCOMA) {
					{
					setState(211);
					match(PUNTOCOMA);
					}
				}

				setState(214);
				match(NEWLINE);
				}
				break;
			case 9:
				_localctx = new InstContinuarContext(_localctx);
				enterOuterAlt(_localctx, 9);
				{
				setState(215);
				match(CONTINUAR);
				setState(217);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==PUNTOCOMA) {
					{
					setState(216);
					match(PUNTOCOMA);
					}
				}

				setState(219);
				match(NEWLINE);
				}
				break;
			case 10:
				_localctx = new InstImprimirContext(_localctx);
				enterOuterAlt(_localctx, 10);
				{
				setState(220);
				match(IMPRIMIR_RES);
				setState(221);
				match(PAREN_A);
				setState(223);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2269827479354474496L) != 0)) {
					{
					setState(222);
					argumentos();
					}
				}

				setState(225);
				match(PAREN_C);
				setState(227);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==PUNTOCOMA) {
					{
					setState(226);
					match(PUNTOCOMA);
					}
				}

				setState(229);
				match(NEWLINE);
				}
				break;
			case 11:
				_localctx = new InstLeerContext(_localctx);
				enterOuterAlt(_localctx, 11);
				{
				setState(230);
				match(LEER_RES);
				setState(231);
				match(PAREN_A);
				setState(232);
				match(PAREN_C);
				setState(234);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==PUNTOCOMA) {
					{
					setState(233);
					match(PUNTOCOMA);
					}
				}

				setState(236);
				match(NEWLINE);
				}
				break;
			case 12:
				_localctx = new InstIfContext(_localctx);
				enterOuterAlt(_localctx, 12);
				{
				setState(237);
				ifStmt();
				}
				break;
			case 13:
				_localctx = new InstSwitchContext(_localctx);
				enterOuterAlt(_localctx, 13);
				{
				setState(238);
				switchStmt();
				}
				break;
			case 14:
				_localctx = new InstForContext(_localctx);
				enterOuterAlt(_localctx, 14);
				{
				setState(239);
				forStmt();
				}
				break;
			case 15:
				_localctx = new InstWhileContext(_localctx);
				enterOuterAlt(_localctx, 15);
				{
				setState(240);
				whileStmt();
				}
				break;
			case 16:
				_localctx = new InstDoWhileContext(_localctx);
				enterOuterAlt(_localctx, 16);
				{
				setState(241);
				doWhileStmt();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclaracionLocalContext extends ParserRuleContext {
		public TipoDatoContext tipoDato() {
			return getRuleContext(TipoDatoContext.class,0);
		}
		public TerminalNode ID() { return getToken(LenguajeYParser.ID, 0); }
		public List<TerminalNode> CORCHETE_A() { return getTokens(LenguajeYParser.CORCHETE_A); }
		public TerminalNode CORCHETE_A(int i) {
			return getToken(LenguajeYParser.CORCHETE_A, i);
		}
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public List<TerminalNode> CORCHETE_C() { return getTokens(LenguajeYParser.CORCHETE_C); }
		public TerminalNode CORCHETE_C(int i) {
			return getToken(LenguajeYParser.CORCHETE_C, i);
		}
		public TerminalNode IGUAL() { return getToken(LenguajeYParser.IGUAL, 0); }
		public DeclaracionLocalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaracionLocal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterDeclaracionLocal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitDeclaracionLocal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitDeclaracionLocal(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclaracionLocalContext declaracionLocal() throws RecognitionException {
		DeclaracionLocalContext _localctx = new DeclaracionLocalContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_declaracionLocal);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(244);
			tipoDato();
			setState(245);
			match(ID);
			setState(252);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==CORCHETE_A) {
				{
				{
				setState(246);
				match(CORCHETE_A);
				setState(247);
				expresion(0);
				setState(248);
				match(CORCHETE_C);
				}
				}
				setState(254);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(257);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IGUAL) {
				{
				setState(255);
				match(IGUAL);
				setState(256);
				expresion(0);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AccesoContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(LenguajeYParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(LenguajeYParser.ID, i);
		}
		public List<TerminalNode> PUNTO() { return getTokens(LenguajeYParser.PUNTO); }
		public TerminalNode PUNTO(int i) {
			return getToken(LenguajeYParser.PUNTO, i);
		}
		public List<TerminalNode> CORCHETE_A() { return getTokens(LenguajeYParser.CORCHETE_A); }
		public TerminalNode CORCHETE_A(int i) {
			return getToken(LenguajeYParser.CORCHETE_A, i);
		}
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public List<TerminalNode> CORCHETE_C() { return getTokens(LenguajeYParser.CORCHETE_C); }
		public TerminalNode CORCHETE_C(int i) {
			return getToken(LenguajeYParser.CORCHETE_C, i);
		}
		public AccesoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_acceso; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterAcceso(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitAcceso(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitAcceso(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AccesoContext acceso() throws RecognitionException {
		AccesoContext _localctx = new AccesoContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_acceso);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(259);
			match(ID);
			setState(268);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,37,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					setState(266);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case PUNTO:
						{
						setState(260);
						match(PUNTO);
						setState(261);
						match(ID);
						}
						break;
					case CORCHETE_A:
						{
						setState(262);
						match(CORCHETE_A);
						setState(263);
						expresion(0);
						setState(264);
						match(CORCHETE_C);
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					} 
				}
				setState(270);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,37,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfStmtContext extends ParserRuleContext {
		public TerminalNode SI() { return getToken(LenguajeYParser.SI, 0); }
		public List<TerminalNode> PAREN_A() { return getTokens(LenguajeYParser.PAREN_A); }
		public TerminalNode PAREN_A(int i) {
			return getToken(LenguajeYParser.PAREN_A, i);
		}
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public List<TerminalNode> PAREN_C() { return getTokens(LenguajeYParser.PAREN_C); }
		public TerminalNode PAREN_C(int i) {
			return getToken(LenguajeYParser.PAREN_C, i);
		}
		public List<TerminalNode> ENTONCES() { return getTokens(LenguajeYParser.ENTONCES); }
		public TerminalNode ENTONCES(int i) {
			return getToken(LenguajeYParser.ENTONCES, i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(LenguajeYParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(LenguajeYParser.NEWLINE, i);
		}
		public List<TerminalNode> INDENT() { return getTokens(LenguajeYParser.INDENT); }
		public TerminalNode INDENT(int i) {
			return getToken(LenguajeYParser.INDENT, i);
		}
		public List<TerminalNode> DEDENT() { return getTokens(LenguajeYParser.DEDENT); }
		public TerminalNode DEDENT(int i) {
			return getToken(LenguajeYParser.DEDENT, i);
		}
		public List<InstruccionContext> instruccion() {
			return getRuleContexts(InstruccionContext.class);
		}
		public InstruccionContext instruccion(int i) {
			return getRuleContext(InstruccionContext.class,i);
		}
		public List<TerminalNode> SINO() { return getTokens(LenguajeYParser.SINO); }
		public TerminalNode SINO(int i) {
			return getToken(LenguajeYParser.SINO, i);
		}
		public TerminalNode CONTRARIO() { return getToken(LenguajeYParser.CONTRARIO, 0); }
		public IfStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterIfStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitIfStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitIfStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IfStmtContext ifStmt() throws RecognitionException {
		IfStmtContext _localctx = new IfStmtContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_ifStmt);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(271);
			match(SI);
			setState(272);
			match(PAREN_A);
			setState(273);
			expresion(0);
			setState(274);
			match(PAREN_C);
			setState(275);
			match(ENTONCES);
			setState(276);
			match(NEWLINE);
			setState(277);
			match(INDENT);
			setState(282);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -9151314442550013496L) != 0)) {
				{
				setState(280);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case ESTRUCTURA:
				case RETORNAR:
				case ROMPER:
				case SI:
				case ELEGIR:
				case PARA:
				case MIENTRAS:
				case HACER:
				case CONTINUAR:
				case IMPRIMIR_RES:
				case LEER_RES:
				case T_ENTERO:
				case T_CADENA:
				case T_FLOTANTE:
				case T_CARACTER:
				case T_BOOL:
				case ID:
					{
					setState(278);
					instruccion();
					}
					break;
				case NEWLINE:
					{
					setState(279);
					match(NEWLINE);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(284);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(285);
			match(DEDENT);
			setState(310);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,43,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(289);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==NEWLINE) {
						{
						{
						setState(286);
						match(NEWLINE);
						}
						}
						setState(291);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					setState(292);
					match(SINO);
					setState(293);
					match(PAREN_A);
					setState(294);
					expresion(0);
					setState(295);
					match(PAREN_C);
					setState(296);
					match(ENTONCES);
					setState(297);
					match(NEWLINE);
					setState(298);
					match(INDENT);
					setState(303);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -9151314442550013496L) != 0)) {
						{
						setState(301);
						_errHandler.sync(this);
						switch (_input.LA(1)) {
						case ESTRUCTURA:
						case RETORNAR:
						case ROMPER:
						case SI:
						case ELEGIR:
						case PARA:
						case MIENTRAS:
						case HACER:
						case CONTINUAR:
						case IMPRIMIR_RES:
						case LEER_RES:
						case T_ENTERO:
						case T_CADENA:
						case T_FLOTANTE:
						case T_CARACTER:
						case T_BOOL:
						case ID:
							{
							setState(299);
							instruccion();
							}
							break;
						case NEWLINE:
							{
							setState(300);
							match(NEWLINE);
							}
							break;
						default:
							throw new NoViableAltException(this);
						}
						}
						setState(305);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					setState(306);
					match(DEDENT);
					}
					} 
				}
				setState(312);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,43,_ctx);
			}
			setState(330);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,47,_ctx) ) {
			case 1:
				{
				setState(316);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NEWLINE) {
					{
					{
					setState(313);
					match(NEWLINE);
					}
					}
					setState(318);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(319);
				match(CONTRARIO);
				setState(320);
				match(NEWLINE);
				setState(321);
				match(INDENT);
				setState(326);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -9151314442550013496L) != 0)) {
					{
					setState(324);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case ESTRUCTURA:
					case RETORNAR:
					case ROMPER:
					case SI:
					case ELEGIR:
					case PARA:
					case MIENTRAS:
					case HACER:
					case CONTINUAR:
					case IMPRIMIR_RES:
					case LEER_RES:
					case T_ENTERO:
					case T_CADENA:
					case T_FLOTANTE:
					case T_CARACTER:
					case T_BOOL:
					case ID:
						{
						setState(322);
						instruccion();
						}
						break;
					case NEWLINE:
						{
						setState(323);
						match(NEWLINE);
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					}
					setState(328);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(329);
				match(DEDENT);
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SwitchStmtContext extends ParserRuleContext {
		public TerminalNode ELEGIR() { return getToken(LenguajeYParser.ELEGIR, 0); }
		public TerminalNode PAREN_A() { return getToken(LenguajeYParser.PAREN_A, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode PAREN_C() { return getToken(LenguajeYParser.PAREN_C, 0); }
		public TerminalNode DOSPUNTOS() { return getToken(LenguajeYParser.DOSPUNTOS, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(LenguajeYParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(LenguajeYParser.NEWLINE, i);
		}
		public TerminalNode INDENT() { return getToken(LenguajeYParser.INDENT, 0); }
		public TerminalNode DEDENT() { return getToken(LenguajeYParser.DEDENT, 0); }
		public List<CasoStmtContext> casoStmt() {
			return getRuleContexts(CasoStmtContext.class);
		}
		public CasoStmtContext casoStmt(int i) {
			return getRuleContext(CasoStmtContext.class,i);
		}
		public List<DefaultStmtContext> defaultStmt() {
			return getRuleContexts(DefaultStmtContext.class);
		}
		public DefaultStmtContext defaultStmt(int i) {
			return getRuleContext(DefaultStmtContext.class,i);
		}
		public SwitchStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_switchStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterSwitchStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitSwitchStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitSwitchStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SwitchStmtContext switchStmt() throws RecognitionException {
		SwitchStmtContext _localctx = new SwitchStmtContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_switchStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(332);
			match(ELEGIR);
			setState(333);
			match(PAREN_A);
			setState(334);
			expresion(0);
			setState(335);
			match(PAREN_C);
			setState(336);
			match(DOSPUNTOS);
			setState(337);
			match(NEWLINE);
			setState(338);
			match(INDENT);
			setState(344);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -9223372036854751232L) != 0)) {
				{
				setState(342);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case CASO:
					{
					setState(339);
					casoStmt();
					}
					break;
				case SIEMPRE:
					{
					setState(340);
					defaultStmt();
					}
					break;
				case NEWLINE:
					{
					setState(341);
					match(NEWLINE);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(346);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(347);
			match(DEDENT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CasoStmtContext extends ParserRuleContext {
		public TerminalNode CASO() { return getToken(LenguajeYParser.CASO, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode DOSPUNTOS() { return getToken(LenguajeYParser.DOSPUNTOS, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(LenguajeYParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(LenguajeYParser.NEWLINE, i);
		}
		public TerminalNode INDENT() { return getToken(LenguajeYParser.INDENT, 0); }
		public TerminalNode DEDENT() { return getToken(LenguajeYParser.DEDENT, 0); }
		public List<InstruccionContext> instruccion() {
			return getRuleContexts(InstruccionContext.class);
		}
		public InstruccionContext instruccion(int i) {
			return getRuleContext(InstruccionContext.class,i);
		}
		public CasoStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_casoStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterCasoStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitCasoStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitCasoStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CasoStmtContext casoStmt() throws RecognitionException {
		CasoStmtContext _localctx = new CasoStmtContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_casoStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(349);
			match(CASO);
			setState(350);
			expresion(0);
			setState(351);
			match(DOSPUNTOS);
			setState(352);
			match(NEWLINE);
			setState(353);
			match(INDENT);
			setState(358);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -9151314442550013496L) != 0)) {
				{
				setState(356);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case ESTRUCTURA:
				case RETORNAR:
				case ROMPER:
				case SI:
				case ELEGIR:
				case PARA:
				case MIENTRAS:
				case HACER:
				case CONTINUAR:
				case IMPRIMIR_RES:
				case LEER_RES:
				case T_ENTERO:
				case T_CADENA:
				case T_FLOTANTE:
				case T_CARACTER:
				case T_BOOL:
				case ID:
					{
					setState(354);
					instruccion();
					}
					break;
				case NEWLINE:
					{
					setState(355);
					match(NEWLINE);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(360);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(361);
			match(DEDENT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DefaultStmtContext extends ParserRuleContext {
		public TerminalNode SIEMPRE() { return getToken(LenguajeYParser.SIEMPRE, 0); }
		public TerminalNode DOSPUNTOS() { return getToken(LenguajeYParser.DOSPUNTOS, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(LenguajeYParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(LenguajeYParser.NEWLINE, i);
		}
		public TerminalNode INDENT() { return getToken(LenguajeYParser.INDENT, 0); }
		public TerminalNode DEDENT() { return getToken(LenguajeYParser.DEDENT, 0); }
		public List<InstruccionContext> instruccion() {
			return getRuleContexts(InstruccionContext.class);
		}
		public InstruccionContext instruccion(int i) {
			return getRuleContext(InstruccionContext.class,i);
		}
		public DefaultStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_defaultStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterDefaultStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitDefaultStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitDefaultStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DefaultStmtContext defaultStmt() throws RecognitionException {
		DefaultStmtContext _localctx = new DefaultStmtContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_defaultStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(363);
			match(SIEMPRE);
			setState(364);
			match(DOSPUNTOS);
			setState(365);
			match(NEWLINE);
			setState(366);
			match(INDENT);
			setState(371);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -9151314442550013496L) != 0)) {
				{
				setState(369);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case ESTRUCTURA:
				case RETORNAR:
				case ROMPER:
				case SI:
				case ELEGIR:
				case PARA:
				case MIENTRAS:
				case HACER:
				case CONTINUAR:
				case IMPRIMIR_RES:
				case LEER_RES:
				case T_ENTERO:
				case T_CADENA:
				case T_FLOTANTE:
				case T_CARACTER:
				case T_BOOL:
				case ID:
					{
					setState(367);
					instruccion();
					}
					break;
				case NEWLINE:
					{
					setState(368);
					match(NEWLINE);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(373);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(374);
			match(DEDENT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForStmtContext extends ParserRuleContext {
		public TerminalNode PARA() { return getToken(LenguajeYParser.PARA, 0); }
		public TerminalNode PAREN_A() { return getToken(LenguajeYParser.PAREN_A, 0); }
		public List<TerminalNode> PUNTOCOMA() { return getTokens(LenguajeYParser.PUNTOCOMA); }
		public TerminalNode PUNTOCOMA(int i) {
			return getToken(LenguajeYParser.PUNTOCOMA, i);
		}
		public TerminalNode PAREN_C() { return getToken(LenguajeYParser.PAREN_C, 0); }
		public TerminalNode DOSPUNTOS() { return getToken(LenguajeYParser.DOSPUNTOS, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(LenguajeYParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(LenguajeYParser.NEWLINE, i);
		}
		public TerminalNode INDENT() { return getToken(LenguajeYParser.INDENT, 0); }
		public TerminalNode DEDENT() { return getToken(LenguajeYParser.DEDENT, 0); }
		public DeclaracionLocalContext declaracionLocal() {
			return getRuleContext(DeclaracionLocalContext.class,0);
		}
		public List<AccesoContext> acceso() {
			return getRuleContexts(AccesoContext.class);
		}
		public AccesoContext acceso(int i) {
			return getRuleContext(AccesoContext.class,i);
		}
		public List<TerminalNode> IGUAL() { return getTokens(LenguajeYParser.IGUAL); }
		public TerminalNode IGUAL(int i) {
			return getToken(LenguajeYParser.IGUAL, i);
		}
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public TerminalNode MAS_MAS() { return getToken(LenguajeYParser.MAS_MAS, 0); }
		public TerminalNode MENOS_MENOS() { return getToken(LenguajeYParser.MENOS_MENOS, 0); }
		public List<InstruccionContext> instruccion() {
			return getRuleContexts(InstruccionContext.class);
		}
		public InstruccionContext instruccion(int i) {
			return getRuleContext(InstruccionContext.class,i);
		}
		public ForStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterForStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitForStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitForStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForStmtContext forStmt() throws RecognitionException {
		ForStmtContext _localctx = new ForStmtContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_forStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(376);
			match(PARA);
			setState(377);
			match(PAREN_A);
			setState(383);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,54,_ctx) ) {
			case 1:
				{
				setState(378);
				declaracionLocal();
				}
				break;
			case 2:
				{
				setState(379);
				acceso();
				setState(380);
				match(IGUAL);
				setState(381);
				expresion(0);
				}
				break;
			}
			setState(385);
			match(PUNTOCOMA);
			setState(387);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2269827479354474496L) != 0)) {
				{
				setState(386);
				expresion(0);
				}
			}

			setState(389);
			match(PUNTOCOMA);
			setState(400);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,56,_ctx) ) {
			case 1:
				{
				setState(390);
				acceso();
				setState(391);
				match(MAS_MAS);
				}
				break;
			case 2:
				{
				setState(393);
				acceso();
				setState(394);
				match(MENOS_MENOS);
				}
				break;
			case 3:
				{
				setState(396);
				acceso();
				setState(397);
				match(IGUAL);
				setState(398);
				expresion(0);
				}
				break;
			}
			setState(402);
			match(PAREN_C);
			setState(403);
			match(DOSPUNTOS);
			setState(404);
			match(NEWLINE);
			setState(405);
			match(INDENT);
			setState(410);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -9151314442550013496L) != 0)) {
				{
				setState(408);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case ESTRUCTURA:
				case RETORNAR:
				case ROMPER:
				case SI:
				case ELEGIR:
				case PARA:
				case MIENTRAS:
				case HACER:
				case CONTINUAR:
				case IMPRIMIR_RES:
				case LEER_RES:
				case T_ENTERO:
				case T_CADENA:
				case T_FLOTANTE:
				case T_CARACTER:
				case T_BOOL:
				case ID:
					{
					setState(406);
					instruccion();
					}
					break;
				case NEWLINE:
					{
					setState(407);
					match(NEWLINE);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(412);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(413);
			match(DEDENT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WhileStmtContext extends ParserRuleContext {
		public TerminalNode MIENTRAS() { return getToken(LenguajeYParser.MIENTRAS, 0); }
		public TerminalNode PAREN_A() { return getToken(LenguajeYParser.PAREN_A, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode PAREN_C() { return getToken(LenguajeYParser.PAREN_C, 0); }
		public TerminalNode HACER() { return getToken(LenguajeYParser.HACER, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(LenguajeYParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(LenguajeYParser.NEWLINE, i);
		}
		public TerminalNode INDENT() { return getToken(LenguajeYParser.INDENT, 0); }
		public TerminalNode DEDENT() { return getToken(LenguajeYParser.DEDENT, 0); }
		public List<InstruccionContext> instruccion() {
			return getRuleContexts(InstruccionContext.class);
		}
		public InstruccionContext instruccion(int i) {
			return getRuleContext(InstruccionContext.class,i);
		}
		public WhileStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_whileStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterWhileStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitWhileStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitWhileStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WhileStmtContext whileStmt() throws RecognitionException {
		WhileStmtContext _localctx = new WhileStmtContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_whileStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(415);
			match(MIENTRAS);
			setState(416);
			match(PAREN_A);
			setState(417);
			expresion(0);
			setState(418);
			match(PAREN_C);
			setState(419);
			match(HACER);
			setState(420);
			match(NEWLINE);
			setState(421);
			match(INDENT);
			setState(426);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -9151314442550013496L) != 0)) {
				{
				setState(424);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case ESTRUCTURA:
				case RETORNAR:
				case ROMPER:
				case SI:
				case ELEGIR:
				case PARA:
				case MIENTRAS:
				case HACER:
				case CONTINUAR:
				case IMPRIMIR_RES:
				case LEER_RES:
				case T_ENTERO:
				case T_CADENA:
				case T_FLOTANTE:
				case T_CARACTER:
				case T_BOOL:
				case ID:
					{
					setState(422);
					instruccion();
					}
					break;
				case NEWLINE:
					{
					setState(423);
					match(NEWLINE);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(428);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(429);
			match(DEDENT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DoWhileStmtContext extends ParserRuleContext {
		public TerminalNode HACER() { return getToken(LenguajeYParser.HACER, 0); }
		public TerminalNode DOSPUNTOS() { return getToken(LenguajeYParser.DOSPUNTOS, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(LenguajeYParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(LenguajeYParser.NEWLINE, i);
		}
		public TerminalNode INDENT() { return getToken(LenguajeYParser.INDENT, 0); }
		public TerminalNode DEDENT() { return getToken(LenguajeYParser.DEDENT, 0); }
		public TerminalNode MIENTRAS() { return getToken(LenguajeYParser.MIENTRAS, 0); }
		public TerminalNode PAREN_A() { return getToken(LenguajeYParser.PAREN_A, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode PAREN_C() { return getToken(LenguajeYParser.PAREN_C, 0); }
		public List<InstruccionContext> instruccion() {
			return getRuleContexts(InstruccionContext.class);
		}
		public InstruccionContext instruccion(int i) {
			return getRuleContext(InstruccionContext.class,i);
		}
		public DoWhileStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_doWhileStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterDoWhileStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitDoWhileStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitDoWhileStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DoWhileStmtContext doWhileStmt() throws RecognitionException {
		DoWhileStmtContext _localctx = new DoWhileStmtContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_doWhileStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(431);
			match(HACER);
			setState(432);
			match(DOSPUNTOS);
			setState(433);
			match(NEWLINE);
			setState(434);
			match(INDENT);
			setState(439);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -9151314442550013496L) != 0)) {
				{
				setState(437);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case ESTRUCTURA:
				case RETORNAR:
				case ROMPER:
				case SI:
				case ELEGIR:
				case PARA:
				case MIENTRAS:
				case HACER:
				case CONTINUAR:
				case IMPRIMIR_RES:
				case LEER_RES:
				case T_ENTERO:
				case T_CADENA:
				case T_FLOTANTE:
				case T_CARACTER:
				case T_BOOL:
				case ID:
					{
					setState(435);
					instruccion();
					}
					break;
				case NEWLINE:
					{
					setState(436);
					match(NEWLINE);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(441);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(442);
			match(DEDENT);
			setState(446);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(443);
				match(NEWLINE);
				}
				}
				setState(448);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(449);
			match(MIENTRAS);
			setState(450);
			match(PAREN_A);
			setState(451);
			expresion(0);
			setState(452);
			match(PAREN_C);
			setState(453);
			match(NEWLINE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgumentosContext extends ParserRuleContext {
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public List<TerminalNode> COMA() { return getTokens(LenguajeYParser.COMA); }
		public TerminalNode COMA(int i) {
			return getToken(LenguajeYParser.COMA, i);
		}
		public ArgumentosContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argumentos; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterArgumentos(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitArgumentos(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitArgumentos(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgumentosContext argumentos() throws RecognitionException {
		ArgumentosContext _localctx = new ArgumentosContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_argumentos);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(455);
			expresion(0);
			setState(460);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMA) {
				{
				{
				setState(456);
				match(COMA);
				setState(457);
				expresion(0);
				}
				}
				setState(462);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpresionContext extends ParserRuleContext {
		public ExpresionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expresion; }
	 
		public ExpresionContext() { }
		public void copyFrom(ExpresionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprEnteroContext extends ExpresionContext {
		public TerminalNode ENTERO() { return getToken(LenguajeYParser.ENTERO, 0); }
		public ExprEnteroContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterExprEntero(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitExprEntero(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitExprEntero(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprInstanciaEstructuraContext extends ExpresionContext {
		public TerminalNode LLAVE_A() { return getToken(LenguajeYParser.LLAVE_A, 0); }
		public TerminalNode LLAVE_C() { return getToken(LenguajeYParser.LLAVE_C, 0); }
		public ArgumentosContext argumentos() {
			return getRuleContext(ArgumentosContext.class,0);
		}
		public ExprInstanciaEstructuraContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterExprInstanciaEstructura(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitExprInstanciaEstructura(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitExprInstanciaEstructura(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprRelacionalContext extends ExpresionContext {
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public TerminalNode MAYOR() { return getToken(LenguajeYParser.MAYOR, 0); }
		public TerminalNode MENOR() { return getToken(LenguajeYParser.MENOR, 0); }
		public TerminalNode MAYOR_IG() { return getToken(LenguajeYParser.MAYOR_IG, 0); }
		public TerminalNode MENOR_IG() { return getToken(LenguajeYParser.MENOR_IG, 0); }
		public ExprRelacionalContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterExprRelacional(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitExprRelacional(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitExprRelacional(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprIgualdadContext extends ExpresionContext {
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public TerminalNode IGUAL_IGUAL() { return getToken(LenguajeYParser.IGUAL_IGUAL, 0); }
		public TerminalNode NOT_IGUAL() { return getToken(LenguajeYParser.NOT_IGUAL, 0); }
		public ExprIgualdadContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterExprIgualdad(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitExprIgualdad(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitExprIgualdad(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprFlotanteContext extends ExpresionContext {
		public TerminalNode FLOTANTE_LITERAL() { return getToken(LenguajeYParser.FLOTANTE_LITERAL, 0); }
		public ExprFlotanteContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterExprFlotante(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitExprFlotante(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitExprFlotante(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprCadenaContext extends ExpresionContext {
		public TerminalNode CADENA() { return getToken(LenguajeYParser.CADENA, 0); }
		public ExprCadenaContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterExprCadena(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitExprCadena(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitExprCadena(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprAccesoContext extends ExpresionContext {
		public AccesoContext acceso() {
			return getRuleContext(AccesoContext.class,0);
		}
		public ExprAccesoContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterExprAcceso(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitExprAcceso(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitExprAcceso(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprCaracterContext extends ExpresionContext {
		public TerminalNode CARACTER_LITERAL() { return getToken(LenguajeYParser.CARACTER_LITERAL, 0); }
		public ExprCaracterContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterExprCaracter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitExprCaracter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitExprCaracter(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprLlamadaContext extends ExpresionContext {
		public TerminalNode ID() { return getToken(LenguajeYParser.ID, 0); }
		public TerminalNode PAREN_A() { return getToken(LenguajeYParser.PAREN_A, 0); }
		public TerminalNode PAREN_C() { return getToken(LenguajeYParser.PAREN_C, 0); }
		public ArgumentosContext argumentos() {
			return getRuleContext(ArgumentosContext.class,0);
		}
		public ExprLlamadaContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterExprLlamada(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitExprLlamada(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitExprLlamada(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprNotContext extends ExpresionContext {
		public TerminalNode NOT() { return getToken(LenguajeYParser.NOT, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public ExprNotContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterExprNot(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitExprNot(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitExprNot(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprSumaRestaContext extends ExpresionContext {
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public TerminalNode MAS() { return getToken(LenguajeYParser.MAS, 0); }
		public TerminalNode MENOS() { return getToken(LenguajeYParser.MENOS, 0); }
		public ExprSumaRestaContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterExprSumaResta(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitExprSumaResta(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitExprSumaResta(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprAndContext extends ExpresionContext {
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public TerminalNode AND() { return getToken(LenguajeYParser.AND, 0); }
		public ExprAndContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterExprAnd(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitExprAnd(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitExprAnd(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprParentesisContext extends ExpresionContext {
		public TerminalNode PAREN_A() { return getToken(LenguajeYParser.PAREN_A, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode PAREN_C() { return getToken(LenguajeYParser.PAREN_C, 0); }
		public ExprParentesisContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterExprParentesis(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitExprParentesis(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitExprParentesis(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprFalsoContext extends ExpresionContext {
		public TerminalNode FALSO() { return getToken(LenguajeYParser.FALSO, 0); }
		public ExprFalsoContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterExprFalso(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitExprFalso(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitExprFalso(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprUnarioContext extends ExpresionContext {
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode MENOS() { return getToken(LenguajeYParser.MENOS, 0); }
		public TerminalNode MAS() { return getToken(LenguajeYParser.MAS, 0); }
		public ExprUnarioContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterExprUnario(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitExprUnario(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitExprUnario(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprVerdaderoContext extends ExpresionContext {
		public TerminalNode VERDADERO() { return getToken(LenguajeYParser.VERDADERO, 0); }
		public ExprVerdaderoContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterExprVerdadero(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitExprVerdadero(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitExprVerdadero(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprOrContext extends ExpresionContext {
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public TerminalNode OR() { return getToken(LenguajeYParser.OR, 0); }
		public ExprOrContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterExprOr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitExprOr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitExprOr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprMultDivContext extends ExpresionContext {
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public TerminalNode MULT() { return getToken(LenguajeYParser.MULT, 0); }
		public TerminalNode DIV() { return getToken(LenguajeYParser.DIV, 0); }
		public TerminalNode MODULO() { return getToken(LenguajeYParser.MODULO, 0); }
		public ExprMultDivContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterExprMultDiv(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitExprMultDiv(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitExprMultDiv(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprLeerContext extends ExpresionContext {
		public TerminalNode LEER_RES() { return getToken(LenguajeYParser.LEER_RES, 0); }
		public TerminalNode PAREN_A() { return getToken(LenguajeYParser.PAREN_A, 0); }
		public TerminalNode PAREN_C() { return getToken(LenguajeYParser.PAREN_C, 0); }
		public ExprLeerContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).enterExprLeer(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof LenguajeYListener ) ((LenguajeYListener)listener).exitExprLeer(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof LenguajeYVisitor ) return ((LenguajeYVisitor<? extends T>)visitor).visitExprLeer(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpresionContext expresion() throws RecognitionException {
		return expresion(0);
	}

	private ExpresionContext expresion(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpresionContext _localctx = new ExpresionContext(_ctx, _parentState);
		ExpresionContext _prevctx = _localctx;
		int _startState = 40;
		enterRecursionRule(_localctx, 40, RULE_expresion, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(493);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,67,_ctx) ) {
			case 1:
				{
				_localctx = new ExprParentesisContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(464);
				match(PAREN_A);
				setState(465);
				expresion(0);
				setState(466);
				match(PAREN_C);
				}
				break;
			case 2:
				{
				_localctx = new ExprNotContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(468);
				match(NOT);
				setState(469);
				expresion(18);
				}
				break;
			case 3:
				{
				_localctx = new ExprUnarioContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(470);
				_la = _input.LA(1);
				if ( !(_la==MAS || _la==MENOS) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(471);
				expresion(17);
				}
				break;
			case 4:
				{
				_localctx = new ExprEnteroContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(472);
				match(ENTERO);
				}
				break;
			case 5:
				{
				_localctx = new ExprFlotanteContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(473);
				match(FLOTANTE_LITERAL);
				}
				break;
			case 6:
				{
				_localctx = new ExprCadenaContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(474);
				match(CADENA);
				}
				break;
			case 7:
				{
				_localctx = new ExprCaracterContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(475);
				match(CARACTER_LITERAL);
				}
				break;
			case 8:
				{
				_localctx = new ExprVerdaderoContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(476);
				match(VERDADERO);
				}
				break;
			case 9:
				{
				_localctx = new ExprFalsoContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(477);
				match(FALSO);
				}
				break;
			case 10:
				{
				_localctx = new ExprLeerContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(478);
				match(LEER_RES);
				setState(479);
				match(PAREN_A);
				setState(480);
				match(PAREN_C);
				}
				break;
			case 11:
				{
				_localctx = new ExprLlamadaContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(481);
				match(ID);
				setState(482);
				match(PAREN_A);
				setState(484);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2269827479354474496L) != 0)) {
					{
					setState(483);
					argumentos();
					}
				}

				setState(486);
				match(PAREN_C);
				}
				break;
			case 12:
				{
				_localctx = new ExprAccesoContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(487);
				acceso();
				}
				break;
			case 13:
				{
				_localctx = new ExprInstanciaEstructuraContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(488);
				match(LLAVE_A);
				setState(490);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2269827479354474496L) != 0)) {
					{
					setState(489);
					argumentos();
					}
				}

				setState(492);
				match(LLAVE_C);
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(515);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,69,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(513);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,68,_ctx) ) {
					case 1:
						{
						_localctx = new ExprMultDivContext(new ExpresionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(495);
						if (!(precpred(_ctx, 16))) throw new FailedPredicateException(this, "precpred(_ctx, 16)");
						setState(496);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 123145302310912L) != 0)) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(497);
						expresion(17);
						}
						break;
					case 2:
						{
						_localctx = new ExprSumaRestaContext(new ExpresionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(498);
						if (!(precpred(_ctx, 15))) throw new FailedPredicateException(this, "precpred(_ctx, 15)");
						setState(499);
						_la = _input.LA(1);
						if ( !(_la==MAS || _la==MENOS) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(500);
						expresion(16);
						}
						break;
					case 3:
						{
						_localctx = new ExprRelacionalContext(new ExpresionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(501);
						if (!(precpred(_ctx, 14))) throw new FailedPredicateException(this, "precpred(_ctx, 14)");
						setState(502);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 2111062325329920L) != 0)) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(503);
						expresion(15);
						}
						break;
					case 4:
						{
						_localctx = new ExprIgualdadContext(new ExpresionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(504);
						if (!(precpred(_ctx, 13))) throw new FailedPredicateException(this, "precpred(_ctx, 13)");
						setState(505);
						_la = _input.LA(1);
						if ( !(_la==IGUAL_IGUAL || _la==NOT_IGUAL) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(506);
						expresion(14);
						}
						break;
					case 5:
						{
						_localctx = new ExprAndContext(new ExpresionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(507);
						if (!(precpred(_ctx, 12))) throw new FailedPredicateException(this, "precpred(_ctx, 12)");
						setState(508);
						match(AND);
						setState(509);
						expresion(13);
						}
						break;
					case 6:
						{
						_localctx = new ExprOrContext(new ExpresionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(510);
						if (!(precpred(_ctx, 11))) throw new FailedPredicateException(this, "precpred(_ctx, 11)");
						setState(511);
						match(OR);
						setState(512);
						expresion(12);
						}
						break;
					}
					} 
				}
				setState(517);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,69,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 20:
			return expresion_sempred((ExpresionContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expresion_sempred(ExpresionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 16);
		case 1:
			return precpred(_ctx, 15);
		case 2:
			return precpred(_ctx, 14);
		case 3:
			return precpred(_ctx, 13);
		case 4:
			return precpred(_ctx, 12);
		case 5:
			return precpred(_ctx, 11);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001B\u0207\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0001\u0000\u0005\u0000"+
		",\b\u0000\n\u0000\f\u0000/\t\u0000\u0001\u0000\u0001\u0000\u0005\u0000"+
		"3\b\u0000\n\u0000\f\u00006\t\u0000\u0001\u0000\u0003\u00009\b\u0000\u0001"+
		"\u0000\u0003\u0000<\b\u0000\u0001\u0000\u0005\u0000?\b\u0000\n\u0000\f"+
		"\u0000B\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0005\u0001J\b\u0001\n\u0001\f\u0001M\t\u0001\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0005\u0002V\b\u0002\n\u0002\f\u0002Y\t\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0005\u0003c\b\u0003\n\u0003\f\u0003f\t\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0005\u0004n\b"+
		"\u0004\n\u0004\f\u0004q\t\u0004\u0001\u0005\u0001\u0005\u0003\u0005u\b"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005z\b\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0003\u0005\u007f\b\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0005\u0005\u0086\b\u0005\n"+
		"\u0005\f\u0005\u0089\t\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0005\u0006\u0090\b\u0006\n\u0006\f\u0006\u0093\t\u0006"+
		"\u0001\u0007\u0001\u0007\u0004\u0007\u0097\b\u0007\u000b\u0007\f\u0007"+
		"\u0098\u0001\u0007\u0001\u0007\u0003\u0007\u009d\b\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0003\t\u00a7"+
		"\b\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0003\t\u00af\b\t"+
		"\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0003\t\u00b6\b\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0003\t\u00bd\b\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0003\t\u00c4\b\t\u0001\t\u0001\t\u0003\t\u00c8\b\t\u0001\t"+
		"\u0001\t\u0001\t\u0003\t\u00cd\b\t\u0001\t\u0003\t\u00d0\b\t\u0001\t\u0001"+
		"\t\u0001\t\u0003\t\u00d5\b\t\u0001\t\u0001\t\u0001\t\u0003\t\u00da\b\t"+
		"\u0001\t\u0001\t\u0001\t\u0001\t\u0003\t\u00e0\b\t\u0001\t\u0001\t\u0003"+
		"\t\u00e4\b\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0003\t\u00eb\b\t"+
		"\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0003\t\u00f3\b\t\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0005\n\u00fb\b\n\n\n\f\n\u00fe"+
		"\t\n\u0001\n\u0001\n\u0003\n\u0102\b\n\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0005\u000b\u010b\b\u000b"+
		"\n\u000b\f\u000b\u010e\t\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f"+
		"\u0001\f\u0001\f\u0001\f\u0001\f\u0005\f\u0119\b\f\n\f\f\f\u011c\t\f\u0001"+
		"\f\u0001\f\u0005\f\u0120\b\f\n\f\f\f\u0123\t\f\u0001\f\u0001\f\u0001\f"+
		"\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0005\f\u012e\b\f\n\f"+
		"\f\f\u0131\t\f\u0001\f\u0001\f\u0005\f\u0135\b\f\n\f\f\f\u0138\t\f\u0001"+
		"\f\u0005\f\u013b\b\f\n\f\f\f\u013e\t\f\u0001\f\u0001\f\u0001\f\u0001\f"+
		"\u0001\f\u0005\f\u0145\b\f\n\f\f\f\u0148\t\f\u0001\f\u0003\f\u014b\b\f"+
		"\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0005\r\u0157\b\r\n\r\f\r\u015a\t\r\u0001\r\u0001\r\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e"+
		"\u0005\u000e\u0165\b\u000e\n\u000e\f\u000e\u0168\t\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0005\u000f\u0172\b\u000f\n\u000f\f\u000f\u0175\t\u000f\u0001\u000f"+
		"\u0001\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0003\u0010\u0180\b\u0010\u0001\u0010\u0001\u0010"+
		"\u0003\u0010\u0184\b\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0003\u0010\u0191\b\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0005\u0010\u0199\b\u0010\n\u0010"+
		"\f\u0010\u019c\t\u0010\u0001\u0010\u0001\u0010\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0005\u0011\u01a9\b\u0011\n\u0011\f\u0011\u01ac\t\u0011\u0001"+
		"\u0011\u0001\u0011\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001"+
		"\u0012\u0001\u0012\u0005\u0012\u01b6\b\u0012\n\u0012\f\u0012\u01b9\t\u0012"+
		"\u0001\u0012\u0001\u0012\u0005\u0012\u01bd\b\u0012\n\u0012\f\u0012\u01c0"+
		"\t\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001"+
		"\u0012\u0001\u0013\u0001\u0013\u0001\u0013\u0005\u0013\u01cb\b\u0013\n"+
		"\u0013\f\u0013\u01ce\t\u0013\u0001\u0014\u0001\u0014\u0001\u0014\u0001"+
		"\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001"+
		"\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001"+
		"\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0003"+
		"\u0014\u01e5\b\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0003"+
		"\u0014\u01eb\b\u0014\u0001\u0014\u0003\u0014\u01ee\b\u0014\u0001\u0014"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0005\u0014"+
		"\u0202\b\u0014\n\u0014\f\u0014\u0205\t\u0014\u0001\u0014\u0000\u0001("+
		"\u0015\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018"+
		"\u001a\u001c\u001e \"$&(\u0000\u0005\u0002\u0000\u0017\u001b88\u0001\u0000"+
		"*+\u0001\u0000,.\u0001\u0000/2\u0001\u000034\u0259\u0000-\u0001\u0000"+
		"\u0000\u0000\u0002E\u0001\u0000\u0000\u0000\u0004N\u0001\u0000\u0000\u0000"+
		"\u0006\\\u0001\u0000\u0000\u0000\bi\u0001\u0000\u0000\u0000\nr\u0001\u0000"+
		"\u0000\u0000\f\u008c\u0001\u0000\u0000\u0000\u000e\u009c\u0001\u0000\u0000"+
		"\u0000\u0010\u00a1\u0001\u0000\u0000\u0000\u0012\u00f2\u0001\u0000\u0000"+
		"\u0000\u0014\u00f4\u0001\u0000\u0000\u0000\u0016\u0103\u0001\u0000\u0000"+
		"\u0000\u0018\u010f\u0001\u0000\u0000\u0000\u001a\u014c\u0001\u0000\u0000"+
		"\u0000\u001c\u015d\u0001\u0000\u0000\u0000\u001e\u016b\u0001\u0000\u0000"+
		"\u0000 \u0178\u0001\u0000\u0000\u0000\"\u019f\u0001\u0000\u0000\u0000"+
		"$\u01af\u0001\u0000\u0000\u0000&\u01c7\u0001\u0000\u0000\u0000(\u01ed"+
		"\u0001\u0000\u0000\u0000*,\u0005?\u0000\u0000+*\u0001\u0000\u0000\u0000"+
		",/\u0001\u0000\u0000\u0000-+\u0001\u0000\u0000\u0000-.\u0001\u0000\u0000"+
		"\u0000.;\u0001\u0000\u0000\u0000/-\u0001\u0000\u0000\u000004\u0003\u0002"+
		"\u0001\u000013\u0005?\u0000\u000021\u0001\u0000\u0000\u000036\u0001\u0000"+
		"\u0000\u000042\u0001\u0000\u0000\u000045\u0001\u0000\u0000\u000058\u0001"+
		"\u0000\u0000\u000064\u0001\u0000\u0000\u000079\u0003\b\u0004\u000087\u0001"+
		"\u0000\u0000\u000089\u0001\u0000\u0000\u00009<\u0001\u0000\u0000\u0000"+
		":<\u0003\b\u0004\u0000;0\u0001\u0000\u0000\u0000;:\u0001\u0000\u0000\u0000"+
		"<@\u0001\u0000\u0000\u0000=?\u0005?\u0000\u0000>=\u0001\u0000\u0000\u0000"+
		"?B\u0001\u0000\u0000\u0000@>\u0001\u0000\u0000\u0000@A\u0001\u0000\u0000"+
		"\u0000AC\u0001\u0000\u0000\u0000B@\u0001\u0000\u0000\u0000CD\u0005\u0000"+
		"\u0000\u0001D\u0001\u0001\u0000\u0000\u0000EF\u0005\u0001\u0000\u0000"+
		"FK\u0005?\u0000\u0000GJ\u0003\u0004\u0002\u0000HJ\u0005?\u0000\u0000I"+
		"G\u0001\u0000\u0000\u0000IH\u0001\u0000\u0000\u0000JM\u0001\u0000\u0000"+
		"\u0000KI\u0001\u0000\u0000\u0000KL\u0001\u0000\u0000\u0000L\u0003\u0001"+
		"\u0000\u0000\u0000MK\u0001\u0000\u0000\u0000NO\u0005\u0003\u0000\u0000"+
		"OP\u00058\u0000\u0000PQ\u0005\u001c\u0000\u0000QR\u0005?\u0000\u0000R"+
		"W\u0005A\u0000\u0000SV\u0003\u0006\u0003\u0000TV\u0005?\u0000\u0000US"+
		"\u0001\u0000\u0000\u0000UT\u0001\u0000\u0000\u0000VY\u0001\u0000\u0000"+
		"\u0000WU\u0001\u0000\u0000\u0000WX\u0001\u0000\u0000\u0000XZ\u0001\u0000"+
		"\u0000\u0000YW\u0001\u0000\u0000\u0000Z[\u0005B\u0000\u0000[\u0005\u0001"+
		"\u0000\u0000\u0000\\]\u0003\u0010\b\u0000]d\u00058\u0000\u0000^_\u0005"+
		"\"\u0000\u0000_`\u0003(\u0014\u0000`a\u0005#\u0000\u0000ac\u0001\u0000"+
		"\u0000\u0000b^\u0001\u0000\u0000\u0000cf\u0001\u0000\u0000\u0000db\u0001"+
		"\u0000\u0000\u0000de\u0001\u0000\u0000\u0000eg\u0001\u0000\u0000\u0000"+
		"fd\u0001\u0000\u0000\u0000gh\u0005?\u0000\u0000h\u0007\u0001\u0000\u0000"+
		"\u0000ij\u0005\u0002\u0000\u0000jo\u0005?\u0000\u0000kn\u0003\n\u0005"+
		"\u0000ln\u0005?\u0000\u0000mk\u0001\u0000\u0000\u0000ml\u0001\u0000\u0000"+
		"\u0000nq\u0001\u0000\u0000\u0000om\u0001\u0000\u0000\u0000op\u0001\u0000"+
		"\u0000\u0000p\t\u0001\u0000\u0000\u0000qo\u0001\u0000\u0000\u0000rt\u0005"+
		"\u0004\u0000\u0000su\u0005\u0005\u0000\u0000ts\u0001\u0000\u0000\u0000"+
		"tu\u0001\u0000\u0000\u0000uv\u0001\u0000\u0000\u0000vw\u00058\u0000\u0000"+
		"wy\u0005 \u0000\u0000xz\u0003\f\u0006\u0000yx\u0001\u0000\u0000\u0000"+
		"yz\u0001\u0000\u0000\u0000z{\u0001\u0000\u0000\u0000{~\u0005!\u0000\u0000"+
		"|}\u0005\u001d\u0000\u0000}\u007f\u0003\u0010\b\u0000~|\u0001\u0000\u0000"+
		"\u0000~\u007f\u0001\u0000\u0000\u0000\u007f\u0080\u0001\u0000\u0000\u0000"+
		"\u0080\u0081\u0005\u001c\u0000\u0000\u0081\u0082\u0005?\u0000\u0000\u0082"+
		"\u0087\u0005A\u0000\u0000\u0083\u0086\u0003\u0012\t\u0000\u0084\u0086"+
		"\u0005?\u0000\u0000\u0085\u0083\u0001\u0000\u0000\u0000\u0085\u0084\u0001"+
		"\u0000\u0000\u0000\u0086\u0089\u0001\u0000\u0000\u0000\u0087\u0085\u0001"+
		"\u0000\u0000\u0000\u0087\u0088\u0001\u0000\u0000\u0000\u0088\u008a\u0001"+
		"\u0000\u0000\u0000\u0089\u0087\u0001\u0000\u0000\u0000\u008a\u008b\u0005"+
		"B\u0000\u0000\u008b\u000b\u0001\u0000\u0000\u0000\u008c\u0091\u0003\u000e"+
		"\u0007\u0000\u008d\u008e\u0005\u001f\u0000\u0000\u008e\u0090\u0003\u000e"+
		"\u0007\u0000\u008f\u008d\u0001\u0000\u0000\u0000\u0090\u0093\u0001\u0000"+
		"\u0000\u0000\u0091\u008f\u0001\u0000\u0000\u0000\u0091\u0092\u0001\u0000"+
		"\u0000\u0000\u0092\r\u0001\u0000\u0000\u0000\u0093\u0091\u0001\u0000\u0000"+
		"\u0000\u0094\u0095\u0005\"\u0000\u0000\u0095\u0097\u0005#\u0000\u0000"+
		"\u0096\u0094\u0001\u0000\u0000\u0000\u0097\u0098\u0001\u0000\u0000\u0000"+
		"\u0098\u0096\u0001\u0000\u0000\u0000\u0098\u0099\u0001\u0000\u0000\u0000"+
		"\u0099\u009d\u0001\u0000\u0000\u0000\u009a\u009b\u0005$\u0000\u0000\u009b"+
		"\u009d\u0005%\u0000\u0000\u009c\u0096\u0001\u0000\u0000\u0000\u009c\u009a"+
		"\u0001\u0000\u0000\u0000\u009c\u009d\u0001\u0000\u0000\u0000\u009d\u009e"+
		"\u0001\u0000\u0000\u0000\u009e\u009f\u0003\u0010\b\u0000\u009f\u00a0\u0005"+
		"8\u0000\u0000\u00a0\u000f\u0001\u0000\u0000\u0000\u00a1\u00a2\u0007\u0000"+
		"\u0000\u0000\u00a2\u0011\u0001\u0000\u0000\u0000\u00a3\u00f3\u0003\u0004"+
		"\u0002\u0000\u00a4\u00a6\u0003\u0014\n\u0000\u00a5\u00a7\u0005&\u0000"+
		"\u0000\u00a6\u00a5\u0001\u0000\u0000\u0000\u00a6\u00a7\u0001\u0000\u0000"+
		"\u0000\u00a7\u00a8\u0001\u0000\u0000\u0000\u00a8\u00a9\u0005?\u0000\u0000"+
		"\u00a9\u00f3\u0001\u0000\u0000\u0000\u00aa\u00ab\u0003\u0016\u000b\u0000"+
		"\u00ab\u00ac\u0005\u001e\u0000\u0000\u00ac\u00ae\u0003(\u0014\u0000\u00ad"+
		"\u00af\u0005&\u0000\u0000\u00ae\u00ad\u0001\u0000\u0000\u0000\u00ae\u00af"+
		"\u0001\u0000\u0000\u0000\u00af\u00b0\u0001\u0000\u0000\u0000\u00b0\u00b1"+
		"\u0005?\u0000\u0000\u00b1\u00f3\u0001\u0000\u0000\u0000\u00b2\u00b3\u0003"+
		"\u0016\u000b\u0000\u00b3\u00b5\u0005(\u0000\u0000\u00b4\u00b6\u0005&\u0000"+
		"\u0000\u00b5\u00b4\u0001\u0000\u0000\u0000\u00b5\u00b6\u0001\u0000\u0000"+
		"\u0000\u00b6\u00b7\u0001\u0000\u0000\u0000\u00b7\u00b8\u0005?\u0000\u0000"+
		"\u00b8\u00f3\u0001\u0000\u0000\u0000\u00b9\u00ba\u0003\u0016\u000b\u0000"+
		"\u00ba\u00bc\u0005)\u0000\u0000\u00bb\u00bd\u0005&\u0000\u0000\u00bc\u00bb"+
		"\u0001\u0000\u0000\u0000\u00bc\u00bd\u0001\u0000\u0000\u0000\u00bd\u00be"+
		"\u0001\u0000\u0000\u0000\u00be\u00bf\u0005?\u0000\u0000\u00bf\u00f3\u0001"+
		"\u0000\u0000\u0000\u00c0\u00c1\u00058\u0000\u0000\u00c1\u00c3\u0005 \u0000"+
		"\u0000\u00c2\u00c4\u0003&\u0013\u0000\u00c3\u00c2\u0001\u0000\u0000\u0000"+
		"\u00c3\u00c4\u0001\u0000\u0000\u0000\u00c4\u00c5\u0001\u0000\u0000\u0000"+
		"\u00c5\u00c7\u0005!\u0000\u0000\u00c6\u00c8\u0005&\u0000\u0000\u00c7\u00c6"+
		"\u0001\u0000\u0000\u0000\u00c7\u00c8\u0001\u0000\u0000\u0000\u00c8\u00c9"+
		"\u0001\u0000\u0000\u0000\u00c9\u00f3\u0005?\u0000\u0000\u00ca\u00cc\u0005"+
		"\u0006\u0000\u0000\u00cb\u00cd\u0003(\u0014\u0000\u00cc\u00cb\u0001\u0000"+
		"\u0000\u0000\u00cc\u00cd\u0001\u0000\u0000\u0000\u00cd\u00cf\u0001\u0000"+
		"\u0000\u0000\u00ce\u00d0\u0005&\u0000\u0000\u00cf\u00ce\u0001\u0000\u0000"+
		"\u0000\u00cf\u00d0\u0001\u0000\u0000\u0000\u00d0\u00d1\u0001\u0000\u0000"+
		"\u0000\u00d1\u00f3\u0005?\u0000\u0000\u00d2\u00d4\u0005\u0007\u0000\u0000"+
		"\u00d3\u00d5\u0005&\u0000\u0000\u00d4\u00d3\u0001\u0000\u0000\u0000\u00d4"+
		"\u00d5\u0001\u0000\u0000\u0000\u00d5\u00d6\u0001\u0000\u0000\u0000\u00d6"+
		"\u00f3\u0005?\u0000\u0000\u00d7\u00d9\u0005\u0012\u0000\u0000\u00d8\u00da"+
		"\u0005&\u0000\u0000\u00d9\u00d8\u0001\u0000\u0000\u0000\u00d9\u00da\u0001"+
		"\u0000\u0000\u0000\u00da\u00db\u0001\u0000\u0000\u0000\u00db\u00f3\u0005"+
		"?\u0000\u0000\u00dc\u00dd\u0005\u0015\u0000\u0000\u00dd\u00df\u0005 \u0000"+
		"\u0000\u00de\u00e0\u0003&\u0013\u0000\u00df\u00de\u0001\u0000\u0000\u0000"+
		"\u00df\u00e0\u0001\u0000\u0000\u0000\u00e0\u00e1\u0001\u0000\u0000\u0000"+
		"\u00e1\u00e3\u0005!\u0000\u0000\u00e2\u00e4\u0005&\u0000\u0000\u00e3\u00e2"+
		"\u0001\u0000\u0000\u0000\u00e3\u00e4\u0001\u0000\u0000\u0000\u00e4\u00e5"+
		"\u0001\u0000\u0000\u0000\u00e5\u00f3\u0005?\u0000\u0000\u00e6\u00e7\u0005"+
		"\u0016\u0000\u0000\u00e7\u00e8\u0005 \u0000\u0000\u00e8\u00ea\u0005!\u0000"+
		"\u0000\u00e9\u00eb\u0005&\u0000\u0000\u00ea\u00e9\u0001\u0000\u0000\u0000"+
		"\u00ea\u00eb\u0001\u0000\u0000\u0000\u00eb\u00ec\u0001\u0000\u0000\u0000"+
		"\u00ec\u00f3\u0005?\u0000\u0000\u00ed\u00f3\u0003\u0018\f\u0000\u00ee"+
		"\u00f3\u0003\u001a\r\u0000\u00ef\u00f3\u0003 \u0010\u0000\u00f0\u00f3"+
		"\u0003\"\u0011\u0000\u00f1\u00f3\u0003$\u0012\u0000\u00f2\u00a3\u0001"+
		"\u0000\u0000\u0000\u00f2\u00a4\u0001\u0000\u0000\u0000\u00f2\u00aa\u0001"+
		"\u0000\u0000\u0000\u00f2\u00b2\u0001\u0000\u0000\u0000\u00f2\u00b9\u0001"+
		"\u0000\u0000\u0000\u00f2\u00c0\u0001\u0000\u0000\u0000\u00f2\u00ca\u0001"+
		"\u0000\u0000\u0000\u00f2\u00d2\u0001\u0000\u0000\u0000\u00f2\u00d7\u0001"+
		"\u0000\u0000\u0000\u00f2\u00dc\u0001\u0000\u0000\u0000\u00f2\u00e6\u0001"+
		"\u0000\u0000\u0000\u00f2\u00ed\u0001\u0000\u0000\u0000\u00f2\u00ee\u0001"+
		"\u0000\u0000\u0000\u00f2\u00ef\u0001\u0000\u0000\u0000\u00f2\u00f0\u0001"+
		"\u0000\u0000\u0000\u00f2\u00f1\u0001\u0000\u0000\u0000\u00f3\u0013\u0001"+
		"\u0000\u0000\u0000\u00f4\u00f5\u0003\u0010\b\u0000\u00f5\u00fc\u00058"+
		"\u0000\u0000\u00f6\u00f7\u0005\"\u0000\u0000\u00f7\u00f8\u0003(\u0014"+
		"\u0000\u00f8\u00f9\u0005#\u0000\u0000\u00f9\u00fb\u0001\u0000\u0000\u0000"+
		"\u00fa\u00f6\u0001\u0000\u0000\u0000\u00fb\u00fe\u0001\u0000\u0000\u0000"+
		"\u00fc\u00fa\u0001\u0000\u0000\u0000\u00fc\u00fd\u0001\u0000\u0000\u0000"+
		"\u00fd\u0101\u0001\u0000\u0000\u0000\u00fe\u00fc\u0001\u0000\u0000\u0000"+
		"\u00ff\u0100\u0005\u001e\u0000\u0000\u0100\u0102\u0003(\u0014\u0000\u0101"+
		"\u00ff\u0001\u0000\u0000\u0000\u0101\u0102\u0001\u0000\u0000\u0000\u0102"+
		"\u0015\u0001\u0000\u0000\u0000\u0103\u010c\u00058\u0000\u0000\u0104\u0105"+
		"\u0005\'\u0000\u0000\u0105\u010b\u00058\u0000\u0000\u0106\u0107\u0005"+
		"\"\u0000\u0000\u0107\u0108\u0003(\u0014\u0000\u0108\u0109\u0005#\u0000"+
		"\u0000\u0109\u010b\u0001\u0000\u0000\u0000\u010a\u0104\u0001\u0000\u0000"+
		"\u0000\u010a\u0106\u0001\u0000\u0000\u0000\u010b\u010e\u0001\u0000\u0000"+
		"\u0000\u010c\u010a\u0001\u0000\u0000\u0000\u010c\u010d\u0001\u0000\u0000"+
		"\u0000\u010d\u0017\u0001\u0000\u0000\u0000\u010e\u010c\u0001\u0000\u0000"+
		"\u0000\u010f\u0110\u0005\b\u0000\u0000\u0110\u0111\u0005 \u0000\u0000"+
		"\u0111\u0112\u0003(\u0014\u0000\u0112\u0113\u0005!\u0000\u0000\u0113\u0114"+
		"\u0005\t\u0000\u0000\u0114\u0115\u0005?\u0000\u0000\u0115\u011a\u0005"+
		"A\u0000\u0000\u0116\u0119\u0003\u0012\t\u0000\u0117\u0119\u0005?\u0000"+
		"\u0000\u0118\u0116\u0001\u0000\u0000\u0000\u0118\u0117\u0001\u0000\u0000"+
		"\u0000\u0119\u011c\u0001\u0000\u0000\u0000\u011a\u0118\u0001\u0000\u0000"+
		"\u0000\u011a\u011b\u0001\u0000\u0000\u0000\u011b\u011d\u0001\u0000\u0000"+
		"\u0000\u011c\u011a\u0001\u0000\u0000\u0000\u011d\u0136\u0005B\u0000\u0000"+
		"\u011e\u0120\u0005?\u0000\u0000\u011f\u011e\u0001\u0000\u0000\u0000\u0120"+
		"\u0123\u0001\u0000\u0000\u0000\u0121\u011f\u0001\u0000\u0000\u0000\u0121"+
		"\u0122\u0001\u0000\u0000\u0000\u0122\u0124\u0001\u0000\u0000\u0000\u0123"+
		"\u0121\u0001\u0000\u0000\u0000\u0124\u0125\u0005\n\u0000\u0000\u0125\u0126"+
		"\u0005 \u0000\u0000\u0126\u0127\u0003(\u0014\u0000\u0127\u0128\u0005!"+
		"\u0000\u0000\u0128\u0129\u0005\t\u0000\u0000\u0129\u012a\u0005?\u0000"+
		"\u0000\u012a\u012f\u0005A\u0000\u0000\u012b\u012e\u0003\u0012\t\u0000"+
		"\u012c\u012e\u0005?\u0000\u0000\u012d\u012b\u0001\u0000\u0000\u0000\u012d"+
		"\u012c\u0001\u0000\u0000\u0000\u012e\u0131\u0001\u0000\u0000\u0000\u012f"+
		"\u012d\u0001\u0000\u0000\u0000\u012f\u0130\u0001\u0000\u0000\u0000\u0130"+
		"\u0132\u0001\u0000\u0000\u0000\u0131\u012f\u0001\u0000\u0000\u0000\u0132"+
		"\u0133\u0005B\u0000\u0000\u0133\u0135\u0001\u0000\u0000\u0000\u0134\u0121"+
		"\u0001\u0000\u0000\u0000\u0135\u0138\u0001\u0000\u0000\u0000\u0136\u0134"+
		"\u0001\u0000\u0000\u0000\u0136\u0137\u0001\u0000\u0000\u0000\u0137\u014a"+
		"\u0001\u0000\u0000\u0000\u0138\u0136\u0001\u0000\u0000\u0000\u0139\u013b"+
		"\u0005?\u0000\u0000\u013a\u0139\u0001\u0000\u0000\u0000\u013b\u013e\u0001"+
		"\u0000\u0000\u0000\u013c\u013a\u0001\u0000\u0000\u0000\u013c\u013d\u0001"+
		"\u0000\u0000\u0000\u013d\u013f\u0001\u0000\u0000\u0000\u013e\u013c\u0001"+
		"\u0000\u0000\u0000\u013f\u0140\u0005\u000b\u0000\u0000\u0140\u0141\u0005"+
		"?\u0000\u0000\u0141\u0146\u0005A\u0000\u0000\u0142\u0145\u0003\u0012\t"+
		"\u0000\u0143\u0145\u0005?\u0000\u0000\u0144\u0142\u0001\u0000\u0000\u0000"+
		"\u0144\u0143\u0001\u0000\u0000\u0000\u0145\u0148\u0001\u0000\u0000\u0000"+
		"\u0146\u0144\u0001\u0000\u0000\u0000\u0146\u0147\u0001\u0000\u0000\u0000"+
		"\u0147\u0149\u0001\u0000\u0000\u0000\u0148\u0146\u0001\u0000\u0000\u0000"+
		"\u0149\u014b\u0005B\u0000\u0000\u014a\u013c\u0001\u0000\u0000\u0000\u014a"+
		"\u014b\u0001\u0000\u0000\u0000\u014b\u0019\u0001\u0000\u0000\u0000\u014c"+
		"\u014d\u0005\f\u0000\u0000\u014d\u014e\u0005 \u0000\u0000\u014e\u014f"+
		"\u0003(\u0014\u0000\u014f\u0150\u0005!\u0000\u0000\u0150\u0151\u0005\u001c"+
		"\u0000\u0000\u0151\u0152\u0005?\u0000\u0000\u0152\u0158\u0005A\u0000\u0000"+
		"\u0153\u0157\u0003\u001c\u000e\u0000\u0154\u0157\u0003\u001e\u000f\u0000"+
		"\u0155\u0157\u0005?\u0000\u0000\u0156\u0153\u0001\u0000\u0000\u0000\u0156"+
		"\u0154\u0001\u0000\u0000\u0000\u0156\u0155\u0001\u0000\u0000\u0000\u0157"+
		"\u015a\u0001\u0000\u0000\u0000\u0158\u0156\u0001\u0000\u0000\u0000\u0158"+
		"\u0159\u0001\u0000\u0000\u0000\u0159\u015b\u0001\u0000\u0000\u0000\u015a"+
		"\u0158\u0001\u0000\u0000\u0000\u015b\u015c\u0005B\u0000\u0000\u015c\u001b"+
		"\u0001\u0000\u0000\u0000\u015d\u015e\u0005\r\u0000\u0000\u015e\u015f\u0003"+
		"(\u0014\u0000\u015f\u0160\u0005\u001c\u0000\u0000\u0160\u0161\u0005?\u0000"+
		"\u0000\u0161\u0166\u0005A\u0000\u0000\u0162\u0165\u0003\u0012\t\u0000"+
		"\u0163\u0165\u0005?\u0000\u0000\u0164\u0162\u0001\u0000\u0000\u0000\u0164"+
		"\u0163\u0001\u0000\u0000\u0000\u0165\u0168\u0001\u0000\u0000\u0000\u0166"+
		"\u0164\u0001\u0000\u0000\u0000\u0166\u0167\u0001\u0000\u0000\u0000\u0167"+
		"\u0169\u0001\u0000\u0000\u0000\u0168\u0166\u0001\u0000\u0000\u0000\u0169"+
		"\u016a\u0005B\u0000\u0000\u016a\u001d\u0001\u0000\u0000\u0000\u016b\u016c"+
		"\u0005\u000e\u0000\u0000\u016c\u016d\u0005\u001c\u0000\u0000\u016d\u016e"+
		"\u0005?\u0000\u0000\u016e\u0173\u0005A\u0000\u0000\u016f\u0172\u0003\u0012"+
		"\t\u0000\u0170\u0172\u0005?\u0000\u0000\u0171\u016f\u0001\u0000\u0000"+
		"\u0000\u0171\u0170\u0001\u0000\u0000\u0000\u0172\u0175\u0001\u0000\u0000"+
		"\u0000\u0173\u0171\u0001\u0000\u0000\u0000\u0173\u0174\u0001\u0000\u0000"+
		"\u0000\u0174\u0176\u0001\u0000\u0000\u0000\u0175\u0173\u0001\u0000\u0000"+
		"\u0000\u0176\u0177\u0005B\u0000\u0000\u0177\u001f\u0001\u0000\u0000\u0000"+
		"\u0178\u0179\u0005\u000f\u0000\u0000\u0179\u017f\u0005 \u0000\u0000\u017a"+
		"\u0180\u0003\u0014\n\u0000\u017b\u017c\u0003\u0016\u000b\u0000\u017c\u017d"+
		"\u0005\u001e\u0000\u0000\u017d\u017e\u0003(\u0014\u0000\u017e\u0180\u0001"+
		"\u0000\u0000\u0000\u017f\u017a\u0001\u0000\u0000\u0000\u017f\u017b\u0001"+
		"\u0000\u0000\u0000\u017f\u0180\u0001\u0000\u0000\u0000\u0180\u0181\u0001"+
		"\u0000\u0000\u0000\u0181\u0183\u0005&\u0000\u0000\u0182\u0184\u0003(\u0014"+
		"\u0000\u0183\u0182\u0001\u0000\u0000\u0000\u0183\u0184\u0001\u0000\u0000"+
		"\u0000\u0184\u0185\u0001\u0000\u0000\u0000\u0185\u0190\u0005&\u0000\u0000"+
		"\u0186\u0187\u0003\u0016\u000b\u0000\u0187\u0188\u0005(\u0000\u0000\u0188"+
		"\u0191\u0001\u0000\u0000\u0000\u0189\u018a\u0003\u0016\u000b\u0000\u018a"+
		"\u018b\u0005)\u0000\u0000\u018b\u0191\u0001\u0000\u0000\u0000\u018c\u018d"+
		"\u0003\u0016\u000b\u0000\u018d\u018e\u0005\u001e\u0000\u0000\u018e\u018f"+
		"\u0003(\u0014\u0000\u018f\u0191\u0001\u0000\u0000\u0000\u0190\u0186\u0001"+
		"\u0000\u0000\u0000\u0190\u0189\u0001\u0000\u0000\u0000\u0190\u018c\u0001"+
		"\u0000\u0000\u0000\u0190\u0191\u0001\u0000\u0000\u0000\u0191\u0192\u0001"+
		"\u0000\u0000\u0000\u0192\u0193\u0005!\u0000\u0000\u0193\u0194\u0005\u001c"+
		"\u0000\u0000\u0194\u0195\u0005?\u0000\u0000\u0195\u019a\u0005A\u0000\u0000"+
		"\u0196\u0199\u0003\u0012\t\u0000\u0197\u0199\u0005?\u0000\u0000\u0198"+
		"\u0196\u0001\u0000\u0000\u0000\u0198\u0197\u0001\u0000\u0000\u0000\u0199"+
		"\u019c\u0001\u0000\u0000\u0000\u019a\u0198\u0001\u0000\u0000\u0000\u019a"+
		"\u019b\u0001\u0000\u0000\u0000\u019b\u019d\u0001\u0000\u0000\u0000\u019c"+
		"\u019a\u0001\u0000\u0000\u0000\u019d\u019e\u0005B\u0000\u0000\u019e!\u0001"+
		"\u0000\u0000\u0000\u019f\u01a0\u0005\u0010\u0000\u0000\u01a0\u01a1\u0005"+
		" \u0000\u0000\u01a1\u01a2\u0003(\u0014\u0000\u01a2\u01a3\u0005!\u0000"+
		"\u0000\u01a3\u01a4\u0005\u0011\u0000\u0000\u01a4\u01a5\u0005?\u0000\u0000"+
		"\u01a5\u01aa\u0005A\u0000\u0000\u01a6\u01a9\u0003\u0012\t\u0000\u01a7"+
		"\u01a9\u0005?\u0000\u0000\u01a8\u01a6\u0001\u0000\u0000\u0000\u01a8\u01a7"+
		"\u0001\u0000\u0000\u0000\u01a9\u01ac\u0001\u0000\u0000\u0000\u01aa\u01a8"+
		"\u0001\u0000\u0000\u0000\u01aa\u01ab\u0001\u0000\u0000\u0000\u01ab\u01ad"+
		"\u0001\u0000\u0000\u0000\u01ac\u01aa\u0001\u0000\u0000\u0000\u01ad\u01ae"+
		"\u0005B\u0000\u0000\u01ae#\u0001\u0000\u0000\u0000\u01af\u01b0\u0005\u0011"+
		"\u0000\u0000\u01b0\u01b1\u0005\u001c\u0000\u0000\u01b1\u01b2\u0005?\u0000"+
		"\u0000\u01b2\u01b7\u0005A\u0000\u0000\u01b3\u01b6\u0003\u0012\t\u0000"+
		"\u01b4\u01b6\u0005?\u0000\u0000\u01b5\u01b3\u0001\u0000\u0000\u0000\u01b5"+
		"\u01b4\u0001\u0000\u0000\u0000\u01b6\u01b9\u0001\u0000\u0000\u0000\u01b7"+
		"\u01b5\u0001\u0000\u0000\u0000\u01b7\u01b8\u0001\u0000\u0000\u0000\u01b8"+
		"\u01ba\u0001\u0000\u0000\u0000\u01b9\u01b7\u0001\u0000\u0000\u0000\u01ba"+
		"\u01be\u0005B\u0000\u0000\u01bb\u01bd\u0005?\u0000\u0000\u01bc\u01bb\u0001"+
		"\u0000\u0000\u0000\u01bd\u01c0\u0001\u0000\u0000\u0000\u01be\u01bc\u0001"+
		"\u0000\u0000\u0000\u01be\u01bf\u0001\u0000\u0000\u0000\u01bf\u01c1\u0001"+
		"\u0000\u0000\u0000\u01c0\u01be\u0001\u0000\u0000\u0000\u01c1\u01c2\u0005"+
		"\u0010\u0000\u0000\u01c2\u01c3\u0005 \u0000\u0000\u01c3\u01c4\u0003(\u0014"+
		"\u0000\u01c4\u01c5\u0005!\u0000\u0000\u01c5\u01c6\u0005?\u0000\u0000\u01c6"+
		"%\u0001\u0000\u0000\u0000\u01c7\u01cc\u0003(\u0014\u0000\u01c8\u01c9\u0005"+
		"\u001f\u0000\u0000\u01c9\u01cb\u0003(\u0014\u0000\u01ca\u01c8\u0001\u0000"+
		"\u0000\u0000\u01cb\u01ce\u0001\u0000\u0000\u0000\u01cc\u01ca\u0001\u0000"+
		"\u0000\u0000\u01cc\u01cd\u0001\u0000\u0000\u0000\u01cd\'\u0001\u0000\u0000"+
		"\u0000\u01ce\u01cc\u0001\u0000\u0000\u0000\u01cf\u01d0\u0006\u0014\uffff"+
		"\uffff\u0000\u01d0\u01d1\u0005 \u0000\u0000\u01d1\u01d2\u0003(\u0014\u0000"+
		"\u01d2\u01d3\u0005!\u0000\u0000\u01d3\u01ee\u0001\u0000\u0000\u0000\u01d4"+
		"\u01d5\u00057\u0000\u0000\u01d5\u01ee\u0003(\u0014\u0012\u01d6\u01d7\u0007"+
		"\u0001\u0000\u0000\u01d7\u01ee\u0003(\u0014\u0011\u01d8\u01ee\u00059\u0000"+
		"\u0000\u01d9\u01ee\u0005:\u0000\u0000\u01da\u01ee\u0005;\u0000\u0000\u01db"+
		"\u01ee\u0005<\u0000\u0000\u01dc\u01ee\u0005\u0013\u0000\u0000\u01dd\u01ee"+
		"\u0005\u0014\u0000\u0000\u01de\u01df\u0005\u0016\u0000\u0000\u01df\u01e0"+
		"\u0005 \u0000\u0000\u01e0\u01ee\u0005!\u0000\u0000\u01e1\u01e2\u00058"+
		"\u0000\u0000\u01e2\u01e4\u0005 \u0000\u0000\u01e3\u01e5\u0003&\u0013\u0000"+
		"\u01e4\u01e3\u0001\u0000\u0000\u0000\u01e4\u01e5\u0001\u0000\u0000\u0000"+
		"\u01e5\u01e6\u0001\u0000\u0000\u0000\u01e6\u01ee\u0005!\u0000\u0000\u01e7"+
		"\u01ee\u0003\u0016\u000b\u0000\u01e8\u01ea\u0005$\u0000\u0000\u01e9\u01eb"+
		"\u0003&\u0013\u0000\u01ea\u01e9\u0001\u0000\u0000\u0000\u01ea\u01eb\u0001"+
		"\u0000\u0000\u0000\u01eb\u01ec\u0001\u0000\u0000\u0000\u01ec\u01ee\u0005"+
		"%\u0000\u0000\u01ed\u01cf\u0001\u0000\u0000\u0000\u01ed\u01d4\u0001\u0000"+
		"\u0000\u0000\u01ed\u01d6\u0001\u0000\u0000\u0000\u01ed\u01d8\u0001\u0000"+
		"\u0000\u0000\u01ed\u01d9\u0001\u0000\u0000\u0000\u01ed\u01da\u0001\u0000"+
		"\u0000\u0000\u01ed\u01db\u0001\u0000\u0000\u0000\u01ed\u01dc\u0001\u0000"+
		"\u0000\u0000\u01ed\u01dd\u0001\u0000\u0000\u0000\u01ed\u01de\u0001\u0000"+
		"\u0000\u0000\u01ed\u01e1\u0001\u0000\u0000\u0000\u01ed\u01e7\u0001\u0000"+
		"\u0000\u0000\u01ed\u01e8\u0001\u0000\u0000\u0000\u01ee\u0203\u0001\u0000"+
		"\u0000\u0000\u01ef\u01f0\n\u0010\u0000\u0000\u01f0\u01f1\u0007\u0002\u0000"+
		"\u0000\u01f1\u0202\u0003(\u0014\u0011\u01f2\u01f3\n\u000f\u0000\u0000"+
		"\u01f3\u01f4\u0007\u0001\u0000\u0000\u01f4\u0202\u0003(\u0014\u0010\u01f5"+
		"\u01f6\n\u000e\u0000\u0000\u01f6\u01f7\u0007\u0003\u0000\u0000\u01f7\u0202"+
		"\u0003(\u0014\u000f\u01f8\u01f9\n\r\u0000\u0000\u01f9\u01fa\u0007\u0004"+
		"\u0000\u0000\u01fa\u0202\u0003(\u0014\u000e\u01fb\u01fc\n\f\u0000\u0000"+
		"\u01fc\u01fd\u00055\u0000\u0000\u01fd\u0202\u0003(\u0014\r\u01fe\u01ff"+
		"\n\u000b\u0000\u0000\u01ff\u0200\u00056\u0000\u0000\u0200\u0202\u0003"+
		"(\u0014\f\u0201\u01ef\u0001\u0000\u0000\u0000\u0201\u01f2\u0001\u0000"+
		"\u0000\u0000\u0201\u01f5\u0001\u0000\u0000\u0000\u0201\u01f8\u0001\u0000"+
		"\u0000\u0000\u0201\u01fb\u0001\u0000\u0000\u0000\u0201\u01fe\u0001\u0000"+
		"\u0000\u0000\u0202\u0205\u0001\u0000\u0000\u0000\u0203\u0201\u0001\u0000"+
		"\u0000\u0000\u0203\u0204\u0001\u0000\u0000\u0000\u0204)\u0001\u0000\u0000"+
		"\u0000\u0205\u0203\u0001\u0000\u0000\u0000F-48;@IKUWdmoty~\u0085\u0087"+
		"\u0091\u0098\u009c\u00a6\u00ae\u00b5\u00bc\u00c3\u00c7\u00cc\u00cf\u00d4"+
		"\u00d9\u00df\u00e3\u00ea\u00f2\u00fc\u0101\u010a\u010c\u0118\u011a\u0121"+
		"\u012d\u012f\u0136\u013c\u0144\u0146\u014a\u0156\u0158\u0164\u0166\u0171"+
		"\u0173\u017f\u0183\u0190\u0198\u019a\u01a8\u01aa\u01b5\u01b7\u01be\u01cc"+
		"\u01e4\u01ea\u01ed\u0201\u0203";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}