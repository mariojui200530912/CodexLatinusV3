package ast.instrucciones;

import ast.Instruccion;
import cuartetas.DefinicionEtiqueta3D;
import cuartetas.Return3D;
import errores.GestorErrores;
import errores.TipoError;
import generador.GeneradorC3D;
import semantico.Simbolo;
import semantico.TablaSimbolos;
import semantico.TipoDato;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DefinicionMetodo extends Instruccion {
    public String idMetodo;
    public String nombreClase;
    public TipoDato tipoRetorno;
    public String tipoObjetoRetorno;
    public List<DefinicionFuncion.ParametroFormal> parametros;
    public List<Instruccion> bloque;
    public String visibilidad;
    public boolean esOverride;
    public boolean retornaArreglo;

    public DefinicionMetodo(String idMetodo, TipoDato tipoRetorno, String tipoObjetoRetorno, List<DefinicionFuncion.ParametroFormal> parametros, List<Instruccion> bloque, String visibilidad, int linea, int columna) {
        super(linea, columna);
        this.idMetodo = idMetodo;
        this.tipoRetorno = tipoRetorno;
        this.tipoObjetoRetorno = tipoObjetoRetorno;
        this.parametros = parametros;
        this.bloque = bloque;
        this.visibilidad = visibilidad != null ? visibilidad : "default";
    }

    @Override
    public Object generar(TablaSimbolos entornoClase) {
        GeneradorC3D gen = GeneradorC3D.getInstancia();

        this.nombreClase = entornoClase.nombreEntorno.replace("Clase_", "");
        String firmaMetodo = semantico.ValidadorAcceso.construirFirmaMetodo(idMetodo, parametros);

        Simbolo simMetodo = entornoClase.buscarLocal(firmaMetodo);
        if (simMetodo == null) {
            String tipoStr = (tipoRetorno == TipoDato.OBJETO && tipoObjetoRetorno != null) ? tipoObjetoRetorno : tipoRetorno.toString();
            simMetodo = new Simbolo(idMetodo, tipoStr, "Metodo", visibilidad, null);
            simMetodo.firmaMetodo = firmaMetodo;
            simMetodo.clasePropietaria = this.nombreClase;
            entornoClase.tabla.put(firmaMetodo, simMetodo);
        }

        simMetodo.parametros.clear();

        String nombreUnicoMetodo = nombreClase + "_" + firmaMetodo;
        TablaSimbolos entornoLocal = new TablaSimbolos(entornoClase, "Metodo_" + nombreUnicoMetodo);
        entornoLocal.offset = 1;
        String tipoStr = (tipoRetorno == TipoDato.OBJETO && tipoObjetoRetorno != null) ? tipoObjetoRetorno : tipoRetorno.toString();
        Simbolo simRetorno = new Simbolo("$retorno", tipoStr, "Metadato");
        if (this.retornaArreglo) {
            simRetorno.dimensionesArreglo.add(-1);
            semantico.TablaTipos.getInstancia().registrarTipoArreglo(tipoStr, 1);
        }
        simRetorno.direccionMemoria = 0;
        entornoLocal.tabla.put("$retorno", simRetorno);

        Simbolo simThis = new Simbolo("this", nombreClase, "Variable");
        entornoLocal.insertar(simThis);
        simMetodo.parametros.add(simThis);

        if (tipoRetorno == TipoDato.OBJETO && tipoObjetoRetorno != null && entornoClase.buscarClase(tipoObjetoRetorno) == null) {
            GestorErrores.getInstancia().agregarError(
                    TipoError.SEMANTICO, "El tipo de retorno '" + tipoObjetoRetorno + "' en el método '" + idMetodo + "' no está definido.", linea, columna
            );
        }

        if (parametros != null) {
            Set<String> nombresParametros = new HashSet<>();
            for (DefinicionFuncion.ParametroFormal param : parametros) {
                if (!nombresParametros.add(param.id)) {
                    GestorErrores.getInstancia().agregarError(
                            TipoError.SEMANTICO, "El parámetro '" + param.id + "' está duplicado en la definición del método '" + idMetodo + "'.", linea, columna
                    );
                    continue;
                }
                if (param.tipo == TipoDato.OBJETO && param.tipoObjeto != null && entornoClase.buscarClase(param.tipoObjeto) == null) {
                    GestorErrores.getInstancia().agregarError(
                            TipoError.SEMANTICO, "El tipo '" + param.tipoObjeto + "' del parámetro '" + param.id + "' en '" + idMetodo + "' no está definido.", linea, columna
                    );
                }

                String tipoParamStr = (param.tipo == TipoDato.OBJETO) ? param.tipoObjeto : param.tipo.toString();
                Simbolo simParam = new Simbolo(param.id, tipoParamStr, "Variable");
                if (param.esArreglo) {
                    simParam.dimensionesArreglo.add(-1);
                    semantico.TablaTipos.getInstancia().registrarTipoArreglo(tipoParamStr, 1);
                }

                entornoLocal.insertar(simParam);
                simMetodo.parametros.add(simParam);
            }
        }

        gen.agregarCuarteta(new DefinicionEtiqueta3D(nombreUnicoMetodo));

        gen.agregarCuarteta(new cuartetas.GuardarReturnAddress());

        boolean esConstructor = idMetodo.equals(nombreClase);
        semantico.AnalizadorFlujo.validarFuncionOMetodo(
                bloque, !esConstructor && tipoRetorno != TipoDato.VOID, nombreClase + "." + idMetodo, linea, columna
        );

        if (bloque != null) {
            for (Instruccion inst : bloque) {
                if (inst != null) inst.generar(entornoLocal);
            }
        }

        gen.agregarCuarteta(new Return3D());
        return null;
    }
}