package org.compi2;

import ast.Instruccion;
import ast.piglatin.PigLatinCustomVisitor;
import ast.y.LenguajeYCustomVisitor;
import ast.zetariano.ZetarianoCustomVisitor;
import errores.GestorErrores;
import generador.GeneradorC3D;
import generador.TraductorC;
import generador.TraductorRiscV;
import gramaticas.pigLatin.PigLatinLexer;
import gramaticas.pigLatin.PigLatinParser;
import gramaticas.y.LenguajeYLexer;
import gramaticas.y.LenguajeYParser;
import gramaticas.zetariano.ZetarianoLexer;
import gramaticas.zetariano.ZetarianoParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import semantico.TablaSimbolos;

import java.io.File;
import java.util.List;

public class CompilerTest {

    public static void main(String[] args) {
        System.out.println("=== INICIANDO PRUEBAS DEL COMPILADOR ===");
        int fallos = 0;

        try {
            probarLenguajeY();
            System.out.println("✔ Lenguaje Y: Pasó correctamente.");
        } catch (Exception e) {
            System.err.println("✖ Lenguaje Y FALLÓ:");
            e.printStackTrace();
            fallos++;
        }

        try {
            probarZetariano();
            System.out.println("✔ Zetariano: Pasó correctamente.");
        } catch (Exception e) {
            System.err.println("✖ Zetariano FALLÓ:");
            e.printStackTrace();
            fallos++;
        }

        try {
            probarPigLatin();
            System.out.println("✔ Pig Latin: Pasó correctamente.");
        } catch (Exception e) {
            System.err.println("✖ Pig Latin FALLÓ:");
            e.printStackTrace();
            fallos++;
        }

        try {
            probarIntegracionYPolimorfismo();
            System.out.println("✔ Integración (.y + .z + .pig) y Polimorfismo: Pasó correctamente.");
        } catch (Exception e) {
            System.err.println("✖ Integración y Polimorfismo FALLÓ:");
            e.printStackTrace();
            fallos++;
        }

        try {
            probarErroresSemanticosEsperados();
            System.out.println("✔ Validación de errores semánticos (@Override): Pasó correctamente.");
        } catch (Exception e) {
            System.err.println("✖ Validación de errores semánticos FALLÓ:");
            e.printStackTrace();
            fallos++;
        }

        try {
            probarSobrecarga();
            System.out.println("✔ Sobrecarga de métodos y constructores: Pasó correctamente.");
        } catch (Exception e) {
            System.err.println("✖ Sobrecarga FALLÓ:");
            e.printStackTrace();
            fallos++;
        }

        try {
            probarEncapsulamiento();
            System.out.println("✔ Encapsulamiento (public/protected/default/private): Pasó correctamente.");
        } catch (Exception e) {
            System.err.println("✖ Encapsulamiento FALLÓ:");
            e.printStackTrace();
            fallos++;
        }

        try {
            probarResolutorModulos();
            System.out.println("✔ Resolutor de módulos (imports transitivos, .* y orden topológico): Pasó correctamente.");
        } catch (Exception e) {
            System.err.println("✖ Resolutor de módulos FALLÓ:");
            e.printStackTrace();
            fallos++;
        }

        try {
            probarC3DyRiscV();
            System.out.println("✔ Generación C3D y RISC-V (floats, offsets > 2047, Concat3D, C válido): Pasó correctamente.");
        } catch (Exception e) {
            System.err.println("✖ Generación C3D y RISC-V FALLÓ:");
            e.printStackTrace();
            fallos++;
        }

        try {
            probarResaltadorSintactico();
            System.out.println("✔ Resaltador sintáctico (.y sin newline final, comentarios y texto plano): Pasó correctamente.");
        } catch (Exception e) {
            System.err.println("✖ Resaltador sintáctico FALLÓ:");
            e.printStackTrace();
            fallos++;
        }

        if (fallos == 0) {
            System.out.println("\n🎉 TODAS LAS PRUEBAS PASARON EXITOSAMENTE.");
        } else {
            System.err.println("\n⚠ Hubo " + fallos + " fallos en las pruebas.");
            System.exit(1);
        }
    }

