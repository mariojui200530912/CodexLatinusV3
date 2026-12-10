package ast.expresiones;

import ast.Expresion;
import ast.Instruccion;
import ast.ResultadoC3D;
import ast.instrucciones.DeclaracionAtributo;
import ast.instrucciones.DefinicionClase;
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

public class InstanciaObjeto extends Expresion {
    public String nombreClase;
    public List<Expresion> argumentos;

    public InstanciaObjeto(String nombreClase, List<Expresion> argumentos, int linea, int columna) {
        super(linea, columna);
        this.nombreClase = nombreClase;
        this.argumentos = argumentos != null ? argumentos : new ArrayList<>();
    }

    @Override
    public Object generar(TablaSimbolos entorno) {
        GeneradorC3D gen = GeneradorC3D.getInstancia();
        Simbolo simClase = entorno.buscarClase(nombreClase);

        if (simClase == null) {
            GestorErrores.getInstancia().agregarError(
                    TipoError.SEMANTICO, "No se puede instanciar la clase '" + nombreClase + "' porque no existe.", linea, columna
            );
            return new ResultadoC3D(null, TipoDato.ERROR);
        }

        // Guardar la direccion base actual del Heap (H) que será la referencia 'this'
        AccesoTemporal t_referenciaThis = new AccesoTemporal(gen.generarTemporal());
        gen.agregarCuarteta(new Asignacion3D(t_referenciaThis, new PunteroGlobal3D("H")));

        // INYECCIÓN DE LA V-TABLE EN OFFSET 0 (Polimorfismo seguro para cualquier subclase)
        int idClaseRuntime = Math.abs(nombreClase.hashCode() % 99999);
        gen.agregarCuarteta(new SetHeap3D(t_referenciaThis, new Literal3D(String.valueOf(idClaseRuntime))));

        // Reservar memoria total moviendo H: simClase.tamano ya incluye el slot 0 (ID runtime) + atributos
        gen.agregarCuarteta(new OperacionBinaria3D(
                new PunteroGlobal3D("H"),
                new PunteroGlobal3D("H"),
                "+",
                new Literal3D(String.valueOf(simClase.tamano))
        ));

        // Inicializar atributos declarados con valor por defecto (de la clase raíz hacia la hija)
        inicializarAtributos(gen, entorno, simClase, t_referenciaThis);

        // Evaluar primero los argumentos enviados al constructor para resolver sobrecarga
        List<ResultadoC3D> resultadosArgs = new ArrayList<>();
        for (int i = 0; i < argumentos.size(); i++) {
            ResultadoC3D resArg = (ResultadoC3D) argumentos.get(i).generar(entorno);
            if (resArg == null || resArg.tipo == TipoDato.ERROR) {
                return new ResultadoC3D(null, TipoDato.ERROR);
            }
            resultadosArgs.add(resArg);
        }

        // Buscar constructores (soporta sobrecarga)
        List<Simbolo> constructores = semantico.ValidadorAcceso.obtenerCandidatosMetodo(entorno, nombreClase, nombreClase, true);

        if (!constructores.isEmpty()) {
            Simbolo simConstructor = semantico.ValidadorAcceso.resolverSobrecarga(entorno, constructores, resultadosArgs);
            if (simConstructor == null) {
                GestorErrores.getInstancia().agregarError(
                        TipoError.SEMANTICO,
                        "Ningún constructor de '" + nombreClase + "' coincide con los " + resultadosArgs.size() + " argumentos enviados.",
                        linea, columna
                );
                return new ResultadoC3D(null, TipoDato.ERROR);
            }

            if (!semantico.ValidadorAcceso.puedeAccederMiembro(entorno, simConstructor, "constructor", linea, columna)) {
                return new ResultadoC3D(null, TipoDato.ERROR);
            }

            // Calcular el inicio del nuevo entorno temporal para el constructor
            AccesoTemporal t_nuevoP = new AccesoTemporal(gen.generarTemporal());
            gen.agregarCuarteta(new OperacionBinaria3D(
                    t_nuevoP, new PunteroGlobal3D("P"), "+", new Literal3D(String.valueOf(entorno.offset))
            ));

            // Inyectar 'this' en la posición 1 del Stack del constructor ($retorno en 0)
            AccesoTemporal t_posThis = new AccesoTemporal(gen.generarTemporal());
            gen.agregarCuarteta(new OperacionBinaria3D(t_posThis, t_nuevoP, "+", new Literal3D("1")));
            gen.agregarCuarteta(new SetStack3D(t_posThis, t_referenciaThis));

            // Inyectar los argumentos enviados al constructor (a partir de la posición 2)
            for (int i = 0; i < resultadosArgs.size(); i++) {
                AccesoTemporal t_posArg = new AccesoTemporal(gen.generarTemporal());
                gen.agregarCuarteta(new OperacionBinaria3D(
                        t_posArg, t_nuevoP, "+", new Literal3D(String.valueOf(i + 2))
                ));
                gen.agregarCuarteta(new SetStack3D(t_posArg, resultadosArgs.get(i).valorC3D));
            }

            // Cambio de entorno y LLAMADA AL CONSTRUCTOR (con firma sobrecargada)
            String firmaCtor = (simConstructor.firmaMetodo != null) ? simConstructor.firmaMetodo : nombreClase;
            String nombreConstructor = nombreClase + "_" + firmaCtor;
            gen.agregarCuarteta(new Asignacion3D(new PunteroGlobal3D("P"), t_nuevoP));
            gen.agregarCuarteta(new Call3D(nombreConstructor));

            // Restauración del entorno (Regresar P a su estado original)
            AccesoTemporal t_regresarP = new AccesoTemporal(gen.generarTemporal());
            gen.agregarCuarteta(new OperacionBinaria3D(
                    t_regresarP, new PunteroGlobal3D("P"), "-", new Literal3D(String.valueOf(entorno.offset))
            ));
            gen.agregarCuarteta(new Asignacion3D(new PunteroGlobal3D("P"), t_regresarP));
        } else if (!resultadosArgs.isEmpty()) {
            GestorErrores.getInstancia().agregarError(
                    TipoError.SEMANTICO,
                    "La clase '" + nombreClase + "' no define un constructor que acepte " + resultadosArgs.size() + " argumentos.",
                    linea, columna
            );
            return new ResultadoC3D(null, TipoDato.ERROR);
        }

        // Retornar la referencia del objeto instanciado
        ResultadoC3D res = new ResultadoC3D(t_referenciaThis, TipoDato.OBJETO);
        res.tipoStringOriginal = nombreClase;
        return res;
    }

