package cuartetas;

public class Read3D extends Cuarteta {
    public Operando3D destino;
    public String formato; // "i" (entero), "f" (decimal), "c" (caracter), "s" (cadena)

    public Read3D(Operando3D destino) {
        this(destino, "i");
    }

    public Read3D(Operando3D destino, String formato) {
        this.destino = destino;
        this.formato = (formato != null) ? formato : "i";
    }

    @Override
    public String generarCodigo() {
        String dest = destino.obtenerValor();
        switch (formato) {
            case "f":
                return "{ float __in = 0.0f; scanf(\"%f\", &__in); " + dest + " = __in; }\n";
            case "c":
                return "{ char __in = 0; scanf(\" %c\", &__in); " + dest + " = (float)(unsigned char)__in; }\n";
            case "s":
                return "{ char __buf[256]; int __i, __start = H; if (scanf(\" %255[^\\r\\n]\", __buf) == 1) { for (__i = 0; __buf[__i] != '\\0'; __i++) Heap[H++] = (float)(unsigned char)__buf[__i]; } Heap[H++] = -1; " + dest + " = (float)__start; }\n";
            case "i":
            default:
                return "{ int __in = 0; scanf(\"%d\", &__in); " + dest + " = (float)__in; }\n";
        }
    }

    @Override
    public void traducirRiscV(StringBuilder text, generador.TraductorRiscV traductor) {
        switch (formato) {
            case "f":
                text.append("  li a7, 6\n  ecall\n  fmv.x.w a0, fa0\n");
                traductor.guardarEnDestino(destino, "a0");
                break;
            case "c":
                text.append("  jal __rt_read_char\n");
                traductor.guardarEnDestino(destino, "a0");
                break;
            case "s":
                text.append("  jal __rt_read_str\n");
                traductor.guardarEnDestino(destino, "a0");
                break;
            case "i":
            default:
                text.append("  li a7, 5\n  ecall\n");
                traductor.guardarEnDestino(destino, "a0");
                break;
        }
    }
}