    private static void probarLenguajeY() {
        String codigoY =
                "%estructuras\n" +
                "estructura Persona:\n" +
                "    cadena nombre\n" +
                "    entero edad\n" +
                "    entero notas[2]\n" +
                "\n" +
                "%funciones\n" +
                "definir funcion sumar(entero a, entero b) -> entero:\n" +
                "    retornar -a + (+b) % 3\n" +
                "\n" +
                "definir funcion conMatriz([][] entero m) -> entero:\n" +
                "    retornar m[0][0]\n" +
                "\n" +
                "definir funcion testControl():\n" +
                "    estructura Aux:\n" +
                "        entero val\n" +
                "    Persona p = {\"Juan\", 25, {10, 20}}\n" +
                "    p = {\"Ana\", 30, {15, 25}}\n" +
                "    entero largoNombre = p.nombre.length\n" +
                "    entero nums[3] = {1, 2, 3}\n" +
                "    entero largoNums = nums.length\n" +
                "    entero x = 10\n" +
                "    entero miArr[2 + 3]\n" +
                "    miArr[0] = 42\n" +
                "    leer()\n" +
                "    imprimir()\n" +
                "    imprimir(\"Hola\\n\", x, miArr[0], largoNombre, largoNums)\n" +
                "    si (x > 5) entonces\n" +
                "        imprimir(x, miArr[0])\n" +
                "    sino (x == 5) entonces\n" +
                "        imprimir(0)\n" +
                "    contrario\n" +
                "        imprimir(1)\n" +
                "    elegir (x):\n" +
                "        caso 10:\n" +
                "            imprimir(10)\n" +
                "            romper\n" +
                "        siempre:\n" +
                "            imprimir(0)\n" +
                "    entero i = 0\n" +
                "    para (; i < 3; i++):\n" +
                "        imprimir(i)\n" +
                "    mientras (x > 0) hacer\n" +
                "        x--\n" +
                "        si (x == 5) entonces\n" +
                "            continuar\n" +
                "    retornar\n";

        GeneradorC3D.getInstancia().limpiar();
        GestorErrores.getInstancia().limpiarErrores();
        GestorErrores.getInstancia().setArchivoActual("test.y");

        LenguajeYLexer lexer = new LenguajeYLexer(CharStreams.fromString(codigoY));
        LenguajeYParser parser = new LenguajeYParser(new CommonTokenStream(lexer));
        LenguajeYParser.ProgramaContext arbol = parser.programa();

        if (parser.getNumberOfSyntaxErrors() > 0 || GestorErrores.getInstancia().hayErrores()) {
            throw new RuntimeException("Errores de sintaxis en Lenguaje Y: " + GestorErrores.getInstancia().getListaErrores());
        }

        LenguajeYCustomVisitor visitor = new LenguajeYCustomVisitor();
        List<Instruccion> ast = (List<Instruccion>) visitor.visit(arbol);

        TablaSimbolos entornoGlobal = new TablaSimbolos(null, "Global");
        for (Instruccion inst : ast) {
            inst.generar(entornoGlobal);
        }

        if (GestorErrores.getInstancia().hayErrores()) {
            throw new RuntimeException("Errores semánticos en Lenguaje Y: " + GestorErrores.getInstancia().getListaErrores());
        }
    }

    private static void probarZetariano() {
        String codigoZ =
                "package animales;\n" +
                "import base.Ser;\n" +
                "import util.*;\n" +
                "class Simple {\n" +
                "    public int valor = 7;\n" +
                "}\n" +
                "class Animal {\n" +
                "    public String nombre;\n" +
                "    public int edad;\n" +
                "    public float peso = 12.5f;\n" +
                "    public Animal(String n, int e) {\n" +
                "        this.nombre = n;\n" +
                "        this.edad = -(-e);\n" +
                "    }\n" +
                "    public Animal obtenerSelf() {\n" +
                "        return this;\n" +
                "    }\n" +
                "    public int[] procesarArreglo(int[] arr) {\n" +
                "        int primero = arr[0];\n" +
                "        int tam = arr.length;\n" +
                "        int max = (primero > tam) ? primero : tam;\n" +
                "        println(max);\n" +
                "        return arr;\n" +
                "    }\n" +
                "    public void hablar() {\n" +
                "        Simple s = new Simple();\n" +
                "        String[] palabras = {\"uno\", \"dos\"};\n" +
                "        int cantPalabras = palabras.length;\n" +
                "        Animal[] manada = new Animal[2];\n" +
                "        manada[0] = this;\n" +
                "        manada[0].obtenerSelf();\n" +
                "        int año = 10;\n" +
                "        año += s.valor + cantPalabras;\n" +
                "        año /= 2;\n" +
                "        año %= 3;\n" +
                "        readln();\n" +
                "        println();\n" +
                "        println(\"sonido\\n\");\n" +
                "        switch (año) {\n" +
                "            default:\n" +
                "                println(0);\n" +
                "                break;\n" +
                "            case 1:\n" +
                "                println(1);\n" +
                "                break;\n" +
                "        }\n" +
                "    }\n" +
                "}\n" +
                "class Perro extends Animal {\n" +
                "    public int[] notas;\n" +
                "    public Perro(String n, int e) {\n" +
                "        this.nombre = n;\n" +
                "        this.edad = +e;\n" +
                "    }\n" +
                "    @Override public void hablar() {\n" +
                "        obtenerSelf();\n" +
                "        this.obtenerSelf().hablar();\n" +
                "        println(\"guau\");\n" +
                "    }\n" +
                "}\n";

        GeneradorC3D.getInstancia().limpiar();
        GestorErrores.getInstancia().limpiarErrores();
        GestorErrores.getInstancia().setArchivoActual("test.z");

        ZetarianoLexer lexer = new ZetarianoLexer(CharStreams.fromString(codigoZ));
        ZetarianoParser parser = new ZetarianoParser(new CommonTokenStream(lexer));
        ZetarianoParser.ProgramaContext arbol = parser.programa();

        if (parser.getNumberOfSyntaxErrors() > 0 || GestorErrores.getInstancia().hayErrores()) {
            throw new RuntimeException("Errores de sintaxis en Zetariano: " + GestorErrores.getInstancia().getListaErrores());
        }

        ZetarianoCustomVisitor visitor = new ZetarianoCustomVisitor();
        List<Instruccion> ast = (List<Instruccion>) visitor.visit(arbol);

        TablaSimbolos entornoGlobal = new TablaSimbolos(null, "Global");
        for (Instruccion inst : ast) {
            inst.generar(entornoGlobal);
        }

        for (Instruccion inst : ast) {
            if (inst instanceof ast.instrucciones.DefinicionClase) {
                ((ast.instrucciones.DefinicionClase) inst).generarCuerpoMetodos(entornoGlobal);
            }
        }

        if (GestorErrores.getInstancia().hayErrores()) {
            throw new RuntimeException("Errores semánticos en Zetariano: " + GestorErrores.getInstancia().getListaErrores());
        }
    }

