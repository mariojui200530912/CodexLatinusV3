package semantico;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Tabla de Tipos del compilador.
 * Registra todos los tipos primitivos, especiales, clases (.z), estructuras (.y) y arreglos
 * utilizados durante la compilación, junto con su tamaño en memoria (words/bytes),
 * peso jerárquico, paquete y relación de herencia.
 */
public class TablaTipos {

    public static class EntradaTipo {
        public String nombre;
        public String categoria;       // Primitivo, Especial, Clase / Estructura, Arreglo
        public String equivalencias;   // Equivalencias en .y / .z / .pig
        public String tipoPadre;       // Superclase (extends) o tipo base en arreglos
        public String paquete;
        public String visibilidad;
        public int tamanoWords;
        public int peso;
        public String detalles;

        public EntradaTipo(String nombre, String categoria, String equivalencias,
                           String tipoPadre, String paquete, String visibilidad,
                           int tamanoWords, int peso, String detalles) {
            this.nombre = nombre;
            this.categoria = categoria;
            this.equivalencias = equivalencias;
            this.tipoPadre = (tipoPadre != null && !tipoPadre.isEmpty()) ? tipoPadre : "-";
            this.paquete = (paquete != null && !paquete.isEmpty()) ? paquete : "-";
            this.visibilidad = (visibilidad != null && !visibilidad.isEmpty()) ? visibilidad : "default";
            this.tamanoWords = tamanoWords;
            this.peso = peso;
            this.detalles = (detalles != null) ? detalles : "";
        }

        public int getTamanoBytes() {
            return tamanoWords * 4;
        }
    }

    private static TablaTipos instancia;
    private final Map<String, EntradaTipo> tipos;

    private TablaTipos() {
        this.tipos = new LinkedHashMap<>();
        cargarTiposBase();
    }

    public static TablaTipos getInstancia() {
        if (instancia == null) {
            instancia = new TablaTipos();
        }
        return instancia;
    }

    /**
     * Limpia los tipos definidos por el usuario y recarga los tipos base del compilador.
     */
    public void reiniciar() {
        tipos.clear();
        cargarTiposBase();
    }

    private void cargarTiposBase() {
        registrar(new EntradaTipo("ENTERO", "Primitivo", "entero / int / numerus",
                "-", "-", "public", 1, ValidadorTipos.obtenerPeso(TipoDato.ENTERO),
                "Entero 32-bit con signo"));
        registrar(new EntradaTipo("DECIMAL", "Primitivo", "flotante / double, float / decimalis",
                "-", "-", "public", 1, ValidadorTipos.obtenerPeso(TipoDato.DECIMAL),
                "Flotante IEEE-754 (32-bit)"));
        registrar(new EntradaTipo("BOOLEANO", "Primitivo", "bool / boolean / bool",
                "-", "-", "public", 1, ValidadorTipos.obtenerPeso(TipoDato.BOOLEANO),
                "1 (true/verum) / 0 (false/falsus)"));
        registrar(new EntradaTipo("CARACTER", "Primitivo", "caracter / char / littera",
                "-", "-", "public", 1, ValidadorTipos.obtenerPeso(TipoDato.CARACTER),
                "Código ASCII"));
        registrar(new EntradaTipo("CADENA", "Primitivo (Heap)", "cadena / String / textum",
                "-", "-", "public", 1, ValidadorTipos.obtenerPeso(TipoDato.CADENA),
                "Puntero en Heap terminado en -1"));
        registrar(new EntradaTipo("VOID", "Especial", "(sin ->) / void / -",
                "-", "-", "public", 0, 0,
                "Sin valor de retorno"));
        registrar(new EntradaTipo("NULO", "Especial", "- / null / null",
                "-", "-", "public", 1, 0,
                "Referencia nula (-1) para objetos y arreglos"));
    }

    public void registrar(EntradaTipo entrada) {
        if (entrada != null && entrada.nombre != null) {
            tipos.put(entrada.nombre, entrada);
        }
    }

    /**
     * Registra una clase (.z) o estructura (.y) a partir de su Simbolo en la tabla global.
     */
    public void registrarTipoUsuario(Simbolo simClase) {
        if (simClase == null || simClase.id == null) return;

        int numAttrs = 0;
        StringBuilder detalleAttrs = new StringBuilder();
        for (Simbolo p : simClase.parametros) {
            if ("Atributo".equals(p.categoria)) {
                if (numAttrs > 0) detalleAttrs.append(", ");
                detalleAttrs.append(p.id).append(":").append(p.tipo);
                numAttrs++;
            }
        }
        int numMetodos = (simClase.vTableFirmas != null) ? simClase.vTableFirmas.size() : 0;
        String categoria = (numMetodos == 0 && simClase.clasePadre == null && (simClase.paquete == null || simClase.paquete.isEmpty()))
                ? "Estructura / Clase"
                : "Clase";
        String resumen = numAttrs + " atr., " + numMetodos + " mét."
                + (numAttrs > 0 ? " [" + detalleAttrs + "]" : "");

        registrar(new EntradaTipo(
                simClase.id,
                categoria,
                "Definido por usuario",
                simClase.clasePadre,
                (simClase.paquete != null && !simClase.paquete.isEmpty()) ? simClase.paquete : "(default)",
                simClase.visibilidad,
                simClase.tamano,
                0,
                resumen
        ));
    }

    /**
     * Registra un tipo compuesto de arreglo (ej. ENTERO[], Perro[]) cuando se declara en el programa.
     */
    public void registrarTipoArreglo(String tipoElemento, int dimensiones) {
        if (tipoElemento == null || tipoElemento.isEmpty()) return;
        int dims = Math.max(1, dimensiones);
        String sufijo = "[]".repeat(dims);
        String nombre = tipoElemento + sufijo;
        if (tipos.containsKey(nombre)) return;

        registrar(new EntradaTipo(
                nombre,
                "Arreglo",
                "Arreglo " + dims + "D de " + tipoElemento,
                tipoElemento,
                "-",
                "public",
                1,
                0,
                "Referencia en Heap (cabecera: numDims + tamaños + datos)"
        ));
    }

    public EntradaTipo buscar(String nombre) {
        if (nombre == null) return null;
        return tipos.get(nombre);
    }

    public boolean existe(String nombre) {
        return nombre != null && tipos.containsKey(nombre);
    }

    public int obtenerTamanoWords(String nombre) {
        EntradaTipo e = buscar(nombre);
        return (e != null) ? e.tamanoWords : 1;
    }

    public Collection<EntradaTipo> obtenerTodos() {
        return tipos.values();
    }

    /**
     * Convierte todas las entradas a filas listas para mostrar en TableView del IDE.
     */
    public List<String[]> aFilasTabla() {
        List<String[]> filas = new ArrayList<>();
        for (EntradaTipo e : tipos.values()) {
            String tamTexto = e.tamanoWords + (e.tamanoWords == 1 ? " word (" : " words (") + e.getTamanoBytes() + " B)";
            String pesoTexto = (e.peso > 0) ? String.valueOf(e.peso) : "-";
            filas.add(new String[]{
                    e.nombre,
                    e.categoria,
                    e.equivalencias,
                    e.tipoPadre,
                    e.paquete,
                    e.visibilidad,
                    tamTexto,
                    pesoTexto,
                    e.detalles
            });
        }
        return filas;
    }
}
