package cuartetas;

import generador.TraductorRiscV;

public class Condicional3D extends Cuarteta {
    public Operando3D izq;
    public Operando3D der;
    public String operador;
    public String etiqueta;
    public boolean esFlotante;

    public Condicional3D(Operando3D izq, Operando3D der, String operador, String etiqueta) {
        this(izq, der, operador, etiqueta, false);
    }

    public Condicional3D(Operando3D izq, Operando3D der, String operador, String etiqueta, boolean esFlotante) {
        this.izq = izq;
        this.der = der;
        this.operador = operador;
        this.etiqueta = etiqueta;
        this.esFlotante = esFlotante;
    }

    @Override
    public String generarCodigo() {
        return "if (" + izq.obtenerValor() + " " + operador + " " + der.obtenerValor() + ") goto " + etiqueta + ";\n";
    }

    @Override
    public void traducirRiscV(StringBuilder ensamblador, TraductorRiscV traductor) {
        // Usamos registros temporales seguros 't0' y 't1'
        traductor.cargarOperando(izq, "t0");
        traductor.cargarOperando(der, "t1");

        // En RISC-V los saltos condicionales (B-type) solo alcanzan ±4096 bytes (±1024 instrucciones).
        // Para evitar 'Branch target word address beyond 12-bit range' en programas grandes,
        // emitimos un salto corto invertido sobre un salto incondicional 'j' (±1 MB).
        String skipLabel = traductor.siguienteEtiquetaInterna("br_skip");

        if (esFlotante) {
            ensamblador.append("    fmv.w.x f0, t0\n");
            ensamblador.append("    fmv.w.x f1, t1\n");
            String skipBranch = "beqz";
            switch (operador) {
                case "==":
                    ensamblador.append("    feq.s t2, f0, f1\n");
                    break;
                case "!=":
                    ensamblador.append("    feq.s t2, f0, f1\n");
                    skipBranch = "bnez";
                    break;
                case "<":
                    ensamblador.append("    flt.s t2, f0, f1\n");
                    break;
                case "<=":
                    ensamblador.append("    fle.s t2, f0, f1\n");
                    break;
                case ">":
                    ensamblador.append("    flt.s t2, f1, f0\n");
                    break;
                case ">=":
                    ensamblador.append("    fle.s t2, f1, f0\n");
                    break;
                default:
                    ensamblador.append("    feq.s t2, f0, f1\n");
                    break;
            }
            ensamblador.append("    ").append(skipBranch).append(" t2, ").append(skipLabel).append("\n");
            ensamblador.append("    j ").append(etiqueta).append("\n");
            ensamblador.append(skipLabel).append(":\n");
            return;
        }

        // Invertir condición para saltar solo 1 instrucción (siempre dentro de 12 bits)
        String invertedBranch;
        switch (operador) {
            case "==": invertedBranch = "bne"; break;
            case "!=": invertedBranch = "beq"; break;
            case "<":  invertedBranch = "bge"; break;
            case ">":  invertedBranch = "ble"; break;
            case "<=": invertedBranch = "bgt"; break;
            case ">=": invertedBranch = "blt"; break;
            default:   invertedBranch = "bne"; break;
        }

        ensamblador.append("    ").append(invertedBranch).append(" t0, t1, ").append(skipLabel).append("\n");
        ensamblador.append("    j ").append(etiqueta).append("\n");
        ensamblador.append(skipLabel).append(":\n");
    }
}