    private static void probarPigLatin() {
        String codigoPig =
                "VARIABILES>\n" +
                "esto x: numerus -10;\n" +
                "esto bandera: verum;\n" +
                "esto apagado: falsus;\n" +
                "series arr[5]: numerus;\n" +
                "series mat[2][3]: numerus;\n" +
                "MAIOR>\n" +
                "arr[0] = +99;\n" +
                "mat[0][1] = 7;\n" +
                "<<;\n" +
                "si (non apagado && !apagado) {\n" +
                "    >> \"ok\\n\" >> x >> arr[0];\n" +
                "} aliter (bandera) {\n" +
                "    >> 1;\n" +
                "} aliter {\n" +
                "    >> 0;\n" +
                "}\n" +
                "dum (x < 0) {\n" +
                "    x++;\n" +
                "}\n" +
                "FINIS;\n";

        GeneradorC3D.getInstancia().limpiar();
        GestorErrores.getInstancia().limpiarErrores();
        GestorErrores.getInstancia().setArchivoActual("test.pig");

        PigLatinLexer lexer = new PigLatinLexer(CharStreams.fromString(codigoPig));
        PigLatinParser parser = new PigLatinParser(new CommonTokenStream(lexer));
        PigLatinParser.ProgramaContext arbol = parser.programa();

        if (parser.getNumberOfSyntaxErrors() > 0 || GestorErrores.getInstancia().hayErrores()) {
            throw new RuntimeException("Errores de sintaxis en Pig Latin: " + GestorErrores.getInstancia().getListaErrores());
        }

        PigLatinCustomVisitor visitor = new PigLatinCustomVisitor();
        List<Instruccion> ast = (List<Instruccion>) visitor.visit(arbol);

        TablaSimbolos entornoGlobal = new TablaSimbolos(null, "Global");
        for (Instruccion inst : ast) {
            inst.generar(entornoGlobal);
        }

        if (GestorErrores.getInstancia().hayErrores()) {
            throw new RuntimeException("Errores semánticos en Pig Latin: " + GestorErrores.getInstancia().getListaErrores());
        }

        TraductorRiscV traductor = new TraductorRiscV(GeneradorC3D.getInstancia().getContadorTemporales());
        String riscv = traductor.traducir(GeneradorC3D.getInstancia().getCuartetas());
        if (riscv == null || riscv.isEmpty()) {
            throw new RuntimeException("No se generó código RISC-V.");
        }
    }

