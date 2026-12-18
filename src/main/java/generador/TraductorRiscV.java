package generador;

import cuartetas.AccesoTemporal;
import cuartetas.Concat3D;
import cuartetas.Cuarteta;
import cuartetas.DefinicionEtiqueta3D;
import cuartetas.Literal3D;
import cuartetas.Operando3D;
import cuartetas.PunteroGlobal3D;
import java.util.List;

public class TraductorRiscV {
    private StringBuilder data;
    private StringBuilder text;
    private int cantidadTemporales;
    private int contadorEtiquetasInternas = 0;

    public TraductorRiscV(int cantidadTemporales) {
        this.cantidadTemporales = cantidadTemporales;
        this.data = new StringBuilder();
        this.text = new StringBuilder();
    }

    public String siguienteEtiquetaInterna(String prefijo) {
        return "__" + prefijo + "_" + (contadorEtiquetasInternas++);
    }

    public String traducir(List<Cuarteta> codigoC3D) {
        boolean tieneInicioMain = false;
        boolean usaConcat = false;
        boolean usaReadChar = false;
        boolean usaReadStr = false;
        for (Cuarteta c : codigoC3D) {
            if (c instanceof DefinicionEtiqueta3D && "inicio_main".equals(((DefinicionEtiqueta3D) c).etiqueta)) {
                tieneInicioMain = true;
            } else if (c instanceof Concat3D) {
                usaConcat = true;
            } else if (c instanceof cuartetas.Read3D) {
                String fmt = ((cuartetas.Read3D) c).formato;
                if ("c".equals(fmt)) usaReadChar = true;
                else if ("s".equals(fmt)) usaReadStr = true;
            }
        }

        // Sección de Datos (.data)
        data.append(".data\n");
        data.append("Heap: .space 65536\n");  // 16384 elementos * 4 bytes
        data.append("Stack: .space 65536\n");
        data.append("P: .word 0\n");
        data.append("H: .word 0\n");
        int espacioTemporales = Math.max(cantidadTemporales * 4 + 1024, 65536);
        data.append("Temporales: .space ").append(espacioTemporales).append("\n");

        // Los strings y arreglos de bytes van al final
        data.append("salto_linea: .asciz \"\\n\"\n");
        if (usaReadStr) {
            data.append("__read_buf: .space 256\n");
        }

        // Sección de Código (.text)
        text.append(".text\n.globl main\nmain:\n");
        if (tieneInicioMain) {
            text.append("  j inicio_main\n");
        }

        for (Cuarteta c : codigoC3D) {
            // Imprimimos la instrucción original en C3D como comentario de referencia en el ensamblador
            text.append("  # ").append(c.generarCodigo().trim()).append("\n");

            c.traducirRiscV(text, this);
        }

        // Finalizar ejecución (Syscall 10)
        text.append("\n  li a7, 10\n  ecall\n");

        if (usaConcat) {
            emitirRutinasConcat();
        }
        if (usaReadChar) {
            emitirRutinaReadChar();
        }
        if (usaReadStr) {
            emitirRutinaReadStr();
        }

        return data.toString() + "\n" + text.toString();
    }

    // --- METODOS AUXILIARES ---

    public void cargarOperando(Operando3D op, String registroDestino) {
        String val = op.obtenerValor();
        if (op instanceof Literal3D) {
            if (esLiteralFlotante(val)) {
                int bits = Float.floatToRawIntBits(Float.parseFloat(val));
                text.append("  li ").append(registroDestino).append(", ")
                        .append(String.format("0x%08X", bits))
                        .append("  # float ").append(val).append("\n");
            } else {
                text.append("  li ").append(registroDestino).append(", ").append(val).append("\n");
            }
        } else if (op instanceof PunteroGlobal3D) {
            text.append("  la t3, ").append(val).append("\n");
            text.append("  lw ").append(registroDestino).append(", 0(t3)\n");
        } else if (op instanceof AccesoTemporal) {
            int indice = Integer.parseInt(val.substring(1)); // Extrae el número de 't1'
            int offset = indice * 4;
            text.append("  la t3, Temporales\n");
            if (offset <= 2047) {
                text.append("  lw ").append(registroDestino).append(", ").append(offset).append("(t3)\n");
            } else {
                text.append("  li s11, ").append(offset).append("\n");
                text.append("  add t3, t3, s11\n");
                text.append("  lw ").append(registroDestino).append(", 0(t3)\n");
            }
        }
    }

    public void guardarEnDestino(Operando3D op, String registroOrigen) {
        String val = op.obtenerValor();
        if (op instanceof PunteroGlobal3D) {
            text.append("  la t3, ").append(val).append("\n");
            text.append("  sw ").append(registroOrigen).append(", 0(t3)\n");
        } else if (op instanceof AccesoTemporal) {
            int indice = Integer.parseInt(val.substring(1));
            int offset = indice * 4;
            text.append("  la t3, Temporales\n");
            if (offset <= 2047) {
                text.append("  sw ").append(registroOrigen).append(", ").append(offset).append("(t3)\n");
            } else {
                text.append("  li s11, ").append(offset).append("\n");
                text.append("  add t3, t3, s11\n");
                text.append("  sw ").append(registroOrigen).append(", 0(t3)\n");
            }
        }
    }