    private void inicializarAtributos(GeneradorC3D gen, TablaSimbolos entorno, Simbolo simClase, AccesoTemporal t_ref) {
        // Inicializar en 0 todos los slots de atributos primero
        for (Simbolo attr : simClase.parametros) {
            if ("Atributo".equals(attr.categoria)) {
                AccesoTemporal t_pos = new AccesoTemporal(gen.generarTemporal());
                gen.agregarCuarteta(new OperacionBinaria3D(t_pos, t_ref, "+", new Literal3D(String.valueOf(attr.direccionMemoria))));
                gen.agregarCuarteta(new SetHeap3D(t_pos, new Literal3D("0")));
            }
        }

        // Evaluar inicializadores explícitos (ej. public float peso = 12.5f;) en orden padre -> hijo
        List<DefinicionClase> jerarquia = new ArrayList<>();
        String actual = nombreClase;
        while (actual != null && !actual.isEmpty()) {
            DefinicionClase def = gen.obtenerDefinicionClase(actual);
            if (def == null) break;
            jerarquia.add(0, def);
            actual = def.clasePadre;
        }

        for (DefinicionClase def : jerarquia) {
            for (Instruccion miembro : def.miembros) {
                if (miembro instanceof DeclaracionAtributo) {
                    DeclaracionAtributo declAttr = (DeclaracionAtributo) miembro;
                    if (declAttr.valor != null) {
                        Simbolo simAttr = null;
                        for (Simbolo s : simClase.parametros) {
                            if (s.id.equals(declAttr.idVariable) && "Atributo".equals(s.categoria)) {
                                simAttr = s;
                                break;
                            }
                        }
                        if (simAttr == null) continue;

                        Expresion exprValor = declAttr.valor;
                        if (exprValor instanceof InstanciaEstructura) {
                            InstanciaEstructura inst = (InstanciaEstructura) exprValor;
                            if (declAttr.esArreglo) {
                                exprValor = new ArregloLiteral(inst.valores, inst.linea, inst.columna);
                            } else if (declAttr.tipo == TipoDato.OBJETO && declAttr.tipoObjeto != null) {
                                inst.nombreEstructura = declAttr.tipoObjeto;
                            }
                        }

                        ResultadoC3D resVal = (ResultadoC3D) exprValor.generar(entorno);
                        if (resVal != null && resVal.tipo != TipoDato.ERROR) {
                            AccesoTemporal t_pos = new AccesoTemporal(gen.generarTemporal());
                            gen.agregarCuarteta(new OperacionBinaria3D(
                                    t_pos, t_ref, "+", new Literal3D(String.valueOf(simAttr.direccionMemoria))
                            ));
                            gen.agregarCuarteta(new SetHeap3D(t_pos, resVal.valorC3D));
                        }
                    }
                }
            }
        }
    }

