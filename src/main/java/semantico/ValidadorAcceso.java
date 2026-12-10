package semantico;

import ast.ResultadoC3D;
import ast.instrucciones.DefinicionFuncion;
import errores.GestorErrores;
import errores.TipoError;
import generador.GeneradorC3D;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ValidadorAcceso {

    /**
     * Construye una firma única válida para C3D y RISC-V a partir del nombre y parámetros.
     * - Sin parámetros: "hablar"
     * - Con parámetros: "sumar__ENTERO_ENTERO", "procesar__ENTERO_ARR"
     */
    public static String construirFirmaMetodo(String idMetodo, List<DefinicionFuncion.ParametroFormal> parametros) {
        if (parametros == null || parametros.isEmpty()) {
            return idMetodo;
        }
        StringBuilder sb = new StringBuilder(idMetodo);
        sb.append("__");
        for (int i = 0; i < parametros.size(); i++) {
            if (i > 0) sb.append("_");
            DefinicionFuncion.ParametroFormal p = parametros.get(i);
            String base = (p.tipo == TipoDato.OBJETO && p.tipoObjeto != null) ? p.tipoObjeto : p.tipo.toString();
            sb.append(base);
            if (p.esArreglo) {
                sb.append("_ARR");
            }
        }
        return sb.toString();
    }

    public static boolean esSubclaseDe(TablaSimbolos entorno, String claseHija, String claseBase) {
        if (claseHija == null || claseBase == null) return false;
        String actual = claseHija;
        int limite = 0;
        while (actual != null && !actual.isEmpty() && limite++ < 100) {
            if (actual.equals(claseBase)) return true;
            Simbolo simC = entorno.buscarClase(actual);
            actual = (simC != null && "Clase".equals(simC.categoria)) ? simC.clasePadre : null;
        }
        return false;
    }

    /**
     * Obtiene el nombre de la clase desde donde se está ejecutando el código actual (null si es .pig o .y).
     */
    public static String obtenerClaseActual(TablaSimbolos entorno) {
        if (entorno == null) return null;
        Simbolo simThis = entorno.buscar("this");
        if (simThis != null && simThis.tipo != null && !simThis.tipo.isEmpty()) {
            return simThis.tipo;
        }
        TablaSimbolos cursor = entorno;
        while (cursor != null) {
            if (cursor.nombreEntorno != null && cursor.nombreEntorno.startsWith("Clase_")) {
                return cursor.nombreEntorno.substring("Clase_".length());
            }
            cursor = cursor.padre;
        }
        return null;
    }

    private static String obtenerPaqueteClase(TablaSimbolos entorno, String nombreClase) {
        if (nombreClase == null || entorno == null) return "";
        Simbolo simC = entorno.buscarClase(nombreClase);
        if (simC == null || simC.paquete == null) return "";
        return simC.paquete;
    }

    /**
     * Valida visibilidad (public, protected, default, private) para atributos, métodos y constructores.
     */
    public static boolean puedeAccederMiembro(TablaSimbolos entorno, Simbolo miembro, String tipoMiembro, int linea, int columna) {
        if (miembro == null) return false;

        String vis = (miembro.visibilidad != null) ? miembro.visibilidad.toLowerCase() : "default";
        if ("public".equals(vis)) {
            return true;
        }

        String claseLlamadora = obtenerClaseActual(entorno);
        String clasePropietaria = miembro.clasePropietaria;
        if (clasePropietaria == null || clasePropietaria.isEmpty()) {
            return true;
        }

        String paqLlamador = (claseLlamadora != null) ? obtenerPaqueteClase(entorno, claseLlamadora) : null;
        String paqPropietario = obtenerPaqueteClase(entorno, clasePropietaria);

        if ("private".equals(vis)) {
            if (claseLlamadora != null && claseLlamadora.equals(clasePropietaria)) {
                return true;
            }
            reportarAccesoDenegado(tipoMiembro, miembro.id, clasePropietaria, vis, claseLlamadora, linea, columna);
            return false;
        }

        if ("protected".equals(vis)) {
            if (claseLlamadora != null && (claseLlamadora.equals(clasePropietaria)
                    || esSubclaseDe(entorno, claseLlamadora, clasePropietaria)
                    || paqPropietario.equals(paqLlamador))) {
                return true;
            }
            reportarAccesoDenegado(tipoMiembro, miembro.id, clasePropietaria, vis, claseLlamadora, linea, columna);
            return false;
        }

        // Visibilidad 'default' (paquete)
        if (claseLlamadora != null) {
            if (paqPropietario.equals(paqLlamador)) {
                return true;
            }
            reportarAccesoDenegado(tipoMiembro, miembro.id, clasePropietaria, "default (paquete)", claseLlamadora, linea, columna);
            return false;
        } else {
            // Desde .pig / ámbito global: permitir si la clase no declara paquete (compatibilidad Proyecto 1),
            // denegar si la clase pertenece a un package explícito.
            if (paqPropietario.isEmpty()) {
                return true;
            }
            reportarAccesoDenegado(tipoMiembro, miembro.id, clasePropietaria, "default (paquete '" + paqPropietario + "')", null, linea, columna);
            return false;
        }
    }

    private static void reportarAccesoDenegado(String tipoMiembro, String nombreMiembro, String clasePropietaria,
                                               String visibilidad, String claseLlamadora, int linea, int columna) {
        String origen = (claseLlamadora != null) ? ("la clase '" + claseLlamadora + "'") : "el ámbito externo";
        GestorErrores.getInstancia().agregarError(
                TipoError.SEMANTICO,
                "Acceso denegado: el " + tipoMiembro + " '" + nombreMiembro + "' de la clase '" + clasePropietaria
                        + "' tiene visibilidad '" + visibilidad + "' y no es accesible desde " + origen + ".",
                linea, columna
        );
    }

    /**
     * Busca todos los métodos o constructores candidatos con el mismo nombre (soportando sobrecarga y herencia).
     * Los métodos sobrescritos en subclases reemplazan a los de igual firma en la superclase.
     */
    public static List<Simbolo> obtenerCandidatosMetodo(TablaSimbolos entorno, String nombreClase, String idMetodo, boolean soloLocal) {
        GeneradorC3D gen = GeneradorC3D.getInstancia();
        Map<String, Simbolo> porFirma = new LinkedHashMap<>();

        String claseActual = nombreClase;
        int limite = 0;
        while (claseActual != null && !claseActual.isEmpty() && limite++ < 100) {
            TablaSimbolos envClase = gen.obtenerEntornoClase(claseActual);
            if (envClase != null) {
                for (Simbolo sim : envClase.tabla.values()) {
                    if ("Metodo".equals(sim.categoria) && idMetodo.equals(sim.id)) {
                        String firma = (sim.firmaMetodo != null) ? sim.firmaMetodo : sim.id;
                        porFirma.putIfAbsent(firma, sim);
                    }
                }
            }
            if (soloLocal) break;
            Simbolo simC = entorno.buscarClase(claseActual);
            claseActual = (simC != null && "Clase".equals(simC.categoria)) ? simC.clasePadre : null;
        }

        return new ArrayList<>(porFirma.values());
    }

    /**
     * Resuelve la sobrecarga más adecuada entre los candidatos:
     * 1. Coincidencia exacta de tipos.
     * 2. Coincidencia compatible (promoción numérica, upcasting/polimorfismo, null).
     */
    public static Simbolo resolverSobrecarga(TablaSimbolos entorno, List<Simbolo> candidatos, List<ResultadoC3D> args) {
        if (candidatos == null || candidatos.isEmpty()) return null;

        int numArgs = (args != null) ? args.size() : 0;

        // Pasada 1: Coincidencia exacta
        for (Simbolo cand : candidatos) {
            int esperados = Math.max(0, cand.parametros.size() - 1);
            if (esperados != numArgs) continue;
            if (coincideArgumentos(entorno, cand, args, true)) {
                return cand;
            }
        }

        // Pasada 2: Coincidencia compatible (widening / herencia / null)
        for (Simbolo cand : candidatos) {
            int esperados = Math.max(0, cand.parametros.size() - 1);
            if (esperados != numArgs) continue;
            if (coincideArgumentos(entorno, cand, args, false)) {
                return cand;
            }
        }

        return null;
    }

    private static boolean coincideArgumentos(TablaSimbolos entorno, Simbolo metodo, List<ResultadoC3D> args, boolean exacto) {
        if (args == null) return true;
        for (int i = 0; i < args.size(); i++) {
            ResultadoC3D resArg = args.get(i);
            Simbolo paramFormal = metodo.parametros.get(i + 1); // índice 0 es 'this'

            TipoDato tipoEsperado = ValidadorTipos.parsearTipo(paramFormal.tipo);
            String tipoObjEsperado = paramFormal.tipo;
            boolean esperaArreglo = paramFormal.dimensionesArreglo != null && !paramFormal.dimensionesArreglo.isEmpty();

            if (exacto) {
                if (esperaArreglo != resArg.esArreglo) return false;
                if (tipoEsperado != resArg.tipo) return false;
                if (tipoEsperado == TipoDato.OBJETO) {
                    if (resArg.tipoStringOriginal == null || !resArg.tipoStringOriginal.equals(tipoObjEsperado)) {
                        return false;
                    }
                }
            } else {
                if (esperaArreglo) {
                    if (resArg.tipo != TipoDato.NULO && (!resArg.esArreglo || !ValidadorTipos.validarAsignacion(tipoEsperado, resArg.tipo))) {
                        return false;
                    }
                } else if (resArg.esArreglo) {
                    return false;
                } else if (!ValidadorTipos.validarAsignacion(tipoEsperado, resArg.tipo)) {
                    return false;
                }

                if (tipoEsperado == TipoDato.OBJETO && resArg.tipo == TipoDato.OBJETO && resArg.tipoStringOriginal != null) {
                    if (!esSubclaseDe(entorno, resArg.tipoStringOriginal, tipoObjEsperado)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
