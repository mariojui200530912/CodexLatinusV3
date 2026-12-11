package generador;

import cuartetas.Cuarteta;
import cuartetas.DefinicionEtiqueta3D;
import cuartetas.GuardarReturnAddress;

import java.util.ArrayList;
import java.util.List;

/**
 * Traduce las cuartetas del Código de Tres Direcciones (C3D) a código fuente C ejecutable.
 */
public class TraductorC {
    private final int cantidadTemporales;

    public TraductorC(int cantidadTemporales) {
        this.cantidadTemporales = cantidadTemporales;
    }

    public String traducir(List<Cuarteta> codigoFunciones, List<Cuarteta> codigoMain) {
        StringBuilder sb = new StringBuilder();

        sb.append("/* --- CÓDIGO DE TRES DIRECCIONES --- */\n");
        sb.append("#include <stdio.h>\n");
        sb.append("#include <stdlib.h>\n\n");

        // Memoria Principal
        sb.append("float Heap[65536];\n");
        sb.append("float Stack[65536];\n");
        sb.append("int P = 0;\n");
        sb.append("int H = 0;\n\n");

        if (cantidadTemporales > 0) {
            sb.append("float ");
            for (int i = 0; i < cantidadTemporales; i++) {
                sb.append("t").append(i);
                if (i < cantidadTemporales - 1) {
                    sb.append(", ");
                }
            }
            sb.append(";\n\n");
        }

        emitirRutinasRuntime(sb);

        // Identificar límites de cada función (DefinicionEtiqueta3D seguida de GuardarReturnAddress)
        List<Integer> iniciosFunciones = new ArrayList<>();
        List<String> nombresFunciones = new ArrayList<>();
        for (int i = 0; i < codigoFunciones.size(); i++) {
            if (codigoFunciones.get(i) instanceof DefinicionEtiqueta3D
                    && i + 1 < codigoFunciones.size()
                    && codigoFunciones.get(i + 1) instanceof GuardarReturnAddress) {
                iniciosFunciones.add(i);
                nombresFunciones.add(((DefinicionEtiqueta3D) codigoFunciones.get(i)).etiqueta);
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
                if (c instanceof GuardarReturnAddress) continue;
                sb.append("\t").append(c.generarCodigo());
            }
            sb.append("}\n\n");
        }

        // Bloque principal
        sb.append("/* ========== MAIN ========== */\n");
        sb.append("int main() {\n");
        sb.append("\tsetvbuf(stdout, NULL, _IONBF, 0);\n");
        for (Cuarteta c : codigoMain) {
            sb.append("\t").append(c.generarCodigo());
        }
        sb.append("\n\treturn 0;\n");
        sb.append("}\n");

        return sb.toString();
    }

    private void emitirRutinasRuntime(StringBuilder sb) {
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
    }
}