    private boolean esLiteralFlotante(String val) {
        return val != null && (val.contains(".") || val.contains("e") || val.contains("E"));
    }

    private void emitirRutinasConcat() {
        // __rt_append_char: a0 = ASCII -> Heap[H++] = a0
        text.append("\n__rt_append_char:\n");
        text.append("  la t5, H\n");
        text.append("  lw t4, 0(t5)\n");
        text.append("  slli t6, t4, 2\n");
        text.append("  la t3, Heap\n");
        text.append("  add t3, t3, t6\n");
        text.append("  sw a0, 0(t3)\n");
        text.append("  addi t4, t4, 1\n");
        text.append("  sw t4, 0(t5)\n");
        text.append("  ret\n");

        // __rt_append_str: a0 = índice en Heap de cadena terminada en -1
        text.append("\n__rt_append_str:\n");
        text.append("  mv t1, a0\n");
        text.append("__rt_append_str_loop:\n");
        text.append("  slli t2, t1, 2\n");
        text.append("  la t3, Heap\n");
        text.append("  add t3, t3, t2\n");
        text.append("  lw t2, 0(t3)\n");
        text.append("  li t4, -1\n");
        text.append("  beq t2, t4, __rt_append_str_end\n");
        text.append("  la t5, H\n");
        text.append("  lw t4, 0(t5)\n");
        text.append("  slli t6, t4, 2\n");
        text.append("  la t3, Heap\n");
        text.append("  add t3, t3, t6\n");
        text.append("  sw t2, 0(t3)\n");
        text.append("  addi t4, t4, 1\n");
        text.append("  sw t4, 0(t5)\n");
        text.append("  addi t1, t1, 1\n");
        text.append("  j __rt_append_str_loop\n");
        text.append("__rt_append_str_end:\n");
        text.append("  ret\n");

        // __rt_append_int: a0 = entero con signo -> dígitos ASCII en Heap[H++]
        text.append("\n__rt_append_int:\n");
        text.append("  mv t1, a0\n");
        text.append("  li t2, 0\n"); // contador de dígitos apilados
        text.append("  bgez t1, __rt_int_pos\n");
        text.append("  li t0, 45\n"); // '-'
        text.append("  la t5, H\n  lw t4, 0(t5)\n  slli t6, t4, 2\n  la t3, Heap\n  add t3, t3, t6\n  sw t0, 0(t3)\n  addi t4, t4, 1\n  sw t4, 0(t5)\n");
        text.append("  sub t1, zero, t1\n");
        text.append("__rt_int_pos:\n");
        text.append("  bnez t1, __rt_int_extract\n");
        text.append("  li t0, 48\n"); // '0'
        text.append("  la t5, H\n  lw t4, 0(t5)\n  slli t6, t4, 2\n  la t3, Heap\n  add t3, t3, t6\n  sw t0, 0(t3)\n  addi t4, t4, 1\n  sw t4, 0(t5)\n");
        text.append("  ret\n");
        text.append("__rt_int_extract:\n");
        text.append("  li t4, 10\n");
        text.append("__rt_int_div_loop:\n");
        text.append("  beqz t1, __rt_int_write_loop\n");
        text.append("  rem t0, t1, t4\n");
        text.append("  addi t0, t0, 48\n");
        text.append("  addi sp, sp, -4\n");
        text.append("  sw t0, 0(sp)\n");
        text.append("  addi t2, t2, 1\n");
        text.append("  div t1, t1, t4\n");
        text.append("  j __rt_int_div_loop\n");
        text.append("__rt_int_write_loop:\n");
        text.append("  beqz t2, __rt_int_done\n");
        text.append("  lw t0, 0(sp)\n");
        text.append("  addi sp, sp, 4\n");
        text.append("  addi t2, t2, -1\n");
        text.append("  la t5, H\n  lw t4, 0(t5)\n  slli t6, t4, 2\n  la t3, Heap\n  add t3, t3, t6\n  sw t0, 0(t3)\n  addi t4, t4, 1\n  sw t4, 0(t5)\n");
        text.append("  j __rt_int_write_loop\n");
        text.append("__rt_int_done:\n");
        text.append("  ret\n");

        // __rt_append_bool: a0 = 0/1 -> "false"/"true" en Heap[H++]
        text.append("\n__rt_append_bool:\n");
        text.append("  beqz a0, __rt_bool_false\n");
        for (char c : new char[]{'t', 'r', 'u', 'e'}) {
            text.append("  li t0, ").append((int) c).append("\n");
            text.append("  la t5, H\n  lw t4, 0(t5)\n  slli t6, t4, 2\n  la t3, Heap\n  add t3, t3, t6\n  sw t0, 0(t3)\n  addi t4, t4, 1\n  sw t4, 0(t5)\n");
        }
        text.append("  ret\n");
        text.append("__rt_bool_false:\n");
        for (char c : new char[]{'f', 'a', 'l', 's', 'e'}) {
            text.append("  li t0, ").append((int) c).append("\n");
            text.append("  la t5, H\n  lw t4, 0(t5)\n  slli t6, t4, 2\n  la t3, Heap\n  add t3, t3, t6\n  sw t0, 0(t3)\n  addi t4, t4, 1\n  sw t4, 0(t5)\n");
        }
        text.append("  ret\n");

        // __rt_append_float: a0 = bits IEEE-754 -> parte entera (truncada) + '.' + 2 decimales
        text.append("\n__rt_append_float:\n");
        text.append("  addi sp, sp, -8\n");
        text.append("  sw ra, 0(sp)\n");
        text.append("  fmv.w.x f0, a0\n");
        text.append("  fcvt.w.s a0, f0, rtz\n");
        text.append("  sw a0, 4(sp)\n");
        text.append("  jal __rt_append_int\n");
        text.append("  li a0, 46\n"); // '.'
        text.append("  jal __rt_append_char\n");
        text.append("  lw t0, 4(sp)\n");
        text.append("  fcvt.s.w f1, t0\n");
        text.append("  fsub.s f0, f0, f1\n");
        text.append("  li t0, 100\n");
        text.append("  fcvt.s.w f1, t0\n");
        text.append("  fmul.s f0, f0, f1\n");
        text.append("  fcvt.w.s a0, f0, rtz\n");
        text.append("  bgez a0, __rt_float_frac_pos\n");
        text.append("  sub a0, zero, a0\n");
        text.append("__rt_float_frac_pos:\n");
        text.append("  li t0, 10\n");
        text.append("  bge a0, t0, __rt_float_write_frac\n");
        text.append("  mv s10, a0\n");
        text.append("  li a0, 48\n"); // '0' leading para centésimas < 10
        text.append("  jal __rt_append_char\n");
        text.append("  mv a0, s10\n");
        text.append("__rt_float_write_frac:\n");
        text.append("  jal __rt_append_int\n");
        text.append("  lw ra, 0(sp)\n");
        text.append("  addi sp, sp, 8\n");
        text.append("  ret\n");
    }