    private static void probarIntegracionYPolimorfismo() {
        String codigoY =
                "%estructuras\n" +
                "estructura Dato:\n" +
                "    cadena etiqueta\n" +
                "    entero valor\n" +
                "%funciones\n" +
                "definir funcion doble(entero n) -> entero:\n" +
                "    retornar n * 2\n";

        String codigoZ =
                "class Animal {\n" +
                "    public String nombre;\n" +
                "    public Animal(String n) {\n" +
                "        this.nombre = n;\n" +
                "    }\n" +
                "    public void hablar() {\n" +
                "        println(this.nombre);\n" +
                "    }\n" +
                "}\n" +
                "class Perro extends Animal {\n" +
                "    public int patas;\n" +
                "    public Perro(String n, int p) {\n" +
                "        this.nombre = n;\n" +
                "        this.patas = p;\n" +
                "    }\n" +
                "    @Override public void hablar() {\n" +
                "        println(\"guau\");\n" +
                "    }\n" +
                "}\n";

        String codigoPig =
                "VARIABILES>\n" +
                "esto d: Dato {\"score\", 21};\n" +
                "esto mascota: novus Perro(\"Rex\", 4): Animal;\n" +
                "series jauria[2]: Perro;\n" +
                "esto total: numerus 0;\n" +
                "MAIOR>\n" +
                "total = doble(d.valor);\n" +
                "mascota.hablar();\n" +
                "jauria[0] = novus Perro(\"Max\", 4);\n" +
                "jauria[0].hablar();\n" +
                ">> total >> jauria.length >> d.etiqueta.length;\n" +
                "FINIS;\n";

        GeneradorC3D.getInstancia().limpiar();
        GestorErrores.getInstancia().limpiarErrores();
        semantico.TablaTipos.getInstancia().reiniciar();
        GestorErrores.getInstancia().setArchivoActual("integracion");

        List<Instruccion> astY = (List<Instruccion>) new LenguajeYCustomVisitor().visit(
                new LenguajeYParser(new CommonTokenStream(new LenguajeYLexer(CharStreams.fromString(codigoY)))).programa()
        );
        List<Instruccion> astZ = (List<Instruccion>) new ZetarianoCustomVisitor().visit(
                new ZetarianoParser(new CommonTokenStream(new ZetarianoLexer(CharStreams.fromString(codigoZ)))).programa()
        );
        List<Instruccion> astPig = (List<Instruccion>) new PigLatinCustomVisitor().visit(
                new PigLatinParser(new CommonTokenStream(new PigLatinLexer(CharStreams.fromString(codigoPig)))).programa()
        );

        java.util.List<Instruccion> astGlobal = new java.util.ArrayList<>();
        astGlobal.addAll(astY);
        astGlobal.addAll(astZ);
        astGlobal.addAll(astPig);

        TablaSimbolos entornoGlobal = new TablaSimbolos(null, "Global");

        // Pass 1: Clases y estructuras
        for (Instruccion inst : astGlobal) {
            if (inst instanceof ast.instrucciones.DefinicionClase) {
                inst.generar(entornoGlobal);
            }
        }

        // Verificar que los offsets de atributos respetan slot 0 = V-Table
        semantico.Simbolo simAnimal = entornoGlobal.buscarClase("Animal");
        semantico.Simbolo simPerro = entornoGlobal.buscarClase("Perro");
        if (simAnimal.tamano != 2 || simPerro.tamano != 3) {
            throw new RuntimeException("Tamaños de objeto inesperados: Animal=" + simAnimal.tamano + ", Perro=" + simPerro.tamano);
        }

        // Pass 2: Funciones y métodos
        GeneradorC3D.getInstancia().iniciarGeneracionFuncion();
        for (Instruccion inst : astGlobal) {
            if (inst instanceof ast.instrucciones.DefinicionClase) {
                ((ast.instrucciones.DefinicionClase) inst).generarCuerpoMetodos(entornoGlobal);
            } else if (inst instanceof ast.instrucciones.DefinicionFuncion) {
                inst.generar(entornoGlobal);
            }
        }
        GeneradorC3D.getInstancia().finalizarGeneracionFuncion();

        // Pass 3: Main
        GeneradorC3D.getInstancia().agregarCuarteta(new cuartetas.DefinicionEtiqueta3D("inicio_main"));
        for (Instruccion inst : astGlobal) {
            if (!(inst instanceof ast.instrucciones.DefinicionClase)
                    && !(inst instanceof ast.instrucciones.DefinicionFuncion)
                    && !(inst instanceof ast.instrucciones.ImportarArchivo)) {
                inst.generar(entornoGlobal);
            }
        }

        if (GestorErrores.getInstancia().hayErrores()) {
            throw new RuntimeException("Errores en integración: " + GestorErrores.getInstancia().getListaErrores());
        }

        TraductorRiscV traductor = new TraductorRiscV(GeneradorC3D.getInstancia().getContadorTemporales());
        String riscv = traductor.traducir(GeneradorC3D.getInstancia().getCuartetas());
        if (!riscv.contains("jal Perro_hablar") || !riscv.contains("jal Animal_hablar")) {
            throw new RuntimeException("El despacho polimórfico no incluyó tanto Animal_hablar como Perro_hablar en RISC-V.");
        }

        // Verificar TablaTipos
        semantico.TablaTipos tt = semantico.TablaTipos.getInstancia();
        if (!tt.existe("ENTERO") || !tt.existe("Animal") || !tt.existe("Perro") || !tt.existe("Dato") || !tt.existe("Perro[]")) {
            throw new RuntimeException("TablaTipos no registró todos los tipos esperados.");
        }
        if (tt.obtenerTamanoWords("Perro") != 3) {
            throw new RuntimeException("Tamaño en TablaTipos para Perro incorrecto: " + tt.obtenerTamanoWords("Perro"));
        }
    }

    private static void probarErroresSemanticosEsperados() {
        String codigoInvalido =
                "class A {\n" +
                "    @Override public void noExisteEnPadre() {\n" +
                "        println(1);\n" +
                "    }\n" +
                "}\n";

        GeneradorC3D.getInstancia().limpiar();
        GestorErrores.getInstancia().limpiarErrores();
        GestorErrores.getInstancia().setArchivoActual("override_err.z");

        ZetarianoParser parser = new ZetarianoParser(new CommonTokenStream(new ZetarianoLexer(CharStreams.fromString(codigoInvalido))));
        List<Instruccion> ast = (List<Instruccion>) new ZetarianoCustomVisitor().visit(parser.programa());
        TablaSimbolos entornoGlobal = new TablaSimbolos(null, "Global");
        for (Instruccion inst : ast) inst.generar(entornoGlobal);

        if (!GestorErrores.getInstancia().hayErrores()) {
            throw new RuntimeException("Se esperaba error semántico por @Override inválido, pero no se reportó.");
        }
    }

