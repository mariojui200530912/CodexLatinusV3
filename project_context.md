# Project Context — CodexLatinusV3

## 1. Descripción general y Stack
- **Curso:** Organización de Lenguajes y Compiladores 2 (USAC - CUNOC, 2S 2026).
- **Objetivo:** Compilador multilenguaje (`.pig`, `.y`, `.z`) que valida léxico/sintaxis/semántica, genera **Código de Tres Direcciones (C3D)** mediante cuartetas (Proyecto 1 → bytecode ejecutable en C) y traduce finalmente a **RISC-V Assembler** (Proyecto 2).
- **Tecnologías:** Java 21, Maven (`pom.xml`), ANTLR4 (`antlr4-runtime` 4.13.2), JavaFX 17.0.2, RichTextFX 0.11.2.
- **Generación ANTLR4:** El `.m2` local solo tiene `antlr4-runtime` (sin `antlr4-complete`). Los lexers/parsers se regeneran desde el plugin ANTLR4 de IntelliJ hacia `src/main/java/gramaticas/{y,zetariano,pigLatin}` (las `.g4` no llevan `@header` con `package`).

## 2. Documentación oficial (`documentacion/`)
- `Compi2_ Practica 1-1.pdf` (*Codex Latinus*, entrega 24 ago): versión base de Latín (`.lat`) → PigLatin (`.pig`), AST, tabla de símbolos, pila.
- `Compi2_ Proyecto 1-2.pdf` (*Contacto 3xtrat3rr3str3D*, fecha `xx de xxxx`): define los 3 lenguajes (`.y`, `.z`, `.pig`) y C3D/C.
- `Compi2_ Proyecto 2-1.pdf` (*St4ck Over-Pig*, fecha `xx de xxxx`): agrega `package`/`import`/`.*`, encapsulamiento (`public`, `private`, `protected`, default), herencia (`extends`), polimorfismo (`@Override`), `this` en `.z`; objetos polimórficos y `null` tipado en `.pig`; salida en RISC-V.

## 3. Arquitectura del código (`src/main/`)
- `antlr4/lenguajeY/LenguajeY.g4` → generado en `java/gramaticas/y/`
- `antlr4/zetariano/Zetariano.g4` → generado en `java/gramaticas/zetariano/`
- `antlr4/pigLatin/PigLatin.g4` → generado en `java/gramaticas/pigLatin/`
- `java/ast/`: nodos `Expresion`/`Instruccion` y visitors (`ast/y/LenguajeYCustomVisitor.java`, `ast/zetariano/ZetarianoCustomVisitor.java`, `ast/piglatin/PigLatinCustomVisitor.java`).
- `java/semantico/`: `TablaSimbolos`, `Simbolo`, `TipoDato`, `ValidadorTipos`.
- `java/cuartetas/` y `java/generador/`: `GeneradorC3D.java`, `TraductorRiscV.java`.
- `java/errores/`: `CodexErrorListener`, `GestorErrores`, `ErrorCompilacion`, `TipoError`.
- `java/gui/`: `Launcher`, `InterfazIDE`, `EditorCodigoNativo`, `ResaltadorSintactico`.
- `src/test/java/org/compi2/CompilerTest.java`: pruebas del compilador.

## 4. Lenguajes y reglas clave
- **Y? (`.y`):** Sensible a indentación (estilo Python). Solo `%estructuras` y `%funciones` (sin variables globales). Parámetros por valor (primitivos) y por referencia (`[]` arreglos, `{}` estructuras). Autocontenido (no importa otros archivos).
- **Zetariano (`.z`):** OOP estilo Java. Soporta `package`, `import` (solo otros `.z`, sin escribir `.z`, con `*`), clases/herencia, `@Override`, sobrecarga, `this`, objetos en heap.
- **Pig Latin (`.pig`):** Punto de entrada (`import` de `.y` y `.z` con extensión explícita, `VARIABILES>`, `MAIOR> ... FINIS;`). Sin `structura` ni `MUNERA>` (se importan de `.y`/`.z`).

