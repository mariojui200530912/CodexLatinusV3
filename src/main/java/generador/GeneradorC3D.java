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


    public String obtenerCodigoString() {
        StringBuilder sb = new StringBuilder();

        sb.append("/* --- CÓDIGO DE TRES DIRECCIONES --- */\n");
        sb.append("#include <stdio.h>\n");
        sb.append("#include <stdlib.h>\n\n");

        // Memoria Principal
        sb.append("float Heap[65536];\n");
        sb.append("float Stack[65536];\n");
        sb.append("int P = 0;\n");
        sb.append("int H = 0;\n\n");

        if (contadorTemporales > 0) {
            sb.append("float ");
            for (int i = 0; i < contadorTemporales; i++) {
                sb.append("t").append(i);
                if (i < contadorTemporales - 1) {
                    sb.append(", ");
                }
            }
            sb.append(";\n\n");
        }

        // Rutinas auxiliares de runtime para impresión y concatenación en Heap
        sb.append("void __print_str(int idx) {\n");
        sb.append("\twhile ((int)Heap[idx] != -1) { printf(\"%c\", (char)(int)Heap[idx]); idx++; }\n");
        sb.append("}\n");
        sb.append("void __append_char(int c) { Heap[H++] = (float)c; }\n");
        sb.append("void __append_str(int idx) {\n");
        sb.append("\twhile ((int)Heap[idx] != -1) { Heap[H++] = Heap[idx++]; }\n");
        sb.append("}\n");
        sb.append("void __append_int(int val) {\n");
        sb.append("\tchar buf[32]; int n = sprintf(buf, \"%d\", val);\n");
        sb.append("\tfor (int i = 0; i < n; i++) Heap[H++] = (float)(unsigned char)buf[i];\n");
        sb.append("}\n");
        sb.append("void __append_float(float val) {\n");
        sb.append("\tchar buf[64]; int n = sprintf(buf, \"%.2f\", val);\n");
        sb.append("\tfor (int i = 0; i < n; i++) Heap[H++] = (float)(unsigned char)buf[i];\n");
        sb.append("}\n");
        sb.append("void __append_bool(int b) {\n");
        sb.append("\tconst char* s = b ? \"true\" : \"false\";\n");
        sb.append("\tfor (int i = 0; s[i] != '\\0'; i++) Heap[H++] = (float)(unsigned char)s[i];\n");
        sb.append("}\n");
        sb.append("int __read_str() {\n");
        sb.append("\tchar buf[256]; int start = H;\n");
        sb.append("\tif (scanf(\" %255[^\\r\\n]\", buf) == 1) {\n");
        sb.append("\t\tfor (int i = 0; buf[i] != '\\0'; i++) Heap[H++] = (float)(unsigned char)buf[i];\n");
        sb.append("\t}\n");
        sb.append("\tHeap[H++] = -1;\n");
        sb.append("\treturn start;\n");
        sb.append("}\n\n");

        // Identificar límites de cada función (DefinicionEtiqueta3D seguida de GuardarReturnAddress)
        List<Integer> iniciosFunciones = new ArrayList<>();
        List<String> nombresFunciones = new ArrayList<>();
        for (int i = 0; i < codigoFunciones.size(); i++) {
            if (codigoFunciones.get(i) instanceof cuartetas.DefinicionEtiqueta3D
                    && i + 1 < codigoFunciones.size()
                    && codigoFunciones.get(i + 1) instanceof cuartetas.GuardarReturnAddress) {
                iniciosFunciones.add(i);
                nombresFunciones.add(((cuartetas.DefinicionEtiqueta3D) codigoFunciones.get(i)).etiqueta);
            }
        }

        // Prototipos adelantados para soportar recursión mutua y llamadas adelantadas
        if (!nombresFunciones.isEmpty()) {
            sb.append("/* ========== PROTOTIPOS ========== */\n");
            for (String nombre : nombresFunciones) {
                sb.append("void ").append(nombre).append("();\n");
            }
            sb.append("\n");
        }

        // Definiciones de funciones válidas en C
        sb.append("/* ========== FUNCIONES ========== */\n");
        for (int f = 0; f < iniciosFunciones.size(); f++) {
            int inicio = iniciosFunciones.get(f);
            int fin = (f + 1 < iniciosFunciones.size()) ? iniciosFunciones.get(f + 1) : codigoFunciones.size();
            String nombre = nombresFunciones.get(f);

            sb.append("void ").append(nombre).append("() {\n");
            for (int i = inicio + 1; i < fin; i++) {
                Cuarteta c = codigoFunciones.get(i);
                if (c instanceof cuartetas.GuardarReturnAddress) continue;
                sb.append("\t").append(c.generarCodigo());
            }
            sb.append("}\n\n");
        }

        // Luego el main
        sb.append("/* ========== MAIN ========== */\n");
        sb.append("int main() {\n");
        for (Cuarteta c : codigoMain) {
            sb.append("\t").append(c.generarCodigo());
        }
        sb.append("\n\treturn 0;\n");
        sb.append("}\n");

        return sb.toString();
    }
}