    private void emitirRutinaReadChar() {
        // Lee el primer carácter visible saltando '\n' (10) y '\r' (13)
        text.append("\n__rt_read_char:\n");
        text.append("  li a7, 12\n");
        text.append("  ecall\n");
        text.append("  li t0, 10\n");
        text.append("  beq a0, t0, __rt_read_char\n");
        text.append("  li t0, 13\n");
        text.append("  beq a0, t0, __rt_read_char\n");
        text.append("  ret\n");
    }

    private void emitirRutinaReadStr() {
        // Syscall 8 lee cadena en __read_buf; la copia al Heap terminada en -1 y retorna índice inicial en a0
        text.append("\n__rt_read_str:\n");
        text.append("  la a0, __read_buf\n");
        text.append("  li a1, 255\n");
        text.append("  li a7, 8\n");
        text.append("  ecall\n");
        text.append("  la t5, H\n");
        text.append("  lw t0, 0(t5)\n"); // índice de inicio en Heap
        text.append("  la t1, __read_buf\n");
        text.append("__rt_read_str_loop:\n");
        text.append("  lbu t2, 0(t1)\n");
        text.append("  beqz t2, __rt_read_str_end\n");
        text.append("  li t4, 10\n");
        text.append("  beq t2, t4, __rt_read_str_end\n");
        text.append("  li t4, 13\n");
        text.append("  beq t2, t4, __rt_read_str_end\n");
        text.append("  lw t4, 0(t5)\n");
        text.append("  slli t6, t4, 2\n");
        text.append("  la t3, Heap\n");
        text.append("  add t3, t3, t6\n");
        text.append("  sw t2, 0(t3)\n");
        text.append("  addi t4, t4, 1\n");
        text.append("  sw t4, 0(t5)\n");
        text.append("  addi t1, t1, 1\n");
        text.append("  j __rt_read_str_loop\n");
        text.append("__rt_read_str_end:\n");
        text.append("  lw t4, 0(t5)\n");
        text.append("  slli t6, t4, 2\n");
        text.append("  la t3, Heap\n");
        text.append("  add t3, t3, t6\n");
        text.append("  li t2, -1\n");
        text.append("  sw t2, 0(t3)\n");
        text.append("  addi t4, t4, 1\n");
        text.append("  sw t4, 0(t5)\n");
        text.append("  mv a0, t0\n");
        text.append("  ret\n");
    }
}