## 5. Trabajo completado
1. **Auditoría completa** de los 3 PDFs contra las 3 gramáticas existentes.
2. **Corrección de `LenguajeY.g4`:**
   - `tokens { INDENT, DEDENT }` virtuales; lexer con `opened`, `lastTokenType`, `NEWLINE` sintético antes de `EOF`, soporte de comentarios `//` y `/* ... */` y validación de dedentación inconsistente.
   - Agregados: módulo `%`, unarios `-`/`+` (`# ExprUnario`), `estructura` local en funciones (`# InstEstructura`), `leer()` como instrucción (`# InstLeer`), tamaños de arreglo con `expresion`, parámetros `[][]`, `switch` sin ambigüedad de `INDENT?`/`DEDENT?`, `NEWLINE*` antes de `sino`/`contrario`/`mientras`, escapes en literales.
   - *Nota:* `LenguajeY.g4` debe probarse en Java compilado, **no** en ANTLR Preview (Preview ignora `@lexer::members` y acciones Java, por lo que no emite `INDENT`/`DEDENT`).
3. **Corrección de `Zetariano.g4`:**
   - Agregados `package`, `import` (con `.*`), `this` autónomo y encadenamiento en `acceso` (`a.b().c[0].d()`).
   - Agregados `# ExprUnario`, `# ExprFloat`, `/=` y `%=`, `println()` vacío, `default:` en cualquier posición de `switch`, tildes/ñ en `ID`, escapes en literales.
4. **Corrección de `PigLatin.g4`:**
   - `finis;` opcional en `si`/`dum`/`per` (compatible con Proy. 1/2), orden correcto de `aliter (cond)` + `aliter` final, negación `NOT : 'non' | '!';`, `# ExprUnario`.
   - Declaraciones reordenadas sin ambigüedad (`DeclObjetoNovus`, `DeclObjetoNull`, `DeclNormal`, `DeclBooleanoCorto`, `DeclArreglo` multidimensional), tokens `VARIABILES`/`MAIOR`/`FINIS_MAIN` separados de `>` y `;`, `MENOR_MENOR` (`<<`), `;` obligatorio en instrucciones, encadenamiento en `acceso`, escapes en literales.
5. **Parsers regenerados y CustomVisitors actualizados:**
   - `LenguajeY.g4` / `LenguajeYLexer.java`: referencias a `LenguajeYParser.INDENT`/`DEDENT` (tokens virtuales en gramática combinada).
   - `LenguajeYCustomVisitor`: soporte a `InstEstructura`, `InstLeer` (`NodoLlamada`), `ExprUnario`, `declaracionLocal` con dimensiones `expresion`, `parametro` `[][]`, `forStmt` con cláusulas opcionales, `imprimir()` vacío y escapes.
   - `ZetarianoCustomVisitor`: soporte a `package`/`import`/`.*`, `ExprUnario`, `ExprFloat`, `/=` y `%=`, `println()` vacío, `readln()` en `NodoLlamada`, `switch` con `defaultCode` lista, `acceso` encadenado (`a.b().c[0].d()`), tildes/ñ en `ID` y escapes.
   - `PigLatinCustomVisitor`: soporte a `DeclBooleanoCorto`, `DeclArreglo` multidimensional, `ExprUnario`, `<<;` en `NodoLlamada`, `acceso` encadenado y escapes.
   - Ajustes de soporte: `OperacionUnaria` (`+` y validación numérica en `-`), `Imprimir` (`expresion == null`), `ValidadorTipos` (`float`), `DefinicionClase` (`tipoObjetoRetorno` en firmas de métodos + `paquete`), `DefinicionMetodo` (`esOverride`, `retornaArreglo`), `ResaltadorSintactico` (tokens actualizados) y `pom.xml` (espacios antes de `<?xml`).
6. **Auditoría y corrección de nodos AST:**
   - Creado `InstanciaEstructura.java` (literales `{...}` heterogéneos para estructuras `.y`/`.pig`, auto-resueltos como `ArregloLiteral` si el destino es arreglo).
   - Conectado `.length` vía `AccesoPropiedad` → `AccesoLongitud` (corregido orden `esArreglo` antes de `CADENA` y lectura de `Heap[base + 1]`).
   - Corregido polimorfismo y layout en Heap: slot `0` = ID runtime en `DefinicionClase`/`InstanciaObjeto`/`LlamadaMetodo`/`Call3DPolimorfica` (despacho a todas las subclases), atributos en offsets `1..N` sin sobrescritura de `entornoClase.offset`, pre-registro de firmas de métodos y validación de `@Override`.
   - Corregidos bugs críticos en `Asignacion` (`esDestino` restaurado + `destinoLectura` separado en `+=`), `ArregloLiteral` (evaluar elementos antes de escribir en `H`), `InstanciaArreglo` (`tipoObjeto`), `InstanciaObjeto` (clases sin constructor + inicializadores de atributos + validación de argumentos), `LlamadaFuncion` (métodos implícitos sin `this.` y `this(...)`), `DefinicionMetodo` (`param.esArreglo` + retorno arreglo), `OperadorTernario`, `NodoHacerMientras`, `NodoIncrementoDecremento`, `NodoRetornar`, `NodoSwitch` y `NodoContinue`.
   - `mvn -o clean test-compile` (97 clases) y 9 suites de `CompilerTest` pasan al 100%.
