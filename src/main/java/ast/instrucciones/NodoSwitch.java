package ast.instrucciones;

import ast.Expresion;
import ast.Instruccion;
import ast.ResultadoC3D;
import cuartetas.Condicional3D;
import cuartetas.DefinicionEtiqueta3D;
import cuartetas.Goto3D;
import errores.GestorErrores;
import errores.TipoError;
import generador.GeneradorC3D;
import semantico.TablaSimbolos;
import semantico.TipoDato;

import java.util.List;

public class NodoSwitch extends Instruccion {
    public Expresion expresionPrincipal;
    public List<NodoCaso> casos;
    public List<Instruccion> bloqueDefault;

    public NodoSwitch(Expresion expresionPrincipal, List<NodoCaso> casos, List<Instruccion> bloqueDefault, int linea, int columna) {
        super(linea, columna);
        this.expresionPrincipal = expresionPrincipal;
        this.casos = casos;
        this.bloqueDefault = bloqueDefault;
    }

    @Override
    public Object generar(TablaSimbolos entorno) {
        GeneradorC3D gen = GeneradorC3D.getInstancia();

        ResultadoC3D resPrincipal = (ResultadoC3D) expresionPrincipal.generar(entorno);
        if (resPrincipal == null || resPrincipal.tipo == TipoDato.ERROR) return null;

        String L_Salida = gen.generarEtiqueta();
        String L_Default = (bloqueDefault != null && !bloqueDefault.isEmpty()) ? gen.generarEtiqueta() : L_Salida;

        if (casos != null) {
            for (NodoCaso caso : casos) caso.etiquetaBloque = gen.generarEtiqueta();
        }

        if (casos != null) {
            java.util.Set<String> casosLiteralesVistos = new java.util.HashSet<>();
            for (NodoCaso caso : casos) {
                ResultadoC3D resCaso = (ResultadoC3D) caso.expresion.generar(entorno);
                if (resCaso != null && resCaso.tipo != TipoDato.ERROR) {
                    if (semantico.ValidadorTipos.operarIgualdad(resPrincipal.tipo, resCaso.tipo) == TipoDato.ERROR) {
                        GestorErrores.getInstancia().agregarError(
                                TipoError.SEMANTICO,
                                "Incompatibilidad de tipos en 'caso'/'case': no se puede comparar '" + resPrincipal.tipo + "' con '" + resCaso.tipo + "'.",
                                caso.linea, caso.columna
                        );
                        continue;
                    }
                    if (resCaso.valorC3D instanceof cuartetas.Literal3D) {
                        String valLit = resCaso.valorC3D.obtenerValor();
                        if (!casosLiteralesVistos.add(valLit)) {
                            GestorErrores.getInstancia().agregarError(
                                    TipoError.SEMANTICO,
                                    "Etiqueta 'caso'/'case' duplicada con valor '" + valLit + "' en 'switch'/'elegir'.",
                                    caso.linea, caso.columna
                            );
                            continue;
                        }
                    }
                    gen.agregarCuarteta(new Condicional3D(resPrincipal.valorC3D, resCaso.valorC3D, "==", caso.etiquetaBloque));
                }
            }
        }

        gen.agregarCuarteta(new Goto3D(L_Default));

        if (casos != null) {
            for (NodoCaso caso : casos) {
                gen.agregarCuarteta(new DefinicionEtiqueta3D(caso.etiquetaBloque));
                TablaSimbolos entornoCaso = new TablaSimbolos(entorno, "Switch_Caso");

                // Inyección persistente de salida para NodoBreak (switch no es un ciclo para continue)
                entornoCaso.etiquetaBreak = L_Salida;
                if (caso.instrucciones != null) {
                    for (Instruccion inst : caso.instrucciones) {
                        if (inst != null) inst.generar(entornoCaso);
                    }
                }
            }
        }

        if (bloqueDefault != null && !bloqueDefault.isEmpty()) {
            gen.agregarCuarteta(new DefinicionEtiqueta3D(L_Default));
            TablaSimbolos entornoDefault = new TablaSimbolos(entorno, "Switch_Default");
            entornoDefault.etiquetaBreak = L_Salida; // CORRECCIÓN
            for (Instruccion inst : bloqueDefault) {
                if (inst != null) inst.generar(entornoDefault);
            }
        }

        gen.agregarCuarteta(new DefinicionEtiqueta3D(L_Salida));
        return null;
    }
}