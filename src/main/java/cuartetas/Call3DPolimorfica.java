package cuartetas;

import generador.TraductorRiscV;
import java.util.List;

public class Call3DPolimorfica extends Cuarteta {
    public String nombreMetodoGenerico;
    public Operando3D idClaseRuntime;
    public List<String> vTableFirmas;
    public List<String> vTableEtiquetas;
    public List<String> clasesRuntime;

    private static int contadorLlamadasPolimorficas = 0;

    public Call3DPolimorfica(String nombreMetodoGenerico, Operando3D idClaseRuntime, List<String> vTableFirmas, List<String> vTableEtiquetas) {
        this(nombreMetodoGenerico, idClaseRuntime, vTableFirmas, vTableEtiquetas, null);
    }

    public Call3DPolimorfica(String nombreMetodoGenerico, Operando3D idClaseRuntime, List<String> vTableFirmas, List<String> vTableEtiquetas, List<String> clasesRuntime) {
        this.nombreMetodoGenerico = nombreMetodoGenerico;
        this.idClaseRuntime = idClaseRuntime;
        this.vTableFirmas = vTableFirmas;
        this.vTableEtiquetas = vTableEtiquetas;
        this.clasesRuntime = clasesRuntime;
    }

    @Override
    public String generarCodigo() {
        StringBuilder sb = new StringBuilder();
        boolean primero = true;
        for (int i = 0; i < vTableFirmas.size(); i++) {
            if (vTableFirmas.get(i).equals(nombreMetodoGenerico)) {
                String etiquetaMetodo = vTableEtiquetas.get(i);
                String nombreClase = (clasesRuntime != null && i < clasesRuntime.size())
                        ? clasesRuntime.get(i)
                        : etiquetaMetodo.split("_")[0];
                int hashEsperado = Math.abs(nombreClase.hashCode() % 99999);

                sb.append(primero ? "if (" : " else if (")
                        .append("(int)").append(idClaseRuntime.obtenerValor())
                        .append(" == ").append(hashEsperado)
                        .append(") { fn_").append(etiquetaMetodo).append("(); }");
                primero = false;
            }
        }
        if (primero) {
            return "/* CallPolimorfica sin candidatos: " + nombreMetodoGenerico + " */\n";
        }
        sb.append("\n");
        return sb.toString();
    }

    @Override
    public void traducirRiscV(StringBuilder text, TraductorRiscV traductor) {
        int idLlamada = contadorLlamadasPolimorficas++;
        String etiquetaFinLlamada = "fin_polimorfica_" + idLlamada;

        traductor.cargarOperando(idClaseRuntime, "t4");

        for (int i = 0; i < vTableFirmas.size(); i++) {
            if (vTableFirmas.get(i).equals(nombreMetodoGenerico)) {
                String etiquetaMetodo = vTableEtiquetas.get(i);
                String nombreClase = (clasesRuntime != null && i < clasesRuntime.size())
                        ? clasesRuntime.get(i)
                        : etiquetaMetodo.split("_")[0];
                int hashEsperado = Math.abs(nombreClase.hashCode() % 99999);

                text.append("  li t5, ").append(hashEsperado).append("\n");
                text.append("  beq t4, t5, hacer_llamada_").append(idLlamada).append("_").append(i).append("\n");
            }
        }

        text.append("  j ").append(etiquetaFinLlamada).append("\n");

        for (int i = 0; i < vTableFirmas.size(); i++) {
            if (vTableFirmas.get(i).equals(nombreMetodoGenerico)) {
                text.append("hacer_llamada_").append(idLlamada).append("_").append(i).append(":\n");
                text.append("  jal ").append(vTableEtiquetas.get(i)).append("\n");
                text.append("  j ").append(etiquetaFinLlamada).append("\n");
            }
        }

        text.append(etiquetaFinLlamada).append(":\n");
    }
}