    private static void probarSobrecarga() {
        String codigoZ =
                "class Calc {\n" +
                "    public int base;\n" +
                "    public Calc() {\n" +
                "        this(10);\n" +
                "    }\n" +
                "    public Calc(int b) {\n" +
                "        this.base = b;\n" +
                "    }\n" +
                "    public int sumar(int a) {\n" +
                "        return this.base + a;\n" +
                "    }\n" +
                "    public int sumar(int a, int b) {\n" +
                "        return a + b;\n" +
                "    }\n" +
                "    public double sumar(double a, double b) {\n" +
                "        return a + b;\n" +
                "    }\n" +
                "}\n" +
                "class CalcPro extends Calc {\n" +
                "    public CalcPro() {\n" +
                "        this.base = 20;\n" +
                "    }\n" +
                "    @Override public int sumar(int a, int b) {\n" +
                "        return a + b + this.base;\n" +
                "    }\n" +
                "}\n";

        String codigoPig =
                "VARIABILES>\n" +
                "esto c1: novus Calc();\n" +
                "esto c2: novus Calc(5);\n" +
                "esto cp: novus CalcPro(): Calc;\n" +
                "esto r1: numerus 0;\n" +
                "esto r2: numerus 0;\n" +
                "esto r3: decimalis 0.0;\n" +
                "MAIOR>\n" +
                "r1 = c1.sumar(3);\n" +
                "r2 = cp.sumar(3, 4);\n" +
                "r3 = c2.sumar(1.5, 2.5);\n" +
                ">> r1 >> r2 >> r3;\n" +
                "FINIS;\n";

        GeneradorC3D.getInstancia().limpiar();
        GestorErrores.getInstancia().limpiarErrores();
        GestorErrores.getInstancia().setArchivoActual("sobrecarga");

        List<Instruccion> astZ = (List<Instruccion>) new ZetarianoCustomVisitor().visit(
                new ZetarianoParser(new CommonTokenStream(new ZetarianoLexer(CharStreams.fromString(codigoZ)))).programa()
        );
        List<Instruccion> astPig = (List<Instruccion>) new PigLatinCustomVisitor().visit(
                new PigLatinParser(new CommonTokenStream(new PigLatinLexer(CharStreams.fromString(codigoPig)))).programa()
        );

        TablaSimbolos entornoGlobal = new TablaSimbolos(null, "Global");
        for (Instruccion inst : astZ) inst.generar(entornoGlobal);
        GeneradorC3D.getInstancia().iniciarGeneracionFuncion();
        for (Instruccion inst : astZ) {
            if (inst instanceof ast.instrucciones.DefinicionClase) {
                ((ast.instrucciones.DefinicionClase) inst).generarCuerpoMetodos(entornoGlobal);
            }
        }
        GeneradorC3D.getInstancia().finalizarGeneracionFuncion();
        GeneradorC3D.getInstancia().agregarCuarteta(new cuartetas.DefinicionEtiqueta3D("inicio_main"));
        for (Instruccion inst : astPig) inst.generar(entornoGlobal);

        if (GestorErrores.getInstancia().hayErrores()) {
            throw new RuntimeException("Errores inesperados en sobrecarga: " + GestorErrores.getInstancia().getListaErrores());
        }

        String riscv = new TraductorRiscV(GeneradorC3D.getInstancia().getContadorTemporales())
                .traducir(GeneradorC3D.getInstancia().getCuartetas());
        if (!riscv.contains("Calc_sumar__ENTERO:") || !riscv.contains("CalcPro_sumar__ENTERO_ENTERO:") || !riscv.contains("Calc_sumar__DECIMAL_DECIMAL:")) {
            throw new RuntimeException("Faltan etiquetas sobrecargadas en RISC-V.");
        }
    }

