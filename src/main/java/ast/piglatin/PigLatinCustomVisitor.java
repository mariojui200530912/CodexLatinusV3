package ast.piglatin;

import ast.Expresion;
import ast.Instruccion;
import ast.expresiones.*;
import ast.instrucciones.*;
import ast.instrucciones.NodoIncrementoDecremento;
import gramaticas.pigLatin.PigLatinBaseVisitor;
import gramaticas.pigLatin.PigLatinParser;
import semantico.TipoDato;
import semantico.ValidadorTipos;

import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.TerminalNode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PigLatinCustomVisitor extends PigLatinBaseVisitor<Object> {

    @Override
    public Object visitPrograma(PigLatinParser.ProgramaContext ctx) {
        List<Instruccion> programa = new ArrayList<>();

        // Extraer las importaciones primero
        for (PigLatinParser.ImportacionContext impCtx : ctx.importacion()) {
            programa.add((Instruccion) visit(impCtx));
        }
        if (ctx.seccionVariables() != null) {
            programa.addAll((List<Instruccion>) visit(ctx.seccionVariables()));
        }
        if (ctx.seccionPrincipal() != null) {
            programa.addAll((List<Instruccion>) visit(ctx.seccionPrincipal()));
        }
        return programa;
    }

    @Override
    public Object visitImportacion(PigLatinParser.ImportacionContext ctx) {
        int linea = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();

        // Reconstruir la ruta original (ej. banco.Cuenta.z)
        StringBuilder rutaCruda = new StringBuilder();
        for (int i = 1; i < ctx.getChildCount(); i++) {
            String texto = ctx.getChild(i).getText();
            if (!texto.equals(";")) {
                rutaCruda.append(texto);
            }
        }

        String[] partes = rutaCruda.toString().split("\\.");
        String extension = partes[partes.length - 1];
        String rutaSinExtension = String.join(java.io.File.separator, java.util.Arrays.copyOfRange(partes, 0, partes.length - 1));
        String rutaFinal = rutaSinExtension + "." + extension;

        return new ImportarArchivo(rutaFinal, linea, col);
    }

    @Override
    public Object visitSeccionVariables(PigLatinParser.SeccionVariablesContext ctx) {
        List<Instruccion> declaraciones = new ArrayList<>();
        for (PigLatinParser.DeclaracionContext declCtx : ctx.declaracion()) {
            declaraciones.add((Instruccion) visit(declCtx));
        }
        return declaraciones;
    }

    @Override
    public Object visitDeclNormal(PigLatinParser.DeclNormalContext ctx) {
        int linea = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();

        String id = ctx.ID().getText();
        TipoDato tipo = TipoDato.NULO; // Por defecto para inferencia
        String tipoObj = null;

        if (ctx.tipoDato() != null) {
            String tipoStr = ctx.tipoDato().getText();
            tipo = ValidadorTipos.parsearTipo(tipoStr);
            tipoObj = (tipo == TipoDato.OBJETO) ? tipoStr : null;
        }

        Expresion valor = (Expresion) visit(ctx.expresion());
        return new Declaracion(id, tipo, tipoObj, valor, linea, col);
    }

    @Override
    public Object visitDeclObjetoNovus(PigLatinParser.DeclObjetoNovusContext ctx) {
        int linea = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();

        String id = ctx.ID().getText();
        String claseInstancia = ctx.tipoDato(0).getText();

        // Si hay un segundo tipoDato, es el tipo explícito; si no, es el mismo de la instancia
        String tipoObjeto = (ctx.tipoDato().size() > 1) ? ctx.tipoDato(1).getText() : claseInstancia;

        List<Expresion> args = new ArrayList<>();
        if (ctx.argumentos() != null) args = (List<Expresion>) visit(ctx.argumentos());

        Expresion valor = new InstanciaObjeto(claseInstancia, args, linea, col);
        return new Declaracion(id, TipoDato.OBJETO, tipoObjeto, valor, linea, col);
    }

    @Override
    public Object visitDeclObjetoNull(PigLatinParser.DeclObjetoNullContext ctx) {
        int linea = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();

        String id = ctx.ID().getText();
        String tipoObjeto = ctx.tipoDato().getText();

        Expresion valorNull = new Primitivo("null", TipoDato.NULO, linea, col);
        return new Declaracion(id, TipoDato.OBJETO, tipoObjeto, valorNull, linea, col);
    }

    @Override
    public Object visitDeclBooleanoCorto(PigLatinParser.DeclBooleanoCortoContext ctx) {
        int linea = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();

        String id = ctx.ID().getText();
        boolean valorBool = ctx.VERUM() != null;
        Expresion valor = new Primitivo(valorBool, TipoDato.BOOLEANO, linea, col);
        return new Declaracion(id, TipoDato.BOOLEANO, null, valor, linea, col);
    }

    @Override
    public Object visitDeclArreglo(PigLatinParser.DeclArregloContext ctx) {
        int linea = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();

        String id = ctx.ID().getText();
        String tipoStr = ctx.tipoDato().getText();
        TipoDato tipo = ValidadorTipos.parsearTipo(tipoStr);
        String tipoObj = (tipo == TipoDato.OBJETO) ? tipoStr : null;

        Expresion valor;
        if (ctx.LLAVE_A() != null) {
            List<Expresion> elementos = new ArrayList<>();
            if (ctx.argumentos() != null) elementos = (List<Expresion>) visit(ctx.argumentos());
            valor = new ArregloLiteral(elementos, linea, col);
        } else {
            List<Expresion> dimensiones = new ArrayList<>();
            for (PigLatinParser.ExpresionContext dimCtx : ctx.expresion()) {
                dimensiones.add((Expresion) visit(dimCtx));
            }
            valor = new InstanciaArreglo(tipo, tipoObj, dimensiones, linea, col);
        }

        Declaracion decl = new Declaracion(id, tipo, tipoObj, valor, linea, col);
        decl.esArreglo = true;
        return decl;
    }

    @Override
    public Object visitSeccionPrincipal(PigLatinParser.SeccionPrincipalContext ctx) {
        List<Instruccion> bloque = new ArrayList<>();
        for (PigLatinParser.InstruccionContext instCtx : ctx.instruccion()) {
            Object res = visit(instCtx);
            if (res instanceof List) {
                bloque.addAll((List<Instruccion>) res);
            } else if (res instanceof Instruccion) {
                bloque.add((Instruccion) res);
            }
        }
        return bloque;
    }

    @Override
    public Object visitInstAsignacion(PigLatinParser.InstAsignacionContext ctx) {
        Expresion destino = (Expresion) visit(ctx.acceso());
        Expresion valor = (Expresion) visit(ctx.expresion());
        return new Asignacion(destino, valor, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitInstInc(PigLatinParser.InstIncContext ctx) {
        Expresion destino = (Expresion) visit(ctx.acceso());
        return new NodoIncrementoDecremento(destino, "++", ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitInstDec(PigLatinParser.InstDecContext ctx) {
        Expresion destino = (Expresion) visit(ctx.acceso());
        return new NodoIncrementoDecremento(destino, "--", ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitInstLlamada(PigLatinParser.InstLlamadaContext ctx) {
        int linea = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();

        Expresion base = (Expresion) visit(ctx.acceso());
        List<Expresion> args = new ArrayList<>();
        if (ctx.argumentos() != null) args = (List<Expresion>) visit(ctx.argumentos());

        Expresion llamada = construirLlamada(base, args, linea, col);
        if (llamada != null) {
            return new NodoLlamada(llamada, linea, col);
        }
        return null;
    }

    private Expresion construirLlamada(Expresion base, List<Expresion> args, int linea, int col) {
        if (base instanceof AccesoPropiedad) {
            AccesoPropiedad prop = (AccesoPropiedad) base;
            return new LlamadaMetodo(prop.objetoBase, prop.idPropiedad, args, linea, col);
        } else if (base instanceof AccesoVariable) {
            AccesoVariable var = (AccesoVariable) base;
            return new LlamadaFuncion(var.id, args, linea, col);
        }
        return null;
    }

    @Override
    public Object visitInstLeerVar(PigLatinParser.InstLeerVarContext ctx) {
        int linea = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();
        LlamadaFuncion leer = new LlamadaFuncion("leer", new ArrayList<>(), linea, col);

        if (ctx.acceso() != null) {
            Expresion destino = (Expresion) visit(ctx.acceso());
            return new Asignacion(destino, leer, linea, col);
        }
        return new NodoLlamada(leer, linea, col);
    }

    @Override
    public Object visitInstImprimir(PigLatinParser.InstImprimirContext ctx) {
        int linea = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();

        List<Instruccion> impresiones = new ArrayList<>();
        for (PigLatinParser.ExpresionContext exprCtx : ctx.expresion()) {
            Expresion expr = (Expresion) visit(exprCtx);
            impresiones.add(new Imprimir(expr, true, linea, col));
        }
        return impresiones;
    }

    @Override
    public Object visitInstSi(PigLatinParser.InstSiContext ctx) {
        int linea = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();

        Expresion condPrincipal = (Expresion) visit(ctx.expresion(0));
        List<Instruccion> bloquePrincipal = new ArrayList<>();

        class AliterData {
            Expresion cond;
            List<Instruccion> bloque = new ArrayList<>();
        }

        List<AliterData> aliters = new ArrayList<>();
        AliterData aliterActual = null;
        boolean enPrincipal = false;
        boolean enAliter = false;
        int exprIndex = 1;

        for (int i = 0; i < ctx.getChildCount(); i++) {
            org.antlr.v4.runtime.tree.ParseTree child = ctx.getChild(i);
            String texto = child.getText();
            if (texto.equals("si")) {
                enPrincipal = true;
                enAliter = false;
            } else if (texto.equals("aliter")) {
                enPrincipal = false;
                enAliter = true;
                aliterActual = new AliterData();
                aliters.add(aliterActual);
                if (i + 1 < ctx.getChildCount() && ctx.getChild(i + 1).getText().equals("(")) {
                    aliterActual.cond = (Expresion) visit(ctx.expresion(exprIndex++));
                }
            } else if (child instanceof PigLatinParser.InstruccionContext) {
                List<Instruccion> instr = aplanarBloque((PigLatinParser.InstruccionContext) child);
                if (enPrincipal) {
                    bloquePrincipal.addAll(instr);
                } else if (enAliter && aliterActual != null) {
                    aliterActual.bloque.addAll(instr);
                }
            }
        }

        List<Instruccion> bloqueFalsoFinal = new ArrayList<>();
        NodoIf ifAnidado = null;

        for (int i = aliters.size() - 1; i >= 0; i--) {
            AliterData ad = aliters.get(i);
            if (ad.cond == null) {
                bloqueFalsoFinal = ad.bloque;
            } else {
                List<Instruccion> falsoDeEste = (ifAnidado != null) ? Arrays.asList(ifAnidado) : bloqueFalsoFinal;
                ifAnidado = new NodoIf(ad.cond, ad.bloque, falsoDeEste, linea, col);
                bloqueFalsoFinal = Arrays.asList(ifAnidado);
            }
        }

        return new NodoIf(condPrincipal, bloquePrincipal, bloqueFalsoFinal, linea, col);
    }

    @Override
    public Object visitInstDum(PigLatinParser.InstDumContext ctx) {
        Expresion condicion = (Expresion) visit(ctx.expresion());
        List<Instruccion> bloque = aplanarBloque(ctx.instruccion());
        return new NodoMientras(condicion, bloque, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitInstFacere(PigLatinParser.InstFacereContext ctx) {
        Expresion condicion = (Expresion) visit(ctx.expresion());
        List<Instruccion> bloque = aplanarBloque(ctx.instruccion());
        return new NodoHacerMientras(bloque, condicion, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitInstPer(PigLatinParser.InstPerContext ctx) {
        int linea = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();

        Instruccion inicializacion;
        if (ctx.ESTO() != null) {
            String id = ctx.ID().getText();
            TipoDato tipo = TipoDato.NULO;
            String tipoObj = null;
            if (ctx.tipoDato() != null) {
                String tipoStr = ctx.tipoDato().getText();
                tipo = ValidadorTipos.parsearTipo(tipoStr);
                tipoObj = (tipo == TipoDato.OBJETO) ? tipoStr : null;
            }
            Expresion val = (Expresion) visit(ctx.expresion(0));
            inicializacion = new Declaracion(id, tipo, tipoObj, val, linea, col);
        } else {
            Expresion destino = (Expresion) visit(ctx.acceso(0));
            Expresion val = (Expresion) visit(ctx.expresion(0));
            inicializacion = new Asignacion(destino, val, linea, col);
        }

        Expresion condicion = (Expresion) visit(ctx.expresion(ctx.ESTO() != null ? 1 : 1));

        Instruccion actualizacion;
        int lastAcceso = ctx.acceso().size() - 1;
        if (ctx.MAS_MAS() != null) {
            actualizacion = new NodoIncrementoDecremento((Expresion) visit(ctx.acceso(lastAcceso)), "++", linea, col);
        } else if (ctx.MENOS_MENOS() != null) {
            actualizacion = new NodoIncrementoDecremento((Expresion) visit(ctx.acceso(lastAcceso)), "--", linea, col);
        } else {
            Expresion destino = (Expresion) visit(ctx.acceso(lastAcceso));
            Expresion valor = (Expresion) visit(ctx.expresion(ctx.expresion().size() - 1));
            actualizacion = new Asignacion(destino, valor, linea, col);
        }

        List<Instruccion> bloque = aplanarBloque(ctx.instruccion());
        return new NodoPara(inicializacion, condicion, actualizacion, bloque, linea, col);
    }

    @Override
    public Object visitInstInterrumpe(PigLatinParser.InstInterrumpeContext ctx) {
        return new NodoBreak(ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitInstPerge(PigLatinParser.InstPergeContext ctx) {
        return new NodoContinue(ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    private List<Instruccion> aplanarBloque(PigLatinParser.InstruccionContext instCtx) {
        List<Instruccion> bloque = new ArrayList<>();
        Object res = visit(instCtx);
        if (res instanceof List) {
            bloque.addAll((List<Instruccion>) res);
        } else if (res instanceof Instruccion) {
            bloque.add((Instruccion) res);
        }
        return bloque;
    }

    private List<Instruccion> aplanarBloque(List<PigLatinParser.InstruccionContext> listaCtx) {
        List<Instruccion> bloque = new ArrayList<>();
        if (listaCtx != null) {
            for (PigLatinParser.InstruccionContext instCtx : listaCtx) {
                bloque.addAll(aplanarBloque(instCtx));
            }
        }
        return bloque;
    }

    @Override
    public Object visitAcceso(PigLatinParser.AccesoContext ctx) {
        int linea = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();

        Expresion actual = null;
        int i = 0;
        int totalHijos = ctx.getChildCount();

        while (i < totalHijos) {
            ParseTree hijo = ctx.getChild(i);

            if (hijo instanceof TerminalNode) {
                int tipoToken = ((TerminalNode) hijo).getSymbol().getType();

                if (tipoToken == PigLatinParser.ID) {
                    String texto = hijo.getText();
                    if (actual == null) {
                        actual = new AccesoVariable(texto, linea, col);
                    } else {
                        actual = new AccesoPropiedad(actual, texto, linea, col);
                    }
                } else if (tipoToken == PigLatinParser.PAREN_A) {
                    List<Expresion> args = new ArrayList<>();
                    if (i + 1 < totalHijos && ctx.getChild(i + 1) instanceof PigLatinParser.ArgumentosContext) {
                        args = (List<Expresion>) visit(ctx.getChild(i + 1));
                        i++;
                    }
                    if (i + 1 < totalHijos && ctx.getChild(i + 1) instanceof TerminalNode
                            && ((TerminalNode) ctx.getChild(i + 1)).getSymbol().getType() == PigLatinParser.PAREN_C) {
                        i++;
                    }
                    Expresion llamada = construirLlamada(actual, args, linea, col);
                    if (llamada != null) {
                        actual = llamada;
                    }
                }
            } else if (hijo instanceof PigLatinParser.ExpresionContext) {
                Expresion indice = (Expresion) visit(hijo);

                if (actual instanceof AccesoArreglo) {
                    // Agrupar índices contiguos en el mismo nodo
                    ((AccesoArreglo) actual).indices.add(indice);
                } else {
                    // Primer índice: crear el nodo
                    List<Expresion> listaIndices = new ArrayList<>();
                    listaIndices.add(indice);
                    actual = new AccesoArreglo(actual, listaIndices, linea, col);
                }
            }
            i++;
        }
        return actual;
    }

    @Override
    public Object visitArgumentos(PigLatinParser.ArgumentosContext ctx) {
        List<Expresion> args = new ArrayList<>();
        for (PigLatinParser.ExpresionContext exprCtx : ctx.expresion()) {
            args.add((Expresion) visit(exprCtx));
        }
        return args;
    }

    @Override
    public Object visitExprSumaResta(PigLatinParser.ExprSumaRestaContext ctx) {
        return crearBinaria(ctx.expresion(0), ctx.expresion(1), ctx.getChild(1).getText(), ctx);
    }

    @Override
    public Object visitExprMultDiv(PigLatinParser.ExprMultDivContext ctx) {
        return crearBinaria(ctx.expresion(0), ctx.expresion(1), ctx.getChild(1).getText(), ctx);
    }

    @Override
    public Object visitExprRelacional(PigLatinParser.ExprRelacionalContext ctx) {
        return crearBinaria(ctx.expresion(0), ctx.expresion(1), ctx.getChild(1).getText(), ctx);
    }

    @Override
    public Object visitExprIgualdad(PigLatinParser.ExprIgualdadContext ctx) {
        return crearBinaria(ctx.expresion(0), ctx.expresion(1), ctx.getChild(1).getText(), ctx);
    }

    @Override
    public Object visitExprAnd(PigLatinParser.ExprAndContext ctx) {
        return crearBinaria(ctx.expresion(0), ctx.expresion(1), ctx.getChild(1).getText(), ctx);
    }

    @Override
    public Object visitExprOr(PigLatinParser.ExprOrContext ctx) {
        return crearBinaria(ctx.expresion(0), ctx.expresion(1), ctx.getChild(1).getText(), ctx);
    }

    private OperacionBinaria crearBinaria(ParseTree ctxIzq, ParseTree ctxDer, String op, org.antlr.v4.runtime.ParserRuleContext ctx) {
        Expresion izq = (Expresion) visit(ctxIzq);
        Expresion der = (Expresion) visit(ctxDer);
        return new OperacionBinaria(izq, der, op, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitExprNot(PigLatinParser.ExprNotContext ctx) {
        Expresion expr = (Expresion) visit(ctx.expresion());
        return new OperacionUnaria(expr, "!", ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitExprUnario(PigLatinParser.ExprUnarioContext ctx) {
        Expresion expr = (Expresion) visit(ctx.expresion());
        String op = ctx.getChild(0).getText();
        return new OperacionUnaria(expr, op, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitExprAgrupacion(PigLatinParser.ExprAgrupacionContext ctx) {
        return visit(ctx.expresion());
    }

    @Override
    public Object visitExprAccesoVariable(PigLatinParser.ExprAccesoVariableContext ctx) {
        return visit(ctx.acceso());
    }

    @Override
    public Object visitExprLlamadaMetodo(PigLatinParser.ExprLlamadaMetodoContext ctx) {
        int linea = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();

        Expresion base = (Expresion) visit(ctx.acceso());
        List<Expresion> args = new ArrayList<>();
        if (ctx.argumentos() != null) args = (List<Expresion>) visit(ctx.argumentos());

        Expresion llamada = construirLlamada(base, args, linea, col);
        return (llamada != null) ? llamada : base;
    }

    @Override
    public Object visitExprInstanciaStruct(PigLatinParser.ExprInstanciaStructContext ctx) {
        List<Expresion> elementos = new ArrayList<>();
        if (ctx.argumentos() != null) elementos = (List<Expresion>) visit(ctx.argumentos());
        return new InstanciaEstructura(elementos, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitExprNovus(PigLatinParser.ExprNovusContext ctx) {
        String idClase = ctx.tipoDato().getText();
        List<Expresion> args = new ArrayList<>();
        if (ctx.argumentos() != null) args = (List<Expresion>) visit(ctx.argumentos());
        return new InstanciaObjeto(idClase, args, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitExprEntero(PigLatinParser.ExprEnteroContext ctx) {
        return new Primitivo(Integer.parseInt(ctx.getText()), TipoDato.ENTERO, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitExprDecimal(PigLatinParser.ExprDecimalContext ctx) {
        return new Primitivo(Double.parseDouble(ctx.getText()), TipoDato.DECIMAL, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitExprCadena(PigLatinParser.ExprCadenaContext ctx) {
        String stringCrudo = ctx.getText();
        String valor = procesarEscapes(stringCrudo.substring(1, stringCrudo.length() - 1));
        return new Primitivo(valor, TipoDato.CADENA, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitExprCaracter(PigLatinParser.ExprCaracterContext ctx) {
        String stringCrudo = ctx.getText();
        String valor = procesarEscapes(stringCrudo.substring(1, stringCrudo.length() - 1));
        return new Primitivo(valor, TipoDato.CARACTER, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    private String procesarEscapes(String texto) {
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

    @Override
    public Object visitExprVerum(PigLatinParser.ExprVerumContext ctx) {
        return new Primitivo(true, TipoDato.BOOLEANO, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitExprFalsus(PigLatinParser.ExprFalsusContext ctx) {
        return new Primitivo(false, TipoDato.BOOLEANO, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitExprNull(PigLatinParser.ExprNullContext ctx) {
        return new Primitivo("null", TipoDato.NULO, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }
}