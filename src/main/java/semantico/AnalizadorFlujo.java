package semantico;

import ast.Instruccion;
import ast.instrucciones.*;
import errores.GestorErrores;
import errores.TipoError;

import java.util.List;

// Analizador estático de flujo de control:

public class AnalizadorFlujo {

    private static class ResultadoFlujo {
        boolean retornaSiempre;
        boolean terminado;

        ResultadoFlujo(boolean retornaSiempre, boolean terminado) {
            this.retornaSiempre = retornaSiempre;
            this.terminado = terminado;
        }
    }

    // Verifica que toda función o metodo con retorno no-void retorne un valor en todos sus caminos.

    public static void validarFuncionOMetodo(List<Instruccion> bloque, boolean exigirRetorno,
                                             String nombre, int linea, int columna) {
        ResultadoFlujo res = analizarBloque(bloque);
        if (exigirRetorno && !res.retornaSiempre) {
            GestorErrores.getInstancia().agregarError(
                    TipoError.SEMANTICO,
                    "Falta sentencia de retorno: '" + nombre + "' debe retornar un valor en todos sus caminos de ejecución.",
                    linea, columna
            );
        }
    }

    public static void validarBloquePrincipal(List<Instruccion> instrucciones) {
        analizarBloque(instrucciones);
    }

    // Detecta código inalcanzable después de return / break / continue.

    private static ResultadoFlujo analizarBloque(List<Instruccion> instrucciones) {
        if (instrucciones == null || instrucciones.isEmpty()) {
            return new ResultadoFlujo(false, false);
        }

        boolean retornaSiempre = false;
        boolean terminado = false;

        for (Instruccion inst : instrucciones) {
            if (inst == null) continue;

            if (terminado) {
                String archivo = (inst.archivoOrigen != null)
                        ? inst.archivoOrigen
                        : GestorErrores.getInstancia().getArchivoActual();
                GestorErrores.getInstancia().agregarError(
                        TipoError.SEMANTICO,
                        "Código inalcanzable: esta instrucción nunca se ejecutará porque sigue a una sentencia de salto (return / break / continue).",
                        inst.linea, inst.columna, archivo
                );
                break;
            }

            if (inst instanceof NodoRetornar) {
                retornaSiempre = true;
                terminado = true;
            } else if (inst instanceof NodoBreak || inst instanceof NodoContinue) {
                terminado = true;
            } else if (inst instanceof NodoIf) {
                NodoIf nodoIf = (NodoIf) inst;
                ResultadoFlujo resV = analizarBloque(nodoIf.bloqueVerdadero);
                boolean tieneFalso = nodoIf.bloqueFalso != null && !nodoIf.bloqueFalso.isEmpty();
                ResultadoFlujo resF = tieneFalso ? analizarBloque(nodoIf.bloqueFalso) : new ResultadoFlujo(false, false);

                if (tieneFalso) {
                    if (resV.retornaSiempre && resF.retornaSiempre) {
                        retornaSiempre = true;
                        terminado = true;
                    } else if (resV.terminado && resF.terminado) {
                        terminado = true;
                    }
                }
            } else if (inst instanceof NodoMientras) {
                analizarBloque(((NodoMientras) inst).bloque);
            } else if (inst instanceof NodoPara) {
                analizarBloque(((NodoPara) inst).bloque);
            } else if (inst instanceof NodoHacerMientras) {
                analizarBloque(((NodoHacerMientras) inst).bloque);
            } else if (inst instanceof NodoSwitch) {
                NodoSwitch sw = (NodoSwitch) inst;
                boolean todosCasosRetornan = sw.bloqueDefault != null && !sw.bloqueDefault.isEmpty();
                if (sw.casos != null) {
                    for (NodoCaso caso : sw.casos) {
                        ResultadoFlujo rc = analizarBloque(caso.instrucciones);
                        if (!rc.retornaSiempre) {
                            todosCasosRetornan = false;
                        }
                    }
                }
                if (sw.bloqueDefault != null && !sw.bloqueDefault.isEmpty()) {
                    ResultadoFlujo rd = analizarBloque(sw.bloqueDefault);
                    if (!rd.retornaSiempre) {
                        todosCasosRetornan = false;
                    }
                }
                if (todosCasosRetornan) {
                    retornaSiempre = true;
                    terminado = true;
                }
            }
        }

        return new ResultadoFlujo(retornaSiempre, terminado);
    }
}