    private static void probarEncapsulamiento() {
        String cuentaZ =
                "package banco;\n" +
                "public class Cuenta {\n" +
                "    private int pin = 1234;\n" +
                "    protected int saldo = 100;\n" +
                "    int sucursal = 1;\n" +
                "    public String titular = \"Ana\";\n" +
                "    private void auditar() { println(this.pin); }\n" +
                "    protected void ajustar() { this.auditar(); }\n" +
                "}\n";

        String mismoPaqueteValido =
                "package banco;\n" +
                "public class Cajero {\n" +
                "    public void consultar(Cuenta c) {\n" +
                "        int x = c.saldo + c.sucursal;\n" +
                "        c.ajustar();\n" +
                "        println(c.titular);\n" +
                "        println(x);\n" +
                "    }\n" +
                "}\n";

        String subclaseOtroPaqueteValido =
                "package vip;\n" +
                "public class CuentaVIP extends Cuenta {\n" +
                "    public void verSaldo() {\n" +
                "        this.ajustar();\n" +
                "        println(this.saldo);\n" +
                "    }\n" +
                "}\n";

        // 1. Caso válido: mismo paquete accede a protected y default; subclase en otro paquete accede a protected
        GeneradorC3D.getInstancia().limpiar();
        GestorErrores.getInstancia().limpiarErrores();
        GestorErrores.getInstancia().setArchivoActual("encap_ok");
        List<Instruccion> todasOk = new java.util.ArrayList<>();
        todasOk.addAll((List<Instruccion>) new ZetarianoCustomVisitor().visit(new ZetarianoParser(new CommonTokenStream(new ZetarianoLexer(CharStreams.fromString(cuentaZ)))).programa()));
        todasOk.addAll((List<Instruccion>) new ZetarianoCustomVisitor().visit(new ZetarianoParser(new CommonTokenStream(new ZetarianoLexer(CharStreams.fromString(mismoPaqueteValido)))).programa()));
        todasOk.addAll((List<Instruccion>) new ZetarianoCustomVisitor().visit(new ZetarianoParser(new CommonTokenStream(new ZetarianoLexer(CharStreams.fromString(subclaseOtroPaqueteValido)))).programa()));

        TablaSimbolos envOk = new TablaSimbolos(null, "Global");
        for (Instruccion inst : todasOk) if (inst instanceof ast.instrucciones.DefinicionClase) inst.generar(envOk);
        for (Instruccion inst : todasOk) if (inst instanceof ast.instrucciones.DefinicionClase) ((ast.instrucciones.DefinicionClase) inst).generarCuerpoMetodos(envOk);

        if (GestorErrores.getInstancia().hayErrores()) {
            throw new RuntimeException("Error en accesos válidos de encapsulamiento: " + GestorErrores.getInstancia().getListaErrores());
        }

        // 2. Caso inválido: subclase intenta leer private del padre + otro paquete intenta leer default
        String violacionZ =
                "package vip;\n" +
                "public class Hacker extends Cuenta {\n" +
                "    public void robar() {\n" +
                "        println(this.pin);\n" +
                "        println(this.sucursal);\n" +
                "    }\n" +
                "}\n";

        GeneradorC3D.getInstancia().limpiar();
        GestorErrores.getInstancia().limpiarErrores();
        GestorErrores.getInstancia().setArchivoActual("encap_err");
        List<Instruccion> todasErr = new java.util.ArrayList<>();
        todasErr.addAll((List<Instruccion>) new ZetarianoCustomVisitor().visit(new ZetarianoParser(new CommonTokenStream(new ZetarianoLexer(CharStreams.fromString(cuentaZ)))).programa()));
        todasErr.addAll((List<Instruccion>) new ZetarianoCustomVisitor().visit(new ZetarianoParser(new CommonTokenStream(new ZetarianoLexer(CharStreams.fromString(violacionZ)))).programa()));

        TablaSimbolos envErr = new TablaSimbolos(null, "Global");
        for (Instruccion inst : todasErr) if (inst instanceof ast.instrucciones.DefinicionClase) inst.generar(envErr);
        for (Instruccion inst : todasErr) if (inst instanceof ast.instrucciones.DefinicionClase) ((ast.instrucciones.DefinicionClase) inst).generarCuerpoMetodos(envErr);

        if (GestorErrores.getInstancia().getListaErrores().size() < 2) {
            throw new RuntimeException("Se esperaban al menos 2 errores de encapsulamiento (private y default), se encontraron: "
                    + GestorErrores.getInstancia().getListaErrores());
        }
    }