7. **Funcionalidades OOP de Proyecto 2 completadas:**
   - **Sobrecarga de métodos y constructores:** firmas únicas (`nombre__T1_T2`, `ValidadorAcceso`), resolución en 2 pasadas (exacta → compatible/upcasting), detección de firmas duplicadas, `@Override` por firma exacta, etiquetas C3D/RISC-V únicas y soporte a `this(...)` sobrecargado.
   - **Encapsulamiento (`public`/`protected`/`default`/`private`):** `Simbolo` guarda `clasePropietaria` y `paquete`; `ValidadorAcceso.puedeAccederMiembro` valida atributos (`AccesoPropiedad`/`AccesoVariable`), métodos (`LlamadaMetodo`) y constructores (`InstanciaObjeto`).
   - **Resolución de módulos (`ResolutorModulos.java` + `InterfazIDE.java`):** imports transitivos `.z` → `.z`, comodines `.*`, auto-resolución de padres del mismo paquete, ordenamiento topológico por herencia (con detección de ciclos) y corrección del orden de `BaseErrorListener` en el IDE.
8. **Correcciones de C3D (`salida_c3d.c`) y RISC-V (`TraductorRiscV.java`):**
   - **RISC-V:** carga de literales flotantes en IEEE-754 hex (`Float.floatToRawIntBits`), modo flotante en `OperacionBinaria3D` (`fadd.s`/`fsub.s`/`fmul.s`/`fdiv.s`/`feq.s`/`flt.s`/`fle.s`) y `Condicional3D`, promoción implícita `int → float` (`Casteo3D`) en operaciones/declaraciones/asignaciones/retornos/unario `-`/`++`/`--`, offsets `> 2047` en `Temporales` vía `s11`, reemplazo de `sgt` por `slt`, salto `j inicio_main` condicional, y rutinas `__rt_append_{str,int,float,char,bool}` para `Concat3D`.
   - **C3D válido en C:** funciones emitidas como `void nombre() { ... }` con prototipos adelantados, `int main()`, helpers `__print_str`/`__append_*`, casts `(int)` en `%`, `printf` y `scanf`, y despacho polimórfico C (`if / else if`) en `Call3DPolimorfica`.
9. **IDE actualizado con Cuartetas y Ejecución C / RISC-V:**
   - `FormateadorCuartetas.java`: tabla formal (`# | Operador | Arg 1 | Arg 2 | Resultado | Código C3D`) y exportación a `salida_cuartetas.txt`.
   - `EjecutorCodigo.java`: compilación y ejecución de C (`gcc`/`clang`), ejecución headless de RISC-V (`java -jar rars.jar nc sm`) y apertura en RARS GUI, con autodetección, rutas configurables persistentes (`Preferences`), `stdin`, timeout (15s) y botón detener.
   - `InterfazIDE.java`: `SplitPane` vertical con 5 pestañas inferiores (**Consola + stdin**, **Cuartetas**, **Código C**, **RISC-V**, **Errores**), tabla de símbolos ampliada (`Paquete`/`Firma`) y botones `Compilar`, `Ejecutar C`, `Ejecutar RISC-V`, `Abrir RARS` y `Detener`.

## 6. Requisitos externos para ejecutar desde el IDE
- **Ejecutar C:** tener `gcc` o `clang` (ej. MSYS2/MinGW-w64) en PATH o configurado en *Configuración → Configurar ruta de gcc/clang...*
- **Ejecutar RISC-V:** tener `rars.jar` (TheThirdOne/rars) en la carpeta del proyecto/`lib/`/`Downloads` o configurado en *Configuración → Configurar ruta de RARS (.jar)...*
