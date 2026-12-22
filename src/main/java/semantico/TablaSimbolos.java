package semantico;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TablaSimbolos {
    public Map<String, Simbolo> tabla;
    public TablaSimbolos padre;
    public String nombreEntorno;

    public List<TablaSimbolos> hijos;

    public int offset; // Contador para asignar posiciones relativas en el Stack/Heap

    // Variables para control de flujo (Ciclos)
    public boolean esCiclo;
    public String etiquetaBreak;
    public String etiquetaContinue;

    public TablaSimbolos(TablaSimbolos padre, String nombreEntorno) {
        this.tabla = new HashMap<>();
        this.padre = padre;
        this.nombreEntorno = nombreEntorno;
        this.offset = (padre != null) ? padre.offset : 0;
        this.esCiclo = false;
        this.etiquetaBreak = null;
        this.etiquetaContinue = null;

        this.hijos = new ArrayList<>();
        if (padre != null) {
            padre.hijos.add(this);
        }
    }

    public boolean insertar(Simbolo simbolo) {
        if (tabla.containsKey(simbolo.id)) {
            return false;
        }
        // Asignamos la dirección actual y aumentamos el offset para la siguiente variable
        simbolo.direccionMemoria = this.offset;
        this.offset += simbolo.tamano;

        tabla.put(simbolo.id, simbolo);
        return true;
    }

    // Busqueda recursiva (Sube por los entornos hasta encontrar el símbolo)
    public Simbolo buscar(String id) {
        if (tabla.containsKey(id)) {
            return tabla.get(id);
        }
        if (padre != null) {
            return padre.buscar(id);
        }
        return null;
    }

    // Busqueda estricta (Solo busca en el entorno actual)
    public Simbolo buscarLocal(String id) {
        return tabla.get(id);
    }

    /**
     * Verifica si ya existe una variable local o parámetro con el mismo nombre en este bloque o en algún bloque padre dentro del mismo metodo, funcion o main.
     * Se detiene en el límite de la función/metodo para permitir sombrear atributos de clase
     */
    public boolean existeVariableLocalEnAmbito(String id) {
        TablaSimbolos cursor = this;
        while (cursor != null) {
            if (cursor.nombreEntorno != null && cursor.nombreEntorno.startsWith("Clase_")) {
                break;
            }
            Simbolo existente = cursor.tabla.get(id);
            if (existente != null && "Variable".equals(existente.categoria)) {
                return true;
            }
            if (cursor.nombreEntorno != null &&
                    (cursor.nombreEntorno.startsWith("Metodo_") || cursor.nombreEntorno.startsWith("Funcion_"))) {
                break;
            }
            cursor = cursor.padre;
        }
        return false;
    }

    // Busqueda de clase ignorando sombras de constructores/metodos
    public Simbolo buscarClase(String nombreClase) {
        TablaSimbolos actual = this;
        while (actual != null) {
            Simbolo s = actual.buscarLocal(nombreClase);
            if (s != null && "Clase".equals(s.categoria)) {
                return s;
            }
            actual = actual.padre;
        }
        return null;
    }

    /**
     * Determina si el identificador 'id' se resuelve hacia un atributo de clase (Heap)
     * o hacia una variable/parámetro local (Stack), respetando el shadowing local.
     */
    public boolean esAtributo(String id) {
        TablaSimbolos cursor = this;
        while (cursor != null) {
            if (cursor.tabla.containsKey(id)) {
                Simbolo sim = cursor.tabla.get(id);
                return "Atributo".equals(sim.categoria)
                        || (cursor.nombreEntorno != null && cursor.nombreEntorno.startsWith("Clase_"));
            }
            cursor = cursor.padre;
        }
        return false;
    }

    // METODOS RECURSIVOS PARA CONTROL DE FLUJO
    public String obtenerEtiquetaBreak() {
        if (this.etiquetaBreak != null && !this.etiquetaBreak.isEmpty()) return this.etiquetaBreak;
        if (this.padre != null) return this.padre.obtenerEtiquetaBreak();
        return null;
    }

    public String obtenerEtiquetaContinue() {
        if (this.etiquetaContinue != null && !this.etiquetaContinue.isEmpty()) return this.etiquetaContinue;
        if (this.padre != null) return this.padre.obtenerEtiquetaContinue();
        return null;
    }
}