    private static void probarResolutorModulos() throws Exception {
        java.nio.file.Path raiz = java.nio.file.Files.createTempDirectory("codex_modulos_test_");
        try {
            java.nio.file.Path dirBase = raiz.resolve("base");
            java.nio.file.Path dirModelos = raiz.resolve("modelos");
            java.nio.file.Path dirUtil = raiz.resolve("util");
            java.nio.file.Files.createDirectories(dirBase);
            java.nio.file.Files.createDirectories(dirModelos);
            java.nio.file.Files.createDirectories(dirUtil);

            java.nio.file.Files.writeString(dirBase.resolve("Criatura.z"),
                    "package base;\n" +
                    "public class Criatura {\n" +
                    "    public int energia = 50;\n" +
                    "    public void rugir() { println(this.energia); }\n" +
                    "}\n");

            // Avestruz.z importa base.* de forma transitiva (y precede alfabéticamente a Criatura)
            java.nio.file.Files.writeString(dirModelos.resolve("Avestruz.z"),
                    "package modelos;\n" +
                    "import base.*;\n" +
                    "public class Avestruz extends Criatura {\n" +
                    "    @Override public void rugir() { println(99); }\n" +
                    "}\n");

            java.nio.file.Files.writeString(dirUtil.resolve("mates.y"),
                    "%funciones\n" +
                    "definir funcion triple(entero n) -> entero:\n" +
                    "    retornar n * 3\n");

            java.io.File archivoMain = raiz.resolve("main.pig").toFile();
            java.nio.file.Files.writeString(archivoMain.toPath(),
                    "import util.mates.y;\n" +
                    "import modelos.Avestruz.z;\n" +
                    "VARIABILES>\n" +
                    "esto ave: novus Avestruz(): Criatura;\n" +
                    "esto res: numerus 0;\n" +
                    "MAIOR>\n" +
                    "res = triple(ave.energia);\n" +
                    "ave.rugir();\n" +
                    ">> res;\n" +
                    "FINIS;\n");

            GeneradorC3D.getInstancia().limpiar();
            GestorErrores.getInstancia().limpiarErrores();

            List<Instruccion> astGlobal = semantico.ResolutorModulos.resolverProyecto(archivoMain, raiz.toFile(), null);
            if (astGlobal == null || GestorErrores.getInstancia().hayErrores()) {
                throw new RuntimeException("Fallo resolviendo dependencias: " + GestorErrores.getInstancia().getListaErrores());
            }

            TablaSimbolos entornoGlobal = new TablaSimbolos(null, "Global");
            for (Instruccion inst : astGlobal) {
                if (inst instanceof ast.instrucciones.DefinicionClase) inst.generar(entornoGlobal);
            }
            GeneradorC3D.getInstancia().iniciarGeneracionFuncion();
            for (Instruccion inst : astGlobal) {
                if (inst instanceof ast.instrucciones.DefinicionClase) {
                    ((ast.instrucciones.DefinicionClase) inst).generarCuerpoMetodos(entornoGlobal);
                } else if (inst instanceof ast.instrucciones.DefinicionFuncion) {
                    inst.generar(entornoGlobal);
                }
            }
            GeneradorC3D.getInstancia().finalizarGeneracionFuncion();
            GeneradorC3D.getInstancia().agregarCuarteta(new cuartetas.DefinicionEtiqueta3D("inicio_main"));
            for (Instruccion inst : astGlobal) {
                if (!(inst instanceof ast.instrucciones.DefinicionClase)
                        && !(inst instanceof ast.instrucciones.DefinicionFuncion)
                        && !(inst instanceof ast.instrucciones.ImportarArchivo)) {
                    inst.generar(entornoGlobal);
                }
            }

            if (GestorErrores.getInstancia().hayErrores()) {
                throw new RuntimeException("Errores compilando proyecto multimódulo: " + GestorErrores.getInstancia().getListaErrores());
            }

            String riscv = new TraductorRiscV(GeneradorC3D.getInstancia().getContadorTemporales())
                    .traducir(GeneradorC3D.getInstancia().getCuartetas());
            if (!riscv.contains("jal Avestruz_rugir") || !riscv.contains("jal Criatura_rugir")) {
                throw new RuntimeException("Despacho polimórfico incompleto tras resolución transitiva.");
            }

            // Validar error semántico cuando el package no coincide con la ubicación del archivo
            java.nio.file.Files.writeString(dirAves.resolve("MalaUbicacion.z"),
                    "package otro.paquete;\npublic class MalaUbicacion { public int x; }\n");
            File archivoMainErr = raiz.resolve("MainPkgErr.pig").toFile();
            java.nio.file.Files.writeString(archivoMainErr.toPath(),
                    "import aves.MalaUbicacion.z\nVARIABILES>\nMAIOR>\nFINIS;\n");
            GestorErrores.getInstancia().limpiarErrores();
            semantico.ResolutorModulos.resolverProyecto(archivoMainErr, raiz.toFile(), null);
            boolean reportoPaquete = GestorErrores.getInstancia().getListaErrores().stream()
                    .anyMatch(e -> e.getDescripcion().contains("no coincide con la ubicación"));
            if (!reportoPaquete) {
                throw new RuntimeException("Se esperaba error semántico por paquete distinto a la ubicación del archivo.");
            }
        } finally {
            // Limpiar carpeta temporal
            try (java.util.stream.Stream<java.nio.file.Path> walk = java.nio.file.Files.walk(raiz)) {
                walk.sorted(java.util.Comparator.reverseOrder()).map(java.nio.file.Path::toFile).forEach(java.io.File::delete);
            }
        }
    }

    private static void probarC3DyRiscV() {
        String codigoPig =
                "VARIABILES>\n" +
                "esto a: decimalis 1.5;\n" +
                "esto b: numerus 2;\n" +
                "esto c: decimalis 0.0;\n" +
                "esto ch: littera 'a';\n" +
                "esto msg: textum \"\";\n" +
                "MAIOR>\n" +
                "msg <<\n" +
                "ch <<\n" +
                "b <<\n" +
                "a <<;\n" +
                "c = a + b;\n" +
                "c = -c;\n" +
                "c++;\n" +
                "si (c < 0.0) {\n" +
                "    msg = \"Res: \" + b + \", dec: \" + c + \", ok: \" + verum;\n" +
                "    >> msg;\n" +
                "}\n" +
                "FINIS;\n";

        GeneradorC3D.getInstancia().limpiar();
        GestorErrores.getInstancia().limpiarErrores();
        GestorErrores.getInstancia().setArchivoActual("c3d_riscv.pig");

        List<Instruccion> ast = (List<Instruccion>) new PigLatinCustomVisitor().visit(
                new PigLatinParser(new CommonTokenStream(new PigLatinLexer(CharStreams.fromString(codigoPig)))).programa()
        );
        TablaSimbolos env = new TablaSimbolos(null, "Global");
        for (Instruccion inst : ast) inst.generar(env);

        if (GestorErrores.getInstancia().hayErrores()) {
            throw new RuntimeException("Errores semánticos inesperados: " + GestorErrores.getInstancia().getListaErrores());
        }

        GeneradorC3D gen = GeneradorC3D.getInstancia();
        String c3d = new TraductorC(gen.getContadorTemporales())
                .traducir(gen.getCodigoFunciones(), gen.getCodigoMain());
        String riscv = new TraductorRiscV(gen.getContadorTemporales())
                .traducir(gen.getCuartetas());

        // 1. Verificar RISC-V para floats (sin literales decimales en 'li')
        if (riscv.contains("li t0, 1.5") || riscv.contains("li t1, 1.5") || riscv.contains("li t0, 0.0")) {
            throw new RuntimeException("Se emitió un literal flotante inválido en 'li' de RISC-V.");
        }
        if (!riscv.contains("fadd.s") || !riscv.contains("fsub.s") || !riscv.contains("flt.s") || !riscv.contains("fcvt.s.w")) {
            throw new RuntimeException("Faltan instrucciones flotantes RISC-V (fadd.s / fsub.s / flt.s / fcvt.s.w).");
        }
        if (riscv.contains("sgt ")) {
            throw new RuntimeException("No debe emitirse la pseudoinstrucción 'sgt' en RISC-V.");
        }
        // Sin etiqueta inicio_main no debe emitirse salto a etiqueta inexistente
        if (riscv.contains("j inicio_main")) {
            throw new RuntimeException("Se emitió 'j inicio_main' sin existir la etiqueta inicio_main.");
        }

        // 2. Verificar Concat3D con tipos mixtos en RISC-V y C3D
        if (!riscv.contains("jal __rt_append_str") || !riscv.contains("jal __rt_append_int")
                || !riscv.contains("jal __rt_append_float") || !riscv.contains("jal __rt_append_bool")) {
            throw new RuntimeException("Faltan llamadas a rutinas __rt_append_* en RISC-V.");
        }
        if (c3d.contains("void __print_str") || c3d.contains("__append_") || c3d.contains("__read_str")
                || !c3d.contains("while ((int)Heap[__idx] != -1)")
                || !c3d.contains("sprintf(__b, \"%d\"") || !c3d.contains("sprintf(__b, \"%.2f\"")
                || !c3d.contains("? \"true\" : \"false\"")
                || c3d.contains("printf(\"%s\"")) {
            throw new RuntimeException("El código C3D generado no usa las expansiones inline válidas en C.");
        }

        // 3. Verificar offsets > 2047 en Temporales (t600 -> offset 2400)
        List<cuartetas.Cuarteta> cuartetasGrandes = java.util.Arrays.asList(
                new cuartetas.Asignacion3D(new cuartetas.AccesoTemporal("t600"), new cuartetas.Literal3D("42")),
                new cuartetas.Asignacion3D(new cuartetas.AccesoTemporal("t601"), new cuartetas.AccesoTemporal("t600"))
        );
        String riscvGrande = new TraductorRiscV(602).traducir(cuartetasGrandes);
        if (riscvGrande.contains("2400(t3)") || !riscvGrande.contains("li s11, 2400") || !riscvGrande.contains("add t3, t3, s11")) {
            throw new RuntimeException("El offset > 2047 no se tradujo de forma segura para RISC-V.");
        }

        // 4. Verificar FormateadorCuartetas (tabla y texto)
        List<String[]> tablaCuartetas = generador.FormateadorCuartetas.aTabla(GeneradorC3D.getInstancia().getCuartetas());
        String textoCuartetas = generador.FormateadorCuartetas.obtenerTextoCuartetas(GeneradorC3D.getInstancia().getCuartetas());
        if (tablaCuartetas.isEmpty() || !textoCuartetas.contains("Operador") || !textoCuartetas.contains("concat")) {
            throw new RuntimeException("FormateadorCuartetas no generó la tabla esperada.");
        }
    }

    private static void probarResaltadorSintactico() {
        // Lenguaje Y sin salto de línea final (emite NEWLINE sintético al EOF) + comentarios
        String txtY = "%funciones\n// comentario en Y\ndefinir f():\n    entero x = 5";
        var spansY = gui.ResaltadorSintactico.calcularResaltado(txtY, "y");
        if (spansY.length() != txtY.length()) {
            throw new RuntimeException("Longitud de spans Y incorrecta: " + spansY.length() + " vs " + txtY.length());
        }
        boolean tieneComentarioY = spansY.stream().anyMatch(s -> s.getStyle().contains("comment"));
        if (!tieneComentarioY) {
            throw new RuntimeException("Resaltador no coloreó comentarios en Lenguaje Y.");
        }

        // PigLatin con comentario ## ... ##
        String txtPig = "## comentario pig ##\nVARIABILES>\nesto x: numerus 10;\nMAIOR>\n>> x;\nFINIS;";
        var spansPig = gui.ResaltadorSintactico.calcularResaltado(txtPig, "piglatin");
        if (spansPig.length() != txtPig.length()) {
            throw new RuntimeException("Longitud de spans PigLatin incorrecta.");
        }
        boolean tieneComentarioPig = spansPig.stream().anyMatch(s -> s.getStyle().contains("comment"));
        if (!tieneComentarioPig) {
            throw new RuntimeException("Resaltador no coloreó comentarios ## ## en PigLatin.");
        }

        // Zetariano con comentario /* ... */ y cadena sin cerrar (no debe lanzar excepción)
        String txtZ = "/* bloque */\npublic class A { String s = \"sin cerrar";
        var spansZ = gui.ResaltadorSintactico.calcularResaltado(txtZ, "zetariano");
        if (spansZ.length() != txtZ.length()) {
            throw new RuntimeException("Longitud de spans Zetariano incorrecta.");
        }

        // Texto plano (.c / .s)
        String txtPlano = "int main() { return 0; }";
        var spansPlano = gui.ResaltadorSintactico.calcularResaltado(txtPlano, "texto_plano");
        if (spansPlano.length() != txtPlano.length()) {
            throw new RuntimeException("Longitud de spans texto_plano incorrecta.");
        }
    }
}
