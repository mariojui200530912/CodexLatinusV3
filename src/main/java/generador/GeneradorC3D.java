package generador;

import cuartetas.Cuarteta;
import semantico.TablaSimbolos;

import java.util.*;

public class GeneradorC3D {
    private static GeneradorC3D instancia;

    private int contadorTemporales;
    private int contadorEtiquetas;

    private List<Cuarteta> codigoFunciones;
    private List<Cuarteta> codigoMain;

    private boolean generandoFuncion;

    // Pilas globales para resolver los saltos de ciclos anidados
    public Stack<String> etiquetasBreak;
    public Stack<String> etiquetasContinue;

    private Map<String, TablaSimbolos> entornosClases;
    private Map<String, ast.instrucciones.DefinicionClase> definicionesClases;

    // Constructor privado (Patrón Singleton)
    private GeneradorC3D() {
        this.contadorTemporales = 0;
        this.contadorEtiquetas = 0;
        this.codigoFunciones = new ArrayList<>();
        this.codigoMain = new ArrayList<>();
        this.generandoFuncion = false;
        this.etiquetasBreak = new Stack<>();
        this.etiquetasContinue = new Stack<>();
        this.entornosClases = new HashMap<>();
        this.definicionesClases = new LinkedHashMap<>();
    }

    // Obtener la instancia global
    public static GeneradorC3D getInstancia() {
        if (instancia == null) {
            instancia = new GeneradorC3D();
        }
        return instancia;
    }

    public void limpiar() {
        this.contadorTemporales = 0;
        this.contadorEtiquetas = 0;
        this.codigoFunciones.clear();
        this.codigoMain.clear();
        this.generandoFuncion = false;
        this.etiquetasBreak.clear();
        this.etiquetasContinue.clear();
        this.entornosClases.clear();
        this.definicionesClases.clear();
    }

    public void iniciarGeneracionFuncion() {
        this.generandoFuncion = true;
    }

    public void finalizarGeneracionFuncion() {
        this.generandoFuncion = false;
    }

    public String generarTemporal() {
        return "t" + (contadorTemporales++);
    }

    public int getContadorTemporales() {
        return contadorTemporales;
    }

    public String generarEtiqueta() {
        return "L" + (contadorEtiquetas++);
    }

    public void agregarCuarteta(Cuarteta cuarteta) {
        if (this.generandoFuncion) {
            this.codigoFunciones.add(cuarteta);
        } else {
            this.codigoMain.add(cuarteta);
        }
    }

    public List<Cuarteta> getCodigoFunciones() {
        return Collections.unmodifiableList(this.codigoFunciones);
    }

    public List<Cuarteta> getCodigoMain() {
        return Collections.unmodifiableList(this.codigoMain);
    }

    public List<Cuarteta> getCuartetas() {
        List<Cuarteta> todas = new ArrayList<>();
        todas.addAll(this.codigoFunciones);
        todas.addAll(this.codigoMain);
        return todas;
    }

    public void guardarEntornoClase(String nombreClase, TablaSimbolos entorno) {
        this.entornosClases.put(nombreClase, entorno);
    }

    public TablaSimbolos obtenerEntornoClase(String nombreClase) {
        return this.entornosClases.get(nombreClase);
    }

    public void guardarDefinicionClase(String nombreClase, ast.instrucciones.DefinicionClase definicion) {
        this.definicionesClases.put(nombreClase, definicion);
    }

    public ast.instrucciones.DefinicionClase obtenerDefinicionClase(String nombreClase) {
        return this.definicionesClases.get(nombreClase);
    }

    public Collection<ast.instrucciones.DefinicionClase> obtenerTodasLasDefinicionesClases() {
        return this.definicionesClases.values();
    }
}