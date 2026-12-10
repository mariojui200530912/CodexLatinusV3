package ast.y;

import ast.Expresion;
import ast.Instruccion;
import ast.expresiones.*;
import ast.instrucciones.*;
import ast.instrucciones.NodoIncrementoDecremento;
import gramaticas.y.LenguajeYBaseVisitor;
import gramaticas.y.LenguajeYParser;
import semantico.TipoDato;
import semantico.ValidadorTipos;

import org.antlr.v4.runtime.tree.ParseTree;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LenguajeYCustomVisitor extends LenguajeYBaseVisitor<Object> {

    // --- PROGRAMA PRINCIPAL ---

    @Override
    public Object visitPrograma(LenguajeYParser.ProgramaContext ctx) {
        List<Instruccion> programa = new ArrayList<>();

        if (ctx.seccionEstructuras() != null) {
            programa.addAll((List<Instruccion>) visit(ctx.seccionEstructuras()));
        }

        if (ctx.seccionFunciones() != null) {
            programa.addAll((List<Instruccion>) visit(ctx.seccionFunciones()));
        }

        return programa;
    }

    // --- ESTRUCTURAS ---

    @Override
    public Object visitSeccionEstructuras(LenguajeYParser.SeccionEstructurasContext ctx) {
        List<Instruccion> estructuras = new ArrayList<>();
        for (LenguajeYParser.EstructuraDefContext estCtx : ctx.estructuraDef()) {
            estructuras.add((Instruccion) visit(estCtx));
        }
        return estructuras;
    }

    @Override
    public Object visitEstructuraDef(LenguajeYParser.EstructuraDefContext ctx) {
        int linea = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();

        String idEstructura = ctx.ID().getText();

        List<Instruccion> atributos = new ArrayList<>();
        for (LenguajeYParser.AtributoContext attrCtx : ctx.atributo()) {
            atributos.add((Instruccion) visit(attrCtx));
        }

        return new DefinicionClase(idEstructura, null, "public", atributos, linea, col);
    }

    @Override
    public Object visitAtributo(LenguajeYParser.AtributoContext ctx) {
        int linea = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();

        String tipoStr = ctx.tipoDato().getText();
        TipoDato tipo = ValidadorTipos.parsearTipo(tipoStr);
        String tipoObj = (tipo == TipoDato.OBJETO) ? tipoStr : null;

        String id = ctx.ID().getText();

        boolean esArreglo = !ctx.CORCHETE_A().isEmpty();

        return new DeclaracionAtributo("public", tipo, tipoObj, id, esArreglo, null, linea, col);
    }

    // --- FUNCIONES ---

    @Override
    public Object visitSeccionFunciones(LenguajeYParser.SeccionFuncionesContext ctx) {
        List<Instruccion> funciones = new ArrayList<>();
        for (LenguajeYParser.FuncionDefContext funcCtx : ctx.funcionDef()) {
            funciones.add((Instruccion) visit(funcCtx));
        }
        return funciones;
    }

    private void agregarInstruccion(List<Instruccion> lista, Object resultado) {
        if (resultado == null) return;
        if (resultado instanceof List<?>) {
            for (Object obj : (List<?>) resultado) {
                if (obj instanceof Instruccion) {
                    lista.add((Instruccion) obj);
                }
            }
        } else if (resultado instanceof Instruccion) {
            lista.add((Instruccion) resultado);
        }
    }

    @Override
    public Object visitFuncionDef(LenguajeYParser.FuncionDefContext ctx) {
        int linea = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();

        String idFuncion = ctx.ID().getText();

        String tipoRetornoStr = (ctx.FLECHA() != null) ? ctx.tipoDato().getText() : "void";
        TipoDato tipoRetorno = ValidadorTipos.parsearTipo(tipoRetornoStr);
        String tipoObjeto = (tipoRetorno == TipoDato.OBJETO) ? tipoRetornoStr : null;

        List<DefinicionFuncion.ParametroFormal> parametros = new ArrayList<>();
        if (ctx.parametros() != null) {
            parametros = (List<DefinicionFuncion.ParametroFormal>) visit(ctx.parametros());
        }

        List<Instruccion> bloque = new ArrayList<>();
        for (LenguajeYParser.InstruccionContext instCtx : ctx.instruccion()) {
            agregarInstruccion(bloque, visit(instCtx));
        }

        return new DefinicionFuncion(idFuncion, tipoRetorno, tipoObjeto, parametros, bloque, linea, col);
    }

    @Override
    public Object visitParametros(LenguajeYParser.ParametrosContext ctx) {
        List<DefinicionFuncion.ParametroFormal> lista = new ArrayList<>();
        for (LenguajeYParser.ParametroContext paramCtx : ctx.parametro()) {
            lista.add((DefinicionFuncion.ParametroFormal) visit(paramCtx));
        }
        return lista;
    }

    @Override
    public Object visitParametro(LenguajeYParser.ParametroContext ctx) {
        String tipoStr = ctx.tipoDato().getText();
        TipoDato tipo = ValidadorTipos.parsearTipo(tipoStr);
        String tipoObj = (tipo == TipoDato.OBJETO) ? tipoStr : null;
        String id = ctx.ID().getText();

        DefinicionFuncion.ParametroFormal param = new DefinicionFuncion.ParametroFormal(tipo, tipoObj, id);

        param.esArreglo = ctx.CORCHETE_A() != null && !ctx.CORCHETE_A().isEmpty();

        return param;
    }

    // --- INSTRUCCIONES BÁSICAS ---

    @Override
    public Object visitInstEstructura(LenguajeYParser.InstEstructuraContext ctx) {
        return visit(ctx.estructuraDef());
    }

    @Override
    public Object visitInstDeclaracion(LenguajeYParser.InstDeclaracionContext ctx) {
        return visit(ctx.declaracionLocal());
    }

    @Override
    public Object visitDeclaracionLocal(LenguajeYParser.DeclaracionLocalContext ctx) {
        int linea = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();

        String tipoStr = ctx.tipoDato().getText();
        TipoDato tipo = ValidadorTipos.parsearTipo(tipoStr);
        String tipoObj = (tipo == TipoDato.OBJETO) ? tipoStr : null;

        String id = ctx.ID().getText();
        int numDims = (ctx.CORCHETE_A() != null) ? ctx.CORCHETE_A().size() : 0;

        Expresion valor = null;
        if (ctx.IGUAL() != null && ctx.expresion().size() > numDims) {
            valor = (Expresion) visit(ctx.expresion(numDims));
        }

        Declaracion decl = new Declaracion(id, tipo, tipoObj, valor, linea, col);
        if (numDims > 0) {
            decl.esArreglo = true;
            if (valor == null) {
                List<Expresion> dims = new ArrayList<>();
                for (int i = 0; i < numDims; i++) {
                    dims.add((Expresion) visit(ctx.expresion(i)));
                }
                decl.valor = new InstanciaArreglo(tipo, tipoObj, dims, linea, col);
            }
        }

        return decl;
    }

    @Override
    public Object visitInstAsignacion(LenguajeYParser.InstAsignacionContext ctx) {
        Expresion destino = (Expresion) visit(ctx.acceso());
        Expresion valor = (Expresion) visit(ctx.expresion());
        return new Asignacion(destino, valor, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitInstInc(LenguajeYParser.InstIncContext ctx) {
        Expresion destino = (Expresion) visit(ctx.acceso());
        return new NodoIncrementoDecremento(destino, "++", ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitInstDec(LenguajeYParser.InstDecContext ctx) {
        Expresion destino = (Expresion) visit(ctx.acceso());
        return new NodoIncrementoDecremento(destino, "--", ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitInstLlamada(LenguajeYParser.InstLlamadaContext ctx) {
        String idFuncion = ctx.ID().getText();
        List<Expresion> args = new ArrayList<>();
        if (ctx.argumentos() != null) args = (List<Expresion>) visit(ctx.argumentos());

        LlamadaFuncion llamada = new LlamadaFuncion(idFuncion, args, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
        return new NodoLlamada(llamada, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitInstRetorno(LenguajeYParser.InstRetornoContext ctx) {
        Expresion valor = (ctx.expresion() != null) ? (Expresion) visit(ctx.expresion()) : null;
        return new NodoRetornar(valor, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitInstRomper(LenguajeYParser.InstRomperContext ctx) {
        return new NodoBreak(ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitInstContinuar(LenguajeYParser.InstContinuarContext ctx) {
        return new NodoContinue(ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitInstImprimir(LenguajeYParser.InstImprimirContext ctx) {
        int linea = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();

        List<Expresion> args = new ArrayList<>();
        if (ctx.argumentos() != null) args = (List<Expresion>) visit(ctx.argumentos());

        if (args.isEmpty()) {
            return new Imprimir(null, true, linea, col);
        }

        List<Instruccion> impresiones = new ArrayList<>();
        for (int i = 0; i < args.size(); i++) {
            boolean salto = (i == args.size() - 1);
            impresiones.add(new Imprimir(args.get(i), salto, linea, col));
        }

        return impresiones.size() == 1 ? impresiones.get(0) : impresiones;
    }

    @Override
    public Object visitInstLeer(LenguajeYParser.InstLeerContext ctx) {
        int linea = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();
        LlamadaFuncion leer = new LlamadaFuncion("leer", new ArrayList<>(), linea, col);
        return new NodoLlamada(leer, linea, col);
    }

    // --- CONTROL DE FLUJO ---

    @Override
    public Object visitInstIf(LenguajeYParser.InstIfContext ctx) { return visit(ctx.ifStmt()); }
    @Override
    public Object visitInstSwitch(LenguajeYParser.InstSwitchContext ctx) { return visit(ctx.switchStmt()); }
    @Override
    public Object visitInstFor(LenguajeYParser.InstForContext ctx) { return visit(ctx.forStmt()); }
    @Override
    public Object visitInstWhile(LenguajeYParser.InstWhileContext ctx) { return visit(ctx.whileStmt()); }
    @Override
    public Object visitInstDoWhile(LenguajeYParser.InstDoWhileContext ctx) { return visit(ctx.doWhileStmt()); }

    @Override
    public Object visitIfStmt(LenguajeYParser.IfStmtContext ctx) {
        int linea = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();

        List<Instruccion> bloqueActual = new ArrayList<>();
        List<Instruccion> bloqueVerdadero = new ArrayList<>();
        List<List<Instruccion>> bloquesSino = new ArrayList<>();
        List<Instruccion> bloqueContrario = new ArrayList<>();
        List<Expresion> condicionesSino = new ArrayList<>();

        int estado = 0; // 0 = SI, 1 = SINO, 2 = CONTRARIO

        // Escaneo lineal para agrupar las instrucciones dispersas de la gramática
        for (int i = 0; i < ctx.getChildCount(); i++) {
            ParseTree hijo = ctx.getChild(i);
            String texto = hijo.getText();

            if (texto.equals("si")) {
                estado = 0;
            } else if (texto.equals("sino")) {
                if (estado == 0) bloqueVerdadero = new ArrayList<>(bloqueActual);
                else if (estado == 1) bloquesSino.add(new ArrayList<>(bloqueActual));
                bloqueActual.clear();
                estado = 1;
            } else if (texto.equals("contrario")) {
                if (estado == 0) bloqueVerdadero = new ArrayList<>(bloqueActual);
                else if (estado == 1) bloquesSino.add(new ArrayList<>(bloqueActual));
                bloqueActual.clear();
                estado = 2;
            } else if (hijo instanceof LenguajeYParser.InstruccionContext) {
                agregarInstruccion(bloqueActual, visit(hijo));
            }
        }

        if (estado == 0) bloqueVerdadero = new ArrayList<>(bloqueActual);
        else if (estado == 1) bloquesSino.add(new ArrayList<>(bloqueActual));
        else if (estado == 2) bloqueContrario = new ArrayList<>(bloqueActual);

        Expresion condPrincipal = (Expresion) visit(ctx.expresion(0));
        for (int i = 1; i < ctx.expresion().size(); i++) {
            condicionesSino.add((Expresion) visit(ctx.expresion(i)));
        }

        NodoIf ifActual = null;
        for (int i = bloquesSino.size() - 1; i >= 0; i--) {
            List<Instruccion> falsoDeEste = (ifActual != null) ? Arrays.asList(ifActual) : bloqueContrario;
            ifActual = new NodoIf(condicionesSino.get(i), bloquesSino.get(i), falsoDeEste, linea, col);
        }

        List<Instruccion> falsoPrincipal = (ifActual != null) ? Arrays.asList(ifActual) : bloqueContrario;
        return new NodoIf(condPrincipal, bloqueVerdadero, falsoPrincipal, linea, col);
    }

    @Override
    public Object visitSwitchStmt(LenguajeYParser.SwitchStmtContext ctx) {
        Expresion expresionEvaluar = (Expresion) visit(ctx.expresion());
        List<NodoCaso> casos = new ArrayList<>();

        for (LenguajeYParser.CasoStmtContext caseCtx : ctx.casoStmt()) {
            casos.add((NodoCaso) visit(caseCtx));
        }

        List<Instruccion> bloqueDefault = null;
        if (!ctx.defaultStmt().isEmpty()) {
            bloqueDefault = (List<Instruccion>) visit(ctx.defaultStmt(0));
        }

        return new NodoSwitch(expresionEvaluar, casos, bloqueDefault, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitCasoStmt(LenguajeYParser.CasoStmtContext ctx) {
        Expresion valorCaso = (Expresion) visit(ctx.expresion());
        List<Instruccion> instrucciones = new ArrayList<>();
        for (LenguajeYParser.InstruccionContext instCtx : ctx.instruccion()) {
            agregarInstruccion(instrucciones, visit(instCtx));
        }
        return new NodoCaso(valorCaso, instrucciones, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitDefaultStmt(LenguajeYParser.DefaultStmtContext ctx) {
        List<Instruccion> instrucciones = new ArrayList<>();
        for (LenguajeYParser.InstruccionContext instCtx : ctx.instruccion()) {
            agregarInstruccion(instrucciones, visit(instCtx));
        }
        return instrucciones;
    }

    @Override
    public Object visitForStmt(LenguajeYParser.ForStmtContext ctx) {
        int linea = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();

        int primerPuntoComa = -1;
        int segundoPuntoComa = -1;
        int parenC = -1;
        for (int i = 0; i < ctx.getChildCount(); i++) {
            String texto = ctx.getChild(i).getText();
            if (texto.equals(";")) {
                if (primerPuntoComa == -1) primerPuntoComa = i;
                else if (segundoPuntoComa == -1) segundoPuntoComa = i;
            } else if (texto.equals(")") && segundoPuntoComa != -1 && parenC == -1) {
                parenC = i;
            }
        }

        Instruccion inicializacion = null;
        if (ctx.declaracionLocal() != null) {
            inicializacion = (Instruccion) visit(ctx.declaracionLocal());
        } else {
            Expresion destInit = null;
            Expresion valInit = null;
            for (int i = 0; i < primerPuntoComa; i++) {
                ParseTree hijo = ctx.getChild(i);
                if (hijo instanceof LenguajeYParser.AccesoContext) {
                    destInit = (Expresion) visit(hijo);
                } else if (hijo instanceof LenguajeYParser.ExpresionContext) {
                    valInit = (Expresion) visit(hijo);
                }
            }
            if (destInit != null && valInit != null) {
                inicializacion = new Asignacion(destInit, valInit, linea, col);
            }
        }

        Expresion condicion = null;
        for (int i = primerPuntoComa + 1; i < segundoPuntoComa; i++) {
            ParseTree hijo = ctx.getChild(i);
            if (hijo instanceof LenguajeYParser.ExpresionContext) {
                condicion = (Expresion) visit(hijo);
                break;
            }
        }

        Instruccion actualizacion = null;
        Expresion destAct = null;
        Expresion valAct = null;
        String opAct = null;
        for (int i = segundoPuntoComa + 1; i < parenC; i++) {
            ParseTree hijo = ctx.getChild(i);
            if (hijo instanceof LenguajeYParser.AccesoContext) {
                destAct = (Expresion) visit(hijo);
            } else if (hijo instanceof LenguajeYParser.ExpresionContext) {
                valAct = (Expresion) visit(hijo);
            } else if (hijo.getText().equals("++") || hijo.getText().equals("--")) {
                opAct = hijo.getText();
            }
        }
        if (destAct != null) {
            if (opAct != null) {
                actualizacion = new NodoIncrementoDecremento(destAct, opAct, linea, col);
            } else if (valAct != null) {
                actualizacion = new Asignacion(destAct, valAct, linea, col);
            }
        }

        List<Instruccion> bloque = new ArrayList<>();
        for (LenguajeYParser.InstruccionContext instCtx : ctx.instruccion()) {
            agregarInstruccion(bloque, visit(instCtx));
        }

        return new NodoPara(inicializacion, condicion, actualizacion, bloque, linea, col);
    }

    @Override
    public Object visitWhileStmt(LenguajeYParser.WhileStmtContext ctx) {
        Expresion condicion = (Expresion) visit(ctx.expresion());
        List<Instruccion> bloque = new ArrayList<>();
        for (LenguajeYParser.InstruccionContext instCtx : ctx.instruccion()) {
            agregarInstruccion(bloque, visit(instCtx));
        }
        return new NodoMientras(condicion, bloque, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitDoWhileStmt(LenguajeYParser.DoWhileStmtContext ctx) {
        Expresion condicion = (Expresion) visit(ctx.expresion());
        List<Instruccion> bloque = new ArrayList<>();
        for (LenguajeYParser.InstruccionContext instCtx : ctx.instruccion()) {
            agregarInstruccion(bloque, visit(instCtx));
        }
        return new NodoHacerMientras(bloque, condicion, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    // --- ACCESO Y EXPRESIONES ---

    @Override
    public Object visitAcceso(LenguajeYParser.AccesoContext ctx) {
        int linea = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();

        Expresion actual = new AccesoVariable(ctx.ID(0).getText(), linea, col);

        int idIndex = 1;
        int exprIndex = 0;

        for (int i = 1; i < ctx.getChildCount(); i++) {
            ParseTree hijo = ctx.getChild(i);
            String texto = hijo.getText();

            if (texto.equals(".")) {
                String prop = ctx.ID(idIndex++).getText();
                actual = new AccesoPropiedad(actual, prop, linea, col);
            } else if (texto.equals("[")) {
                Expresion indice = (Expresion) visit(ctx.expresion(exprIndex++));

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
        }
        return actual;
    }

    @Override
    public Object visitArgumentos(LenguajeYParser.ArgumentosContext ctx) {
        List<Expresion> args = new ArrayList<>();
        for (LenguajeYParser.ExpresionContext exprCtx : ctx.expresion()) {
            args.add((Expresion) visit(exprCtx));
        }
        return args;
    }

    @Override
    public Object visitExprSumaResta(LenguajeYParser.ExprSumaRestaContext ctx) {
        return crearBinaria(ctx.expresion(0), ctx.expresion(1), ctx.getChild(1).getText(), ctx);
    }

    @Override
    public Object visitExprMultDiv(LenguajeYParser.ExprMultDivContext ctx) {
        return crearBinaria(ctx.expresion(0), ctx.expresion(1), ctx.getChild(1).getText(), ctx);
    }

    @Override
    public Object visitExprRelacional(LenguajeYParser.ExprRelacionalContext ctx) {
        return crearBinaria(ctx.expresion(0), ctx.expresion(1), ctx.getChild(1).getText(), ctx);
    }

    @Override
    public Object visitExprIgualdad(LenguajeYParser.ExprIgualdadContext ctx) {
        return crearBinaria(ctx.expresion(0), ctx.expresion(1), ctx.getChild(1).getText(), ctx);
    }

    @Override
    public Object visitExprAnd(LenguajeYParser.ExprAndContext ctx) {
        return crearBinaria(ctx.expresion(0), ctx.expresion(1), ctx.getChild(1).getText(), ctx);
    }

    @Override
    public Object visitExprOr(LenguajeYParser.ExprOrContext ctx) {
        return crearBinaria(ctx.expresion(0), ctx.expresion(1), ctx.getChild(1).getText(), ctx);
    }

    private OperacionBinaria crearBinaria(ParseTree ctxIzq, ParseTree ctxDer, String op, org.antlr.v4.runtime.ParserRuleContext ctx) {
        Expresion izq = (Expresion) visit(ctxIzq);
        Expresion der = (Expresion) visit(ctxDer);
        return new OperacionBinaria(izq, der, op, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitExprNot(LenguajeYParser.ExprNotContext ctx) {
        Expresion expr = (Expresion) visit(ctx.expresion());
        return new OperacionUnaria(expr, "!", ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitExprUnario(LenguajeYParser.ExprUnarioContext ctx) {
        Expresion expr = (Expresion) visit(ctx.expresion());
        String op = ctx.getChild(0).getText();
        return new OperacionUnaria(expr, op, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitExprParentesis(LenguajeYParser.ExprParentesisContext ctx) {
        return visit(ctx.expresion());
    }

    @Override
    public Object visitExprAcceso(LenguajeYParser.ExprAccesoContext ctx) {
        return visit(ctx.acceso());
    }

    @Override
    public Object visitExprLlamada(LenguajeYParser.ExprLlamadaContext ctx) {
        String idFuncion = ctx.ID().getText();
        List<Expresion> args = new ArrayList<>();
        if (ctx.argumentos() != null) args = (List<Expresion>) visit(ctx.argumentos());
        return new LlamadaFuncion(idFuncion, args, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitExprLeer(LenguajeYParser.ExprLeerContext ctx) {
        return new LlamadaFuncion("leer", new ArrayList<>(), ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitExprInstanciaEstructura(LenguajeYParser.ExprInstanciaEstructuraContext ctx) {
        List<Expresion> elementos = new ArrayList<>();
        if (ctx.argumentos() != null) elementos = (List<Expresion>) visit(ctx.argumentos());
        return new InstanciaEstructura(elementos, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    // --- PRIMITIVOS ---

    @Override
    public Object visitExprEntero(LenguajeYParser.ExprEnteroContext ctx) {
        return new Primitivo(Integer.parseInt(ctx.getText()), TipoDato.ENTERO, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitExprFlotante(LenguajeYParser.ExprFlotanteContext ctx) {
        return new Primitivo(Double.parseDouble(ctx.getText()), TipoDato.DECIMAL, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitExprCadena(LenguajeYParser.ExprCadenaContext ctx) {
        String stringCrudo = ctx.getText();
        String valor = procesarEscapes(stringCrudo.substring(1, stringCrudo.length() - 1));
        return new Primitivo(valor, TipoDato.CADENA, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitExprCaracter(LenguajeYParser.ExprCaracterContext ctx) {
        String crudo = ctx.getText();
        String valor = procesarEscapes(crudo.substring(1, crudo.length() - 1));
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
    public Object visitExprVerdadero(LenguajeYParser.ExprVerdaderoContext ctx) {
        return new Primitivo(true, TipoDato.BOOLEANO, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }

    @Override
    public Object visitExprFalso(LenguajeYParser.ExprFalsoContext ctx) {
        return new Primitivo(false, TipoDato.BOOLEANO, ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine());
    }
}