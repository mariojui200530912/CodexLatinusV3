package ast.expresiones;

import ast.Expresion;
import ast.ResultadoC3D;
import cuartetas.AccesoTemporal;
import cuartetas.Asignacion3D;
import cuartetas.Literal3D;
import cuartetas.OperacionBinaria3D;
import cuartetas.PunteroGlobal3D;
import cuartetas.SetHeap3D;
import errores.GestorErrores;
import errores.TipoError;
import generador.GeneradorC3D;
import semantico.TablaSimbolos;
import semantico.TipoDato;
import semantico.ValidadorTipos;

import java.util.ArrayList;
import java.util.List;

public class ArregloLiteral extends Expresion {
    public List<Expresion> elementos;

    public ArregloLiteral(List<Expresion> elementos, int linea, int columna) {
        super(linea, columna);
        this.elementos = elementos != null ? elementos : new ArrayList<>();
    }

    @Override
    public Object generar(TablaSimbolos entorno) {
        GeneradorC3D gen = GeneradorC3D.getInstancia();

        if (elementos.isEmpty()) {
            GestorErrores.getInstancia().agregarError(
                    TipoError.SEMANTICO, "No se puede inferir el tipo de un arreglo literal vacío.", linea, columna
            );
            return new ResultadoC3D(null, TipoDato.ERROR);
        }

        // Evaluar primero todos los elementos para evitar que cadenas/objetos/arreglos
        // internos muevan H y corrompan el bloque contiguo de este arreglo
        TipoDato tipoArreglo = TipoDato.OBJETO;
        String tipoObjeto = null;
        List<ResultadoC3D> resElementos = new ArrayList<>();

        for (int i = 0; i < elementos.size(); i++) {
            ResultadoC3D resElemento = (ResultadoC3D) elementos.get(i).generar(entorno);

            if (resElemento == null || resElemento.tipo == TipoDato.ERROR) {
                return new ResultadoC3D(null, TipoDato.ERROR);
            }

            if (i == 0) {
                tipoArreglo = resElemento.tipo;
                tipoObjeto = resElemento.tipoStringOriginal;
            } else {
                if (!ValidadorTipos.validarAsignacion(tipoArreglo, resElemento.tipo)) {
                    GestorErrores.getInstancia().agregarError(
                            TipoError.SEMANTICO,
                            "Los elementos del arreglo deben ser del mismo tipo. Se encontró '" + resElemento.tipo + "' pero se esperaba '" + tipoArreglo + "'.",
                            linea, columna
                    );
                }
            }
            resElementos.add(resElemento);
        }

        // Ahora sí reservar bloque contiguo en el Heap (H)
        AccesoTemporal t_refArreglo = new AccesoTemporal(gen.generarTemporal());
        gen.agregarCuarteta(new Asignacion3D(t_refArreglo, new PunteroGlobal3D("H")));

        // Descriptor 1: Número de dimensiones (1 para este bloque literal directo)
        gen.agregarCuarteta(new SetHeap3D(new PunteroGlobal3D("H"), new Literal3D("1")));
        gen.agregarCuarteta(new OperacionBinaria3D(
                new PunteroGlobal3D("H"), new PunteroGlobal3D("H"), "+", new Literal3D("1")
        ));

        // Descriptor 2: Tamaño de esta dimensión
        gen.agregarCuarteta(new SetHeap3D(new PunteroGlobal3D("H"), new Literal3D(String.valueOf(resElementos.size()))));
        gen.agregarCuarteta(new OperacionBinaria3D(
                new PunteroGlobal3D("H"), new PunteroGlobal3D("H"), "+", new Literal3D("1")
        ));

        // Guardar cada elemento ya evaluado de forma contigua
        for (ResultadoC3D resElemento : resElementos) {
            gen.agregarCuarteta(new SetHeap3D(new PunteroGlobal3D("H"), resElemento.valorC3D));
            gen.agregarCuarteta(new OperacionBinaria3D(
                    new PunteroGlobal3D("H"), new PunteroGlobal3D("H"), "+", new Literal3D("1")
            ));
        }

        String nombreElem = (tipoArreglo == TipoDato.OBJETO && tipoObjeto != null) ? tipoObjeto : tipoArreglo.toString();
        semantico.TablaTipos.getInstancia().registrarTipoArreglo(nombreElem, 1);

        ResultadoC3D resultado = new ResultadoC3D(t_refArreglo, tipoArreglo);
        resultado.tipoStringOriginal = tipoObjeto;
        resultado.esArreglo = true;

        return resultado;
    }
}