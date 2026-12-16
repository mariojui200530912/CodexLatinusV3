package cuartetas;

import generador.TraductorRiscV;

public class OperacionBinaria3D extends Cuarteta {
    public Operando3D destino;
    public Operando3D izq;
    public String operador;
    public Operando3D der;
    public boolean esFlotante;

    public OperacionBinaria3D(Operando3D destino, Operando3D izq, String operador, Operando3D der) {
        this(destino, izq, operador, der, false);
    }

    public OperacionBinaria3D(Operando3D destino, Operando3D izq, String operador, Operando3D der, boolean esFlotante) {
        this.destino = destino;
        this.izq = izq;
        this.operador = operador;
        this.der = der;
        this.esFlotante = esFlotante;
    }

    @Override
    public String generarCodigo() {
        if ("%".equals(operador)) {
            return destino.obtenerValor() + " = (float)((int)" + izq.obtenerValor() + " % (int)" + der.obtenerValor() + ");\n";
        }
        if ("/".equals(operador) && !esFlotante) {
            return destino.obtenerValor() + " = (float)((int)" + izq.obtenerValor() + " / (int)" + der.obtenerValor() + ");\n";
        }
        return destino.obtenerValor() + " = " + izq.obtenerValor() + " " + operador + " " + der.obtenerValor() + ";\n";
    }

    @Override
    public void traducirRiscV(StringBuilder text, TraductorRiscV traductor) {
        traductor.cargarOperando(izq, "t0");
        traductor.cargarOperando(der, "t1");

        if (esFlotante) {
            text.append("  fmv.w.x f0, t0\n");
            text.append("  fmv.w.x f1, t1\n");
            switch (operador) {
                case "+":
                    text.append("  fadd.s f2, f0, f1\n  fmv.x.w t2, f2\n");
                    break;
                case "-":
                    text.append("  fsub.s f2, f0, f1\n  fmv.x.w t2, f2\n");
                    break;
                case "*":
                    text.append("  fmul.s f2, f0, f1\n  fmv.x.w t2, f2\n");
                    break;
                case "/":
                    text.append("  fdiv.s f2, f0, f1\n  fmv.x.w t2, f2\n");
                    break;
                case ">":
                    text.append("  flt.s t2, f1, f0\n");
                    break;
                case "<":
                    text.append("  flt.s t2, f0, f1\n");
                    break;
                case ">=":
                    text.append("  fle.s t2, f1, f0\n");
                    break;
                case "<=":
                    text.append("  fle.s t2, f0, f1\n");
                    break;
                case "==":
                    text.append("  feq.s t2, f0, f1\n");
                    break;
                case "!=":
                    text.append("  feq.s t2, f0, f1\n  xori t2, t2, 1\n");
                    break;
                default:
                    text.append("  fadd.s f2, f0, f1\n  fmv.x.w t2, f2\n");
                    break;
            }
            traductor.guardarEnDestino(destino, "t2");
            return;
        }

        switch (operador) {
            case "+": text.append("  add t2, t0, t1\n"); break;
            case "-": text.append("  sub t2, t0, t1\n"); break;
            case "*": text.append("  mul t2, t0, t1\n"); break;
            case "/": text.append("  div t2, t0, t1\n"); break;
            case "%": text.append("  rem t2, t0, t1\n"); break;
            case ">": text.append("  slt t2, t1, t0\n"); break;
            case "<": text.append("  slt t2, t0, t1\n"); break;
            case ">=": text.append("  slt t2, t0, t1\n  xori t2, t2, 1\n"); break;
            case "<=": text.append("  slt t2, t1, t0\n  xori t2, t2, 1\n"); break;
            case "==":
                text.append("  sub t2, t0, t1\n  seqz t2, t2\n");
                break;
            case "!=":
                text.append("  sub t2, t0, t1\n  snez t2, t2\n");
                break;
        }
        traductor.guardarEnDestino(destino, "t2");
    }
}