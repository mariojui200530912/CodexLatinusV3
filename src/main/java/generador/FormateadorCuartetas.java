package generador;

import cuartetas.*;

import java.util.ArrayList;
import java.util.List;

public class FormateadorCuartetas {

    /**
     * Convierte una lista de cuartetas en filas tabulares:
     * [0] = #, [1] = Operador, [2] = Arg1, [3] = Arg2, [4] = Resultado, [5] = C3D
     */
    public static List<String[]> aTabla(List<Cuarteta> cuartetas) {
        List<String[]> filas = new ArrayList<>();
        if (cuartetas == null) return filas;

        for (int i = 0; i < cuartetas.size(); i++) {
            Cuarteta c = cuartetas.get(i);
            String[] tupla = extraerTupla(c);
            String codigo = c.generarCodigo().trim();
            filas.add(new String[]{
                    String.valueOf(i + 1),
                    tupla[0],
                    tupla[1],
                    tupla[2],
                    tupla[3],
                    codigo
            });
        }
        return filas;
    }

    /**
     * Extrae la cuádrupla formal: { Operador, Arg1, Arg2, Resultado }
     */
    public static String[] extraerTupla(Cuarteta c) {
        if (c instanceof OperacionBinaria3D) {
            OperacionBinaria3D op = (OperacionBinaria3D) c;
            String simboloOp = op.esFlotante ? (op.operador + " (float)") : op.operador;
            return new String[]{simboloOp, op.izq.obtenerValor(), op.der.obtenerValor(), op.destino.obtenerValor()};
        }
        if (c instanceof Asignacion3D) {
            Asignacion3D a = (Asignacion3D) c;
            return new String[]{"=", a.origen.obtenerValor(), "-", a.destino.obtenerValor()};
        }
        if (c instanceof Condicional3D) {
            Condicional3D cond = (Condicional3D) c;
            String simbolo = cond.esFlotante ? ("if " + cond.operador + " (float)") : ("if " + cond.operador);
            return new String[]{simbolo, cond.izq.obtenerValor(), cond.der.obtenerValor(), cond.etiqueta};
        }
        if (c instanceof Goto3D) {
            return new String[]{"goto", "-", "-", ((Goto3D) c).etiqueta};
        }
        if (c instanceof SaltoIncondicional3D) {
            return new String[]{"goto", "-", "-", ((SaltoIncondicional3D) c).etiqueta};
        }
        if (c instanceof DefinicionEtiqueta3D) {
            return new String[]{"label", "-", "-", ((DefinicionEtiqueta3D) c).etiqueta};
        }
        if (c instanceof GetStack3D) {
            GetStack3D gs = (GetStack3D) c;
            return new String[]{"get_stack", "Stack", gs.posicion.obtenerValor(), gs.destino.obtenerValor()};
        }
        if (c instanceof SetStack3D) {
            SetStack3D ss = (SetStack3D) c;
            return new String[]{"set_stack", ss.posicion.obtenerValor(), ss.valor.obtenerValor(), "Stack"};
        }
        if (c instanceof GetHeap3D) {
            GetHeap3D gh = (GetHeap3D) c;
            return new String[]{"get_heap", "Heap", gh.indice.obtenerValor(), gh.destino.obtenerValor()};
        }
        if (c instanceof SetHeap3D) {
            SetHeap3D sh = (SetHeap3D) c;
            return new String[]{"set_heap", sh.indice.obtenerValor(), sh.valor.obtenerValor(), "Heap"};
        }
        if (c instanceof Call3D) {
            return new String[]{"call", ((Call3D) c).nombreFuncion, "-", "-"};
        }
        if (c instanceof Call3DPolimorfica) {
            Call3DPolimorfica cp = (Call3DPolimorfica) c;
            return new String[]{"vcall", cp.nombreMetodoGenerico, cp.idClaseRuntime.obtenerValor(), "-"};
        }
        if (c instanceof GuardarReturnAddress) {
            return new String[]{"push_ra", "ra", "-", "sp"};
        }
        if (c instanceof Return3D) {
            return new String[]{"return", "-", "-", "-"};
        }
        if (c instanceof Print3D) {
            Print3D p = (Print3D) c;
            return new String[]{"print_" + p.formato, p.valor.obtenerValor(), "-", "-"};
        }
        if (c instanceof Read3D) {
            Read3D r = (Read3D) c;
            return new String[]{"read_" + r.formato, "-", "-", r.destino.obtenerValor()};
        }
        if (c instanceof Casteo3D) {
            Casteo3D cast = (Casteo3D) c;
            return new String[]{"cast_" + cast.tipoDestino, cast.origen.obtenerValor(), "-", cast.destino.obtenerValor()};
        }
        if (c instanceof Concat3D) {
            Concat3D cc = (Concat3D) c;
            return new String[]{"concat", cc.izq.obtenerValor(), cc.der.obtenerValor(), cc.destino.obtenerValor()};
        }
        return new String[]{c.getClass().getSimpleName(), "-", "-", "-"};
    }

    /**
     * Formatea todas las cuartetas como tabla de texto alineada (para exportar a salida_cuartetas.txt).
     */
    public static String obtenerTextoCuartetas(List<Cuarteta> cuartetas) {
        List<String[]> filas = aTabla(cuartetas);
        StringBuilder sb = new StringBuilder();
        String sep = "+------+------------------+----------------+----------------+------------------+------------------------------------------+\n";
        sb.append(sep);
        sb.append(String.format("| %-4s | %-16s | %-14s | %-14s | %-16s | %-40s |\n",
                "#", "Operador", "Arg 1", "Arg 2", "Resultado", "Código C3D"));
        sb.append(sep);
        for (String[] f : filas) {
            sb.append(String.format("| %-4s | %-16s | %-14s | %-14s | %-16s | %-40s |\n",
                    f[0], truncar(f[1], 16), truncar(f[2], 14), truncar(f[3], 14), truncar(f[4], 16), truncar(f[5], 40)));
        }
        sb.append(sep);
        return sb.toString();
    }

    private static String truncar(String s, int max) {
        if (s == null) return "";
        return s.length() <= max ? s : s.substring(0, max - 3) + "...";
    }
}