    private boolean validarArgumento(TablaSimbolos entorno, Simbolo paramFormal, ResultadoC3D resArg, int numArg) {
        TipoDato tipoEsperado = ValidadorTipos.parsearTipo(paramFormal.tipo);
        String tipoObjetoEsperado = paramFormal.tipo;
        boolean esArrayEsperado = paramFormal.dimensionesArreglo != null && !paramFormal.dimensionesArreglo.isEmpty();

        boolean valido;
        if (esArrayEsperado) {
            valido = (resArg.tipo == TipoDato.NULO) || (resArg.esArreglo && ValidadorTipos.validarAsignacion(tipoEsperado, resArg.tipo));
        } else if (resArg.esArreglo) {
            valido = false;
        } else {
            valido = ValidadorTipos.validarAsignacion(tipoEsperado, resArg.tipo);
        }

        if (!valido) {
            GestorErrores.getInstancia().agregarError(
                    TipoError.SEMANTICO,
                    "Incompatibilidad de tipos en argumento " + numArg + " del constructor '" + nombreClase
                            + "': se esperaba '" + tipoObjetoEsperado + (esArrayEsperado ? "[]" : "")
                            + "' pero se envió '" + resArg.tipo + (resArg.esArreglo ? "[]" : "") + "'.",
                    linea, columna
            );
            return false;
        }

        if (tipoEsperado == TipoDato.OBJETO && resArg.tipo == TipoDato.OBJETO && resArg.tipoStringOriginal != null) {
            String claseActual = resArg.tipoStringOriginal;
            boolean compatible = false;
            while (claseActual != null && !claseActual.isEmpty()) {
                if (claseActual.equals(tipoObjetoEsperado)) {
                    compatible = true;
                    break;
                }
                Simbolo simC = entorno.buscarClase(claseActual);
                claseActual = (simC != null && "Clase".equals(simC.categoria)) ? simC.clasePadre : null;
            }
            if (!compatible) {
                GestorErrores.getInstancia().agregarError(
                        TipoError.SEMANTICO,
                        "Incompatibilidad de clases en argumento " + numArg + " del constructor '" + nombreClase
                                + "': no se puede pasar '" + resArg.tipoStringOriginal + "' donde se espera '" + tipoObjetoEsperado + "'.",
                        linea, columna
                );
                return false;
            }
        }
        return true;
    }
}