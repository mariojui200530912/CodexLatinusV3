package cuartetas;

import generador.TraductorRiscV;

public class Concat3D extends Cuarteta {
    public Operando3D destino;
    public Operando3D izq;
    public Operando3D der;
    public String tipoIzq; // CADENA, ENTERO, DECIMAL, CARACTER, BOOLEANO
    public String tipoDer;

    public Concat3D(Operando3D destino, Operando3D izq, Operando3D der) {
        this(destino, izq, der, "CADENA", "CADENA");
    }

    public Concat3D(Operando3D destino, Operando3D izq, Operando3D der, String tipoIzq, String tipoDer) {
        this.destino = destino;
        this.izq = izq;
        this.der = der;
        this.tipoIzq = (tipoIzq != null) ? tipoIzq : "CADENA";
        this.tipoDer = (tipoDer != null) ? tipoDer : "CADENA";
    }

    @Override
    public String generarCodigo() {
        return "{ int __c = H; "
                + bloqueAppendC(tipoIzq, izq.obtenerValor()) + " "
                + bloqueAppendC(tipoDer, der.obtenerValor()) + " "
                + "Heap[H++] = -1; "
                + destino.obtenerValor() + " = (float)__c; }\n";
    }

    private String bloqueAppendC(String tipo, String val) {
        switch (tipo) {
            case "ENTERO":
                return "{ char __b[32]; int __i, __n = sprintf(__b, \"%d\", (int)" + val
                        + "); for (__i = 0; __i < __n; __i++) Heap[H++] = (float)(unsigned char)__b[__i]; }";
            case "DECIMAL":
                return "{ char __b[64]; int __i, __n = sprintf(__b, \"%.2f\", (float)" + val
                        + "); for (__i = 0; __i < __n; __i++) Heap[H++] = (float)(unsigned char)__b[__i]; }";
            case "CARACTER":
                return "Heap[H++] = (float)(int)" + val + ";";
            case "BOOLEANO":
                return "{ const char* __s = ((int)" + val
                        + ") ? \"true\" : \"false\"; int __i; for (__i = 0; __s[__i] != '\\0'; __i++) Heap[H++] = (float)(unsigned char)__s[__i]; }";
            default:
                return "{ int __idx = (int)" + val
                        + "; while ((int)Heap[__idx] != -1) { Heap[H++] = Heap[__idx++]; } }";
        }
    }

    private String rutinaRiscV(String tipo) {
        switch (tipo) {
            case "ENTERO":   return "__rt_append_int";
            case "DECIMAL":  return "__rt_append_float";
            case "CARACTER": return "__rt_append_char";
            case "BOOLEANO": return "__rt_append_bool";
            default:         return "__rt_append_str";
        }
    }

    @Override
    public void traducirRiscV(StringBuilder text, TraductorRiscV traductor) {
        // Guardar la posición inicial de H en el destino antes de avanzar H
        text.append("  la t0, H\n");
        text.append("  lw t0, 0(t0)\n");
        traductor.guardarEnDestino(destino, "t0");

        // Anexar operando izquierdo
        traductor.cargarOperando(izq, "a0");
        text.append("  jal ").append(rutinaRiscV(tipoIzq)).append("\n");

        // Anexar operando derecho
        traductor.cargarOperando(der, "a0");
        text.append("  jal ").append(rutinaRiscV(tipoDer)).append("\n");

        // Escribir el terminador -1 en Heap[H++]
        text.append("  li a0, -1\n");
        text.append("  jal __rt_append_char\n");
    }
}