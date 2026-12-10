package ast.expresiones;

import ast.Expresion;
import ast.ResultadoC3D;
import cuartetas.*;
import errores.GestorErrores;
import errores.TipoError;
import generador.GeneradorC3D;
import semantico.Simbolo;
import semantico.TablaSimbolos;
import semantico.TipoDato;
import semantico.ValidadorTipos;

import java.util.ArrayList;
import java.util.List;

public class InstanciaEstructura extends Expresion {
    public String nombreEstructura;
    public List<Expresion> valores;

    public InstanciaEstructura(List<Expresion> valores, int linea, int columna) {
        this(null, valores, linea, columna);
    }

    public InstanciaEstructura(String nombreEstructura, List<Expresion> valores, int linea, int columna) {
        super(linea, columna);
        this.nombreEstructura = nombreEstructura;
        this.valores = valores != null ? valores : new ArrayList<>();
    }

    @Override
    public Object generar(TablaSimbolos entorno) {
        if (nombreEstructura == null || nombreEstructura.isEmpty()) {
            return new ArregloLiteral(valores, linea, columna).generar(entorno);
        }

        GeneradorC3D gen = GeneradorC3D.getInstancia();
        Simbolo simClase = entorno.buscarClase(nombreEstructura);

        if (simClase == null) {
            GestorErrores.getInstancia().agregarError(
                    TipoError.SEMANTICO,
                    "No se puede instanciar la estructura '" + nombreEstructura + "' porque no está definida.",
                    linea, columna
            );
            return new ResultadoC3D(null, TipoDato.ERROR);
        }

        List<Simbolo> atributos = new ArrayList<>();
        for (Simbolo s : simClase.parametros) {
            if ("Atributo".equals(s.categoria)) {
                atributos.add(s);
            }
        }

        if (valores.size() > atributos.size()) {
            GestorErrores.getInstancia().agregarError(
                    TipoError.SEMANTICO,
                    "La estructura '" + nombreEstructura + "' tiene " + atributos.size()
                            + " atributos, pero se enviaron " + valores.size() + " valores.",
                    linea, columna
            );
            return new ResultadoC3D(null, TipoDato.ERROR);
        }

        // Evaluar primero todas las expresiones para evitar que cadenas/arreglos/estructuras
        // anidadas corrompan el bloque contiguo del Heap
        List<ResultadoC3D> resValores = new ArrayList<>();
        for (int i = 0; i < valores.size(); i++) {
            Expresion exprValor = valores.get(i);
            Simbolo attr = atributos.get(i);
            TipoDato tipoAttr = ValidadorTipos.parsearTipo(attr.tipo);
            boolean attrEsArreglo = attr.dimensionesArreglo != null && !attr.dimensionesArreglo.isEmpty();

            if (exprValor instanceof InstanciaEstructura) {
                InstanciaEstructura subInst = (InstanciaEstructura) exprValor;
                if (attrEsArreglo) {
                    exprValor = new ArregloLiteral(subInst.valores, subInst.linea, subInst.columna);
                } else if (tipoAttr == TipoDato.OBJETO) {
                    subInst.nombreEstructura = attr.tipo;
                }
            }

            ResultadoC3D resVal = (ResultadoC3D) exprValor.generar(entorno);
            if (resVal == null || resVal.tipo == TipoDato.ERROR) {
                return new ResultadoC3D(null, TipoDato.ERROR);
            }

            boolean compatible;
            if (attrEsArreglo) {
                compatible = (resVal.tipo == TipoDato.NULO)
                        || (resVal.esArreglo && ValidadorTipos.validarAsignacion(tipoAttr, resVal.tipo));
            } else if (resVal.esArreglo) {
                compatible = false;
            } else {
                compatible = ValidadorTipos.validarAsignacion(tipoAttr, resVal.tipo);
            }

            if (!compatible) {
                GestorErrores.getInstancia().agregarError(
                        TipoError.SEMANTICO,
                        "Incompatibilidad de tipos en el atributo '" + attr.id + "' de la estructura '"
                                + nombreEstructura + "': se esperaba '" + attr.tipo + (attrEsArreglo ? "[]" : "")
                                + "' pero se recibió '" + resVal.tipo + (resVal.esArreglo ? "[]" : "") + "'.",
                        linea, columna
                );
                return new ResultadoC3D(null, TipoDato.ERROR);
            }

            resValores.add(resVal);
        }

        // Reservar bloque contiguo en el Heap: slot 0 = ID runtime, slots 1..N = atributos
        AccesoTemporal t_ref = new AccesoTemporal(gen.generarTemporal());
        gen.agregarCuarteta(new Asignacion3D(t_ref, new PunteroGlobal3D("H")));

        int idClaseRuntime = Math.abs(nombreEstructura.hashCode() % 99999);
        gen.agregarCuarteta(new SetHeap3D(t_ref, new Literal3D(String.valueOf(idClaseRuntime))));

        gen.agregarCuarteta(new OperacionBinaria3D(
                new PunteroGlobal3D("H"),
                new PunteroGlobal3D("H"),
                "+",
                new Literal3D(String.valueOf(simClase.tamano))
        ));

        for (int i = 0; i < atributos.size(); i++) {
            Simbolo attr = atributos.get(i);
            AccesoTemporal t_posAttr = new AccesoTemporal(gen.generarTemporal());
            gen.agregarCuarteta(new OperacionBinaria3D(
                    t_posAttr, t_ref, "+", new Literal3D(String.valueOf(attr.direccionMemoria))
            ));

            Operando3D valorEscribir = (i < resValores.size()) ? resValores.get(i).valorC3D : new Literal3D("0");
            gen.agregarCuarteta(new SetHeap3D(t_posAttr, valorEscribir));
        }

        ResultadoC3D res = new ResultadoC3D(t_ref, TipoDato.OBJETO);
        res.tipoStringOriginal = nombreEstructura;
        return res;
    }
}
