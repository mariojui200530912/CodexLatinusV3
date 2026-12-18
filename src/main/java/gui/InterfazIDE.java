package gui;

import ast.Instruccion;
import generador.EjecutorCodigo;
import generador.FormateadorCuartetas;
import generador.GeneradorC3D;
import generador.TraductorC;
import generador.TraductorRiscV;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.DirectoryChooser;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class InterfazIDE extends Application {

    private TabPane gestorPestanas;
    private TreeView<File> arbolArchivos;
    private Stage escenarioPrincipal;

    // Panel inferior de salidas
    private TabPane panelSalidas;
    private Tab tabConsola;
    private Tab tabCuartetas;
    private Tab tabCodigoC;
    private Tab tabRiscV;
    private Tab tabErrores;

    private TextArea consola;
    private PanelTextoBuscable panelConsolaBuscable;
    private TextField campoStdin;
    private Button btnEnviarStdin;
    private int limiteSalidaConsola = 0;
    private boolean ejecutandoInteractivo = false;

    private final ObservableList<String[]> datosCuartetas = FXCollections.observableArrayList();
    private FilteredList<String[]> cuartetasFiltradas;
    private TableView<String[]> tablaCuartetas;
    private TextField filtroCuartetas;

    private TextArea visorCodigoC;
    private PanelTextoBuscable panelCodigoCBuscable;

    private TextArea visorRiscV;
    private PanelTextoBuscable panelRiscVBuscable;

    private TableView<String[]> tablaErrores;

    // Barra de estado global
    private Label lblEstadoGlobal;
    private Label lblHerramientas;

    // Botones e ítems de menú
    private Button btnCompilar;
    private Button btnEjecutarC;
    private Button btnEjecutarRiscV;
    private Button btnAbrirRars;
    private Button btnDetener;

    private MenuItem itemCompilar;
    private MenuItem itemEjecutarC;
    private MenuItem itemEjecutarRiscV;
    private MenuItem itemAbrirRars;
    private MenuItem itemDetener;

    // Estado de compilación y ejecución
    private semantico.TablaSimbolos entornoGlobalActual;
    private File ultimoArchivoC;
    private File ultimoArchivoRiscV;
    private File ultimoDirectorioRaiz;
    private final EjecutorCodigo ejecutor = new EjecutorCodigo();

    @Override
    public void start(Stage primaryStage) {
        this.escenarioPrincipal = primaryStage;
        BorderPane root = new BorderPane();

        gestorPestanas = new TabPane();
        gestorPestanas.setTabClosingPolicy(TabPane.TabClosingPolicy.ALL_TABS);

        // --- SIDEBAR IZQUIERDO (Explorador de archivos) ---
        VBox sidebar = construirSidebar();

        // --- MENÚ Y TOOLBAR ---
        MenuBar menuBar = construirMenuBar();
        ToolBar toolBar = construirToolBar();
        VBox panelSuperior = new VBox(menuBar, toolBar);

        // --- PANEL INFERIOR DE SALIDAS ---
        panelSalidas = construirPanelSalidas();

        SplitPane centroDividido = new SplitPane(gestorPestanas, panelSalidas);
        centroDividido.setOrientation(Orientation.VERTICAL);
        centroDividido.setDividerPositions(0.56);

        // --- BARRA DE ESTADO GLOBAL ---
        HBox barraEstadoGlobal = construirBarraEstadoGlobal();

        // Eventos del árbol y pestañas
        arbolArchivos.getSelectionModel().selectedItemProperty().addListener((obs, viejoNodo, nuevoNodo) -> {
            if (nuevoNodo != null) {
                File archivoSeleccionado = nuevoNodo.getValue();
                if (archivoSeleccionado.isFile()) {
                    abrirArchivoEnPestana(archivoSeleccionado);
                }
            }
        });

        gestorPestanas.getSelectionModel().selectedItemProperty().addListener((obs, viejaPestana, nuevaPestana) -> {
            actualizarEstadoBotones(nuevaPestana);
        });

        root.setTop(panelSuperior);
        root.setLeft(sidebar);
        root.setCenter(centroDividido);
        root.setBottom(barraEstadoGlobal);

        Scene scene = new Scene(root, 1280, 820);
        aplicarTemaOscuro(scene);

        // Atajos de teclado globales
        scene.getAccelerators().put(
                new KeyCodeCombination(KeyCode.F, KeyCombination.CONTROL_DOWN),
                this::abrirBuscadorActivo
        );
        scene.getAccelerators().put(
                new KeyCodeCombination(KeyCode.S, KeyCombination.CONTROL_DOWN),
                this::guardarArchivoActual
        );

        primaryStage.setTitle("CodexLatinus IDE — Compilador Multi-Lenguaje (Cuartetas / C / RISC-V)");
        primaryStage.setScene(scene);
        primaryStage.setOnCloseRequest(e -> ejecutor.detenerProcesoActual());
        primaryStage.show();

        actualizarEstadoBotones(null);
        actualizarIndicadorHerramientas();
    }

    private void aplicarTemaOscuro(Scene scene) {
        if (getClass().getResource("/estilos.css") != null) {
            scene.getStylesheets().add(getClass().getResource("/estilos.css").toExternalForm());
        }
    }

    private VBox construirSidebar() {
        Label lblTitulo = new Label("EXPLORADOR");
        lblTitulo.getStyleClass().add("sidebar-title");

        Region esp = new Region();
        HBox.setHgrow(esp, Priority.ALWAYS);

        Button btnAbrir = new Button("📂");
        btnAbrir.getStyleClass().add("btn-compact");
        btnAbrir.setTooltip(new Tooltip("Abrir carpeta de proyecto"));
        btnAbrir.setOnAction(e -> abrirCarpeta());

        Button btnRefrescar = new Button("↻");
        btnRefrescar.getStyleClass().add("btn-compact");
        btnRefrescar.setTooltip(new Tooltip("Refrescar archivos"));
        btnRefrescar.setOnAction(e -> refrescarArbol());

        HBox cabecera = new HBox(4, lblTitulo, esp, btnAbrir, btnRefrescar);
        cabecera.setAlignment(Pos.CENTER_LEFT);
        cabecera.getStyleClass().add("sidebar-header");

        arbolArchivos = new TreeView<>();
        arbolArchivos.setPrefWidth(240);
        VBox.setVgrow(arbolArchivos, Priority.ALWAYS);
        configurarAparienciaArbol(arbolArchivos);

        VBox sidebar = new VBox(cabecera, arbolArchivos);
        sidebar.setPrefWidth(240);
        return sidebar;
    }

    private MenuBar construirMenuBar() {
        MenuBar menuBar = new MenuBar();

        Menu menuArchivo = new Menu("Archivo");
        MenuItem itemNuevo = new MenuItem("Nuevo Archivo...");
        MenuItem itemAbrirCarpeta = new MenuItem("Abrir Carpeta...");
        MenuItem itemGuardar = new MenuItem("Guardar  (Ctrl+S)");
        MenuItem itemDescargar = new MenuItem("Descargar (Guardar Como...)");

        itemNuevo.setOnAction(e -> crearNuevoArchivo());
        itemAbrirCarpeta.setOnAction(e -> abrirCarpeta());
        itemGuardar.setOnAction(e -> guardarArchivoActual());
        itemDescargar.setOnAction(e -> descargarArchivo());
        menuArchivo.getItems().addAll(itemNuevo, itemAbrirCarpeta, new SeparatorMenuItem(), itemGuardar, itemDescargar);

        Menu menuEditar = new Menu("Editar");
        MenuItem itemBuscar = new MenuItem("Buscar en editor  (Ctrl+F)");
        MenuItem itemBuscarSalida = new MenuItem("Buscar en panel de salida");
        itemBuscar.setOnAction(e -> abrirBuscadorEditor());
        itemBuscarSalida.setOnAction(e -> abrirBuscadorPanelSalida());
        menuEditar.getItems().addAll(itemBuscar, itemBuscarSalida);

        Menu menuEjecutar = new Menu("Ejecutar");
        itemCompilar = new MenuItem("Compilar (.pig → Cuartetas / C / RISC-V)");
        itemEjecutarC = new MenuItem("Compilar y Ejecutar C (gcc)");
        itemEjecutarRiscV = new MenuItem("Ejecutar RISC-V en Consola (RARS)");
        itemAbrirRars = new MenuItem("Abrir RISC-V en RARS GUI");
        itemDetener = new MenuItem("Detener Ejecución");

        itemCompilar.setOnAction(e -> compilarCodigo());
        itemEjecutarC.setOnAction(e -> ejecutarCodigoC());
        itemEjecutarRiscV.setOnAction(e -> ejecutarCodigoRiscV());
        itemAbrirRars.setOnAction(e -> abrirEnRarsGui());
        itemDetener.setOnAction(e -> detenerEjecucion());

        menuEjecutar.getItems().addAll(
                itemCompilar,
                new SeparatorMenuItem(),
                itemEjecutarC,
                itemEjecutarRiscV,
                itemAbrirRars,
                new SeparatorMenuItem(),
                itemDetener
        );

        Menu menuVer = new Menu("Ver");
        MenuItem itemTablaSimbolos = new MenuItem("Tabla de Símbolos");
        MenuItem itemTablaTipos = new MenuItem("Tabla de Tipos");
        itemTablaSimbolos.setOnAction(e -> mostrarTablaSimbolos());
        itemTablaTipos.setOnAction(e -> mostrarTablaTipos());
        menuVer.getItems().addAll(itemTablaSimbolos, itemTablaTipos);

        Menu menuConfig = new Menu("Configuración");
        MenuItem itemConfigGcc = new MenuItem("Configurar ruta de gcc/clang...");
        MenuItem itemConfigRars = new MenuItem("Configurar ruta de RARS (.jar)...");
        itemConfigGcc.setOnAction(e -> configurarRutaGcc());
        itemConfigRars.setOnAction(e -> configurarRutaRars());
        menuConfig.getItems().addAll(itemConfigGcc, itemConfigRars);

        menuBar.getMenus().addAll(menuArchivo, menuEditar, menuEjecutar, menuVer, menuConfig);
        return menuBar;
    }

    private ToolBar construirToolBar() {
        btnCompilar = new Button("▶ Compilar (.pig)");
        btnCompilar.getStyleClass().add("btn-compile");
        btnCompilar.setOnAction(e -> compilarCodigo());

        btnEjecutarC = new Button("⚙ Ejecutar C");
        btnEjecutarC.getStyleClass().add("btn-run-c");
        btnEjecutarC.setOnAction(e -> ejecutarCodigoC());

        btnEjecutarRiscV = new Button("🚀 Ejecutar RISC-V");
        btnEjecutarRiscV.getStyleClass().add("btn-run-riscv");
        btnEjecutarRiscV.setOnAction(e -> ejecutarCodigoRiscV());

        btnAbrirRars = new Button("🖥 RARS GUI");
        btnAbrirRars.setOnAction(e -> abrirEnRarsGui());

        btnDetener = new Button("⏹ Detener");
        btnDetener.getStyleClass().add("btn-stop");
        btnDetener.setDisable(true);
        btnDetener.setOnAction(e -> detenerEjecucion());

        Region esp = new Region();
        HBox.setHgrow(esp, Priority.ALWAYS);

        Button btnBuscar = new Button("🔍 Buscar (Ctrl+F)");
        btnBuscar.setOnAction(e -> abrirBuscadorActivo());

        Button btnSimbolos = new Button("📊 Símbolos");
        btnSimbolos.setOnAction(e -> mostrarTablaSimbolos());

        Button btnTipos = new Button("🧬 Tipos");
        btnTipos.setOnAction(e -> mostrarTablaTipos());

        return new ToolBar(
                btnCompilar,
                new Separator(),
                btnEjecutarC,
                btnEjecutarRiscV,
                btnAbrirRars,
                new Separator(),
                btnDetener,
                esp,
                btnBuscar,
                btnSimbolos,
                btnTipos
        );
    }

    private TabPane construirPanelSalidas() {
        TabPane tabs = new TabPane();
        tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        // 1. Consola interactiva en vivo + barra de entrada
        consola = new TextArea();
        consola.setEditable(false);
        consola.getStyleClass().add("console-area");
        configurarConsolaInteractiva();
        panelConsolaBuscable = new PanelTextoBuscable(consola, "Buscar en la consola...", true);

        Label lblStdin = new Label(">");
        lblStdin.setStyle("-fx-text-fill: #4ade80; -fx-font-family: 'Consolas'; -fx-font-weight: bold; -fx-font-size: 14px;");

        campoStdin = new TextField();
        campoStdin.setPromptText("Inicia 'Ejecutar C' o 'Ejecutar RISC-V' para interactuar en vivo...");
        campoStdin.setDisable(true);
        campoStdin.setOnAction(e -> enviarDesdeCampoInteractivo());
        HBox.setHgrow(campoStdin, Priority.ALWAYS);

        btnEnviarStdin = new Button("Enviar ↵");
        btnEnviarStdin.getStyleClass().addAll("btn-compact", "btn-compile");
        btnEnviarStdin.setDisable(true);
        btnEnviarStdin.setOnAction(e -> enviarDesdeCampoInteractivo());

        Button btnLimpiar = new Button("Limpiar");
        btnLimpiar.getStyleClass().add("btn-compact");
        btnLimpiar.setOnAction(e -> {
            consola.clear();
            limiteSalidaConsola = 0;
        });

        HBox barraStdin = new HBox(8, lblStdin, campoStdin, btnEnviarStdin, btnLimpiar);
        barraStdin.setAlignment(Pos.CENTER_LEFT);
        barraStdin.setPadding(new Insets(5, 10, 5, 10));
        barraStdin.getStyleClass().add("search-bar");

        BorderPane panelConsola = new BorderPane(panelConsolaBuscable);
        panelConsola.setBottom(barraStdin);
        tabConsola = new Tab("Consola / Ejecución", panelConsola);

        // 2. Tabla de Cuartetas con filtro instantáneo
        cuartetasFiltradas = new FilteredList<>(datosCuartetas, fila -> true);
        tablaCuartetas = crearTablaColumnas(
                new String[]{"#", "Operador", "Arg 1", "Arg 2", "Resultado", "Instrucción C3D"},
                new int[]{55, 130, 140, 140, 140, 420}
        );
        tablaCuartetas.setItems(cuartetasFiltradas);

        filtroCuartetas = new TextField();
        filtroCuartetas.setPromptText("Filtrar cuartetas por operador, temporal (t0), etiqueta (L1) o C3D...");
        HBox.setHgrow(filtroCuartetas, Priority.ALWAYS);
        Label lblConteoFiltro = new Label("");
        lblConteoFiltro.getStyleClass().add("search-count");

        filtroCuartetas.textProperty().addListener((obs, o, texto) -> {
            String q = texto == null ? "" : texto.trim().toLowerCase();
            cuartetasFiltradas.setPredicate(fila -> {
                if (q.isEmpty()) return true;
                for (String celda : fila) {
                    if (celda != null && celda.toLowerCase().contains(q)) return true;
                }
                return false;
            });
            lblConteoFiltro.setText(q.isEmpty() ? "" : (cuartetasFiltradas.size() + " de " + datosCuartetas.size()));
        });

        HBox barraFiltroCuartetas = new HBox(8, new Label("🔍"), filtroCuartetas, lblConteoFiltro);
        barraFiltroCuartetas.getStyleClass().add("search-bar");

        BorderPane panelCuartetas = new BorderPane(tablaCuartetas);
        panelCuartetas.setTop(barraFiltroCuartetas);
        tabCuartetas = new Tab("Cuartetas (0)", panelCuartetas);

        // 3. Visor Código C con buscador y botón copiar
        visorCodigoC = new TextArea();
        visorCodigoC.setEditable(false);
        visorCodigoC.getStyleClass().add("code-c-area");
        panelCodigoCBuscable = new PanelTextoBuscable(visorCodigoC, "Buscar en salida_c3d.c...", true);
        tabCodigoC = new Tab("Código C (salida_c3d.c)", panelCodigoCBuscable);

        // 4. Visor Ensamblador RISC-V con buscador y botón copiar
        visorRiscV = new TextArea();
        visorRiscV.setEditable(false);
        visorRiscV.getStyleClass().add("code-riscv-area");
        panelRiscVBuscable = new PanelTextoBuscable(visorRiscV, "Buscar en salida_riscv.s...", true);
        tabRiscV = new Tab("RISC-V (salida_riscv.s)", panelRiscVBuscable);

        // 5. Tabla de Errores
        tablaErrores = crearTablaColumnas(
                new String[]{"Archivo", "Tipo", "Línea", "Columna", "Descripción"},
                new int[]{150, 115, 65, 75, 620}
        );
        tabErrores = new Tab("Errores (0)", tablaErrores);

        tabs.getTabs().addAll(tabConsola, tabCuartetas, tabCodigoC, tabRiscV, tabErrores);
        return tabs;
    }

    private HBox construirBarraEstadoGlobal() {
        lblEstadoGlobal = new Label("Listo — Abre una carpeta o archivo .pig para compilar.");
        lblHerramientas = new Label("");
        Region esp = new Region();
        HBox.setHgrow(esp, Priority.ALWAYS);

        HBox barra = new HBox(12, lblEstadoGlobal, esp, lblHerramientas);
        barra.setAlignment(Pos.CENTER_LEFT);
        barra.getStyleClass().add("status-bar");
        return barra;
    }

    private void actualizarIndicadorHerramientas() {
        Thread t = new Thread(() -> {
            String gcc = ejecutor.detectarCompiladorC();
            File rars = ejecutor.detectarRarsJar(ultimoDirectorioRaiz);
            String estadoGcc = (gcc != null) ? "C: ✔" : "C: sin configurar";
            String estadoRars = (rars != null) ? "RARS: ✔" : "RARS: sin configurar";
            Platform.runLater(() -> lblHerramientas.setText(estadoGcc + "   |   " + estadoRars));
        }, "Codex-Check-Tools");
        t.setDaemon(true);
        t.start();
    }

    private TableView<String[]> crearTablaColumnas(String[] nombres, int[] anchos) {
        TableView<String[]> tabla = new TableView<>();
        for (int i = 0; i < nombres.length; i++) {
            final int colIdx = i;
            TableColumn<String[], String> col = new TableColumn<>(nombres[i]);
            col.setCellValueFactory(data -> new SimpleStringProperty(
                    colIdx < data.getValue().length ? data.getValue()[colIdx] : ""
            ));
            col.setPrefWidth(anchos[i]);
            tabla.getColumns().add(col);
        }
        return tabla;
    }

    // =========================================================================
    // BUSCADOR (Ctrl+F)
    // =========================================================================

    private void abrirBuscadorActivo() {
        javafx.scene.Node foco = (escenarioPrincipal != null && escenarioPrincipal.getScene() != null)
                ? escenarioPrincipal.getScene().getFocusOwner()
                : null;
        if (esDescendienteDe(foco, panelSalidas)) {
            abrirBuscadorPanelSalida();
            return;
        }
        EditorCodigoNativo editor = obtenerEditorActivo();
        if (editor != null) {
            editor.mostrarBuscador();
        } else {
            abrirBuscadorPanelSalida();
        }
    }

    private boolean esDescendienteDe(javafx.scene.Node nodo, javafx.scene.Node contenedor) {
        javafx.scene.Node actual = nodo;
        while (actual != null) {
            if (actual == contenedor) return true;
            actual = actual.getParent();
        }
        return false;
    }

    private void abrirBuscadorEditor() {
        EditorCodigoNativo editor = obtenerEditorActivo();
        if (editor != null) {
            editor.mostrarBuscador();
        }
    }

    private void abrirBuscadorPanelSalida() {
        Tab sel = panelSalidas.getSelectionModel().getSelectedItem();
        if (sel == tabCodigoC) {
            panelCodigoCBuscable.enfocarBuscador();
        } else if (sel == tabRiscV) {
            panelRiscVBuscable.enfocarBuscador();
        } else if (sel == tabCuartetas) {
            filtroCuartetas.requestFocus();
            filtroCuartetas.selectAll();
        } else {
            panelSalidas.getSelectionModel().select(tabConsola);
            panelConsolaBuscable.enfocarBuscador();
        }
    }

    // =========================================================================
    // COMPILACIÓN (.pig -> Cuartetas, C3D y RISC-V)
    // =========================================================================

    private void compilarCodigo() {
        EditorCodigoNativo editor = obtenerEditorActivo();
        if (editor == null) {
            consola.appendText("⚠ Abre el archivo principal (.pig) para compilar.\n");
            return;
        }

        Tab pestanaActiva = gestorPestanas.getSelectionModel().getSelectedItem();
        String rutaArchivoPrincipal = (String) pestanaActiva.getUserData();

        if (rutaArchivoPrincipal == null || !rutaArchivoPrincipal.toLowerCase().endsWith(".pig")) {
            consola.appendText("✖ ERROR DE EJECUCIÓN: El punto de entrada del programa debe ser un archivo PigLatin (.pig).\n");
            return;
        }

        guardarArchivoActual();

        File archivoPrincipal = new File(rutaArchivoPrincipal);
        File directorioRaiz = (arbolArchivos != null && arbolArchivos.getRoot() != null)
                ? arbolArchivos.getRoot().getValue()
                : archivoPrincipal.getParentFile();
        this.ultimoDirectorioRaiz = directorioRaiz;

        consola.clear();
        datosCuartetas.clear();
        filtroCuartetas.clear();
        tablaErrores.getItems().clear();
        visorCodigoC.clear();
        visorRiscV.clear();
        tabCuartetas.setText("Cuartetas (0)");
        tabErrores.setText("Errores (0)");
        panelSalidas.getSelectionModel().select(tabConsola);

        lblEstadoGlobal.setText("Compilando " + archivoPrincipal.getName() + "...");
        consola.appendText("--- INICIANDO COMPILACIÓN (RESOLVIENDO DEPENDENCIAS) ---\n");

        GeneradorC3D.getInstancia().limpiar();
        errores.GestorErrores.getInstancia().limpiarErrores();
        semantico.TablaTipos.getInstancia().reiniciar();
        this.entornoGlobalActual = null;

        List<Instruccion> astGlobal = semantico.ResolutorModulos.resolverProyecto(
                archivoPrincipal,
                directorioRaiz,
                msg -> consola.appendText(msg + "\n")
        );

        if (astGlobal == null || errores.GestorErrores.getInstancia().hayErrores()) {
            imprimirErrores();
            return;
        }

        semantico.TablaSimbolos entornoGlobal = new semantico.TablaSimbolos(null, "Global");
        this.entornoGlobalActual = entornoGlobal;

        // PASADA 1: Registrar Clases y Estructuras
        for (Instruccion inst : astGlobal) {
            if (inst instanceof ast.instrucciones.DefinicionClase) {
                if (inst.archivoOrigen != null) {
                    errores.GestorErrores.getInstancia().setArchivoActual(inst.archivoOrigen);
                }
                inst.generar(entornoGlobal);
            }
        }

        // C3D: Salto al main
        GeneradorC3D.getInstancia().agregarCuarteta(new cuartetas.SaltoIncondicional3D("inicio_main"));

        // PASADA 2: Generar cuerpo de funciones y métodos
        GeneradorC3D.getInstancia().iniciarGeneracionFuncion();
        for (Instruccion inst : astGlobal) {
            if (inst instanceof ast.instrucciones.DefinicionClase) {
                if (inst.archivoOrigen != null) {
                    errores.GestorErrores.getInstancia().setArchivoActual(inst.archivoOrigen);
                }
                ((ast.instrucciones.DefinicionClase) inst).generarCuerpoMetodos(entornoGlobal);
            } else if (inst instanceof ast.instrucciones.DefinicionFuncion
                    || inst instanceof ast.instrucciones.DefinicionMetodo) {
                if (inst.archivoOrigen != null) {
                    errores.GestorErrores.getInstancia().setArchivoActual(inst.archivoOrigen);
                }
                inst.generar(entornoGlobal);
            }
        }
        GeneradorC3D.getInstancia().finalizarGeneracionFuncion();

        // PASADA 3: Generar MAIN
        errores.GestorErrores.getInstancia().setArchivoActual(archivoPrincipal.getName());
        GeneradorC3D.getInstancia().agregarCuarteta(new cuartetas.DefinicionEtiqueta3D("inicio_main"));
        List<Instruccion> instruccionesMain = new ArrayList<>();
        for (Instruccion inst : astGlobal) {
            if (inst != null
                    && !(inst instanceof ast.instrucciones.DefinicionClase)
                    && !(inst instanceof ast.instrucciones.DefinicionFuncion)
                    && !(inst instanceof ast.instrucciones.DefinicionMetodo)
                    && !(inst instanceof ast.instrucciones.ImportarArchivo)) {
                instruccionesMain.add(inst);
                if (inst.archivoOrigen != null) {
                    errores.GestorErrores.getInstancia().setArchivoActual(inst.archivoOrigen);
                }
                inst.generar(entornoGlobal);
            }
        }
        errores.GestorErrores.getInstancia().setArchivoActual(archivoPrincipal.getName());
        semantico.AnalizadorFlujo.validarBloquePrincipal(instruccionesMain);

        if (errores.GestorErrores.getInstancia().hayErrores()) {
            imprimirErrores();
        } else {
            generarArchivosSalida(directorioRaiz);
        }
    }

    private void generarArchivosSalida(File directorioRaiz) {
        GeneradorC3D gen = GeneradorC3D.getInstancia();
        List<cuartetas.Cuarteta> cuartetas = gen.getCuartetas();
        List<String[]> filasCuartetas = FormateadorCuartetas.aTabla(cuartetas);
        String textoCuartetas = FormateadorCuartetas.obtenerTextoCuartetas(cuartetas);
        TraductorC traductorC = new TraductorC(gen.getContadorTemporales());
        String codigoC3D = traductorC.traducir(gen.getCodigoFunciones(), gen.getCodigoMain());
        TraductorRiscV traductorRiscV = new TraductorRiscV(gen.getContadorTemporales());
        String codigoRiscV = traductorRiscV.traducir(cuartetas);

        datosCuartetas.setAll(filasCuartetas);
        tabCuartetas.setText("Cuartetas (" + filasCuartetas.size() + ")");
        visorCodigoC.setText(codigoC3D);
        visorRiscV.setText(codigoRiscV);

        try {
            File archivoCuartetas = new File(directorioRaiz, "salida_cuartetas.txt");
            File archivoC = new File(directorioRaiz, "salida_c3d.c");
            File archivoRiscV = new File(directorioRaiz, "salida_riscv.s");

            Files.writeString(archivoCuartetas.toPath(), textoCuartetas);
            Files.writeString(archivoC.toPath(), codigoC3D);
            Files.writeString(archivoRiscV.toPath(), codigoRiscV);

            this.ultimoArchivoC = archivoC;
            this.ultimoArchivoRiscV = archivoRiscV;

            lblEstadoGlobal.setText("✔ Compilación exitosa — " + filasCuartetas.size() + " cuartetas generadas.");
            consola.appendText("✔ COMPILACIÓN EXITOSA.\n");
            consola.appendText("  • Cuartetas generadas: " + filasCuartetas.size() + " (" + archivoCuartetas.getName() + ")\n");
            consola.appendText("  • Código C guardado en: " + archivoC.getAbsolutePath() + "\n");
            consola.appendText("  • RISC-V guardado en:   " + archivoRiscV.getAbsolutePath() + "\n");
            consola.appendText("Usa '⚙ Ejecutar C' o '🚀 Ejecutar RISC-V' para correr el programa.\n");

            refrescarArbol();
            actualizarEstadoBotones(gestorPestanas.getSelectionModel().getSelectedItem());
        } catch (IOException e) {
            lblEstadoGlobal.setText("✖ Error al guardar archivos de salida.");
            consola.appendText("✖ Error al guardar archivos de salida: " + e.getMessage() + "\n");
        }
    }

    // =========================================================================
    // CONSOLA INTERACTIVA Y EJECUCIÓN EN VIVO (C y RISC-V)
    // =========================================================================

    private void configurarConsolaInteractiva() {
        consola.addEventFilter(javafx.scene.input.KeyEvent.KEY_PRESSED, e -> {
            if (!ejecutandoInteractivo) return;

            KeyCode code = e.getCode();
            if (e.isControlDown() || e.isAltDown() || e.isMetaDown()) {
                return; // Permitir copiar (Ctrl+C), seleccionar todo (Ctrl+A), etc.
            }

            if (code == KeyCode.ENTER) {
                e.consume();
                int inicio = Math.min(limiteSalidaConsola, consola.getLength());
                String linea = consola.getText().substring(inicio);
                consola.appendText("\n");
                limiteSalidaConsola = consola.getLength();
                consola.positionCaret(limiteSalidaConsola);
                ejecutor.enviarEntrada(linea);
            } else if (code == KeyCode.BACK_SPACE) {
                int selStart = consola.getSelection().getStart();
                int caret = consola.getCaretPosition();
                if (selStart < limiteSalidaConsola || (consola.getSelection().getLength() == 0 && caret <= limiteSalidaConsola)) {
                    e.consume();
                }
            } else if (code == KeyCode.DELETE) {
                if (consola.getSelection().getStart() < limiteSalidaConsola) {
                    e.consume();
                }
            }
        });

        consola.addEventFilter(javafx.scene.input.KeyEvent.KEY_TYPED, e -> {
            if (!ejecutandoInteractivo) return;
            String ch = e.getCharacter();
            if (ch == null || ch.isEmpty() || ch.charAt(0) < 32) return;
            if (consola.getCaretPosition() < limiteSalidaConsola || consola.getSelection().getStart() < limiteSalidaConsola) {
                consola.positionCaret(consola.getLength());
            }
        });
    }

    private void agregarSalidaConsola(String texto) {
        if (texto == null || texto.isEmpty()) return;
        consola.appendText(texto);
        limiteSalidaConsola = consola.getLength();
        consola.positionCaret(limiteSalidaConsola);
    }

    private void enviarDesdeCampoInteractivo() {
        if (!ejecutandoInteractivo) return;
        String linea = campoStdin.getText();
        campoStdin.clear();
        agregarSalidaConsola(linea + "\n");
        ejecutor.enviarEntrada(linea);
    }

    private void ejecutarCodigoC() {
        File archivoC = resolverArchivoObjetivo(".c", ultimoArchivoC);
        if (archivoC == null || !archivoC.isFile()) {
            agregarSalidaConsola("⚠ No hay archivo C disponible. Compila primero un archivo .pig o abre un archivo .c.\n");
            return;
        }
        panelSalidas.getSelectionModel().select(tabConsola);
        agregarSalidaConsola("\n");
        lblEstadoGlobal.setText("Ejecutando código C en vivo (" + archivoC.getName() + ")...");
        setEstadoEjecutando(true);
        ejecutor.compilarYEjecutarCInteractivo(
                archivoC,
                chunk -> Platform.runLater(() -> agregarSalidaConsola(chunk)),
                () -> Platform.runLater(() -> {
                    setEstadoEjecutando(false);
                    lblEstadoGlobal.setText("Ejecución C finalizada.");
                })
        );
    }

    private void ejecutarCodigoRiscV() {
        File archivoS = resolverArchivoObjetivo(".s", ultimoArchivoRiscV);
        if (archivoS == null || !archivoS.isFile()) {
            agregarSalidaConsola("⚠ No hay archivo RISC-V (.s) disponible. Compila primero un archivo .pig o abre un archivo .s.\n");
            return;
        }
        panelSalidas.getSelectionModel().select(tabConsola);
        agregarSalidaConsola("\n");
        lblEstadoGlobal.setText("Ejecutando RISC-V en vivo (" + archivoS.getName() + ")...");
        setEstadoEjecutando(true);
        ejecutor.ejecutarRiscVInteractivo(
                archivoS,
                ultimoDirectorioRaiz,
                chunk -> Platform.runLater(() -> agregarSalidaConsola(chunk)),
                () -> Platform.runLater(() -> {
                    setEstadoEjecutando(false);
                    lblEstadoGlobal.setText("Ejecución RISC-V finalizada.");
                })
        );
    }

    private void abrirEnRarsGui() {
        File archivoS = resolverArchivoObjetivo(".s", ultimoArchivoRiscV);
        panelSalidas.getSelectionModel().select(tabConsola);
        ejecutor.abrirEnRarsGui(
                archivoS,
                ultimoDirectorioRaiz,
                chunk -> Platform.runLater(() -> agregarSalidaConsola(chunk))
        );
    }

    private void detenerEjecucion() {
        ejecutor.detenerProcesoActual();
        agregarSalidaConsola("\n⏹ Ejecución detenida por el usuario.\n");
        lblEstadoGlobal.setText("Ejecución detenida.");
        setEstadoEjecutando(false);
    }

    private File resolverArchivoObjetivo(String extension, File ultimoGenerado) {
        Tab pestana = gestorPestanas.getSelectionModel().getSelectedItem();
        if (pestana != null && pestana.getUserData() != null) {
            String ruta = (String) pestana.getUserData();
            if (ruta.toLowerCase().endsWith(extension)) {
                guardarArchivoActual();
                return new File(ruta);
            }
        }
        return ultimoGenerado;
    }

    private void setEstadoEjecutando(boolean ejecutando) {
        this.ejecutandoInteractivo = ejecutando;
        consola.setEditable(ejecutando);
        campoStdin.setDisable(!ejecutando);
        btnEnviarStdin.setDisable(!ejecutando);
        btnDetener.setDisable(!ejecutando);
        itemDetener.setDisable(!ejecutando);

        if (ejecutando) {
            limiteSalidaConsola = consola.getLength();
            campoStdin.setPromptText("Escribe entrada y presiona Enter (o escribe directo en la consola)...");
            btnEjecutarC.setDisable(true);
            btnEjecutarRiscV.setDisable(true);
            itemEjecutarC.setDisable(true);
            itemEjecutarRiscV.setDisable(true);
            campoStdin.requestFocus();
        } else {
            campoStdin.clear();
            campoStdin.setPromptText("Inicia 'Ejecutar C' o 'Ejecutar RISC-V' para interactuar en vivo...");
            actualizarEstadoBotones(gestorPestanas.getSelectionModel().getSelectedItem());
        }
    }

    // =========================================================================
    // CONFIGURACIÓN DE RUTAS EXTERNAS (gcc / RARS)
    // =========================================================================

    private void configurarRutaGcc() {
        FileChooser fc = new FileChooser();
        fc.setTitle("Seleccionar ejecutable de gcc o clang");
        fc.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Ejecutables (*.exe)", "*.exe"),
                new FileChooser.ExtensionFilter("Todos los archivos", "*.*")
        );
        File elegido = fc.showOpenDialog(escenarioPrincipal);
        if (elegido != null) {
            ejecutor.setRutaCompiladorC(elegido.getAbsolutePath());
            consola.appendText("✔ Ruta de compilador C configurada: " + elegido.getAbsolutePath() + "\n");
            actualizarIndicadorHerramientas();
        }
    }

    private void configurarRutaRars() {
        FileChooser fc = new FileChooser();
        fc.setTitle("Seleccionar simulador RARS (rars.jar)");
        fc.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Archivo JAR (*.jar)", "*.jar"),
                new FileChooser.ExtensionFilter("Todos los archivos", "*.*")
        );
        File elegido = fc.showOpenDialog(escenarioPrincipal);
        if (elegido != null) {
            ejecutor.setRutaRarsJar(elegido.getAbsolutePath());
            consola.appendText("✔ Ruta de RARS configurada: " + elegido.getAbsolutePath() + "\n");
            actualizarIndicadorHerramientas();
        }
    }

    // =========================================================================
    // TABLA DE SÍMBOLOS Y ERRORES
    // =========================================================================

    private void mostrarTablaSimbolos() {
        if (entornoGlobalActual == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Debes compilar el código exitosamente primero para generar la tabla.");
            alert.show();
            return;
        }

        Stage stageTabla = new Stage();
        stageTabla.setTitle("Tabla de Símbolos (Memoria, Scopes y Paquetes)");

        ObservableList<String[]> datosSimbolos = FXCollections.observableArrayList();
        List<String[]> filas = new ArrayList<>();
        recolectarSimbolosRecursivo(entornoGlobalActual, filas);
        datosSimbolos.addAll(filas);

        FilteredList<String[]> filtrados = new FilteredList<>(datosSimbolos, f -> true);
        TableView<String[]> tablaUI = crearTablaColumnas(
                new String[]{"Entorno", "Identificador", "Firma", "Tipo", "Categoría", "Visibilidad", "Paquete", "Dir. Memoria", "Tamaño"},
                new int[]{140, 110, 160, 95, 90, 90, 100, 85, 70}
        );
        tablaUI.setItems(filtrados);

        TextField filtroSim = new TextField();
        filtroSim.setPromptText("Buscar símbolo por nombre, entorno, tipo o paquete...");
        HBox.setHgrow(filtroSim, Priority.ALWAYS);
        filtroSim.textProperty().addListener((obs, o, q) -> {
            String busq = q == null ? "" : q.trim().toLowerCase();
            filtrados.setPredicate(f -> {
                if (busq.isEmpty()) return true;
                for (String c : f) if (c != null && c.toLowerCase().contains(busq)) return true;
                return false;
            });
        });

        HBox barra = new HBox(8, new Label("🔍"), filtroSim);
        barra.getStyleClass().add("search-bar");

        BorderPane cont = new BorderPane(tablaUI);
        cont.setTop(barra);

        Scene scene = new Scene(cont, 1000, 540);
        aplicarTemaOscuro(scene);
        stageTabla.setScene(scene);
        stageTabla.show();
    }

    private void mostrarTablaTipos() {
        Stage stageTipos = new Stage();
        stageTipos.setTitle("Tabla de Tipos y Compatibilidad");

        // --- TAB 1: TIPOS REGISTRADOS (desde semantico.TablaTipos) ---
        ObservableList<String[]> datosTipos = FXCollections.observableArrayList(
                semantico.TablaTipos.getInstancia().aFilasTabla()
        );

        FilteredList<String[]> tiposFiltrados = new FilteredList<>(datosTipos, f -> true);
        TableView<String[]> tablaTipos = crearTablaColumnas(
                new String[]{"Tipo", "Categoría", "Equivalencias (.y / .z / .pig)", "Padre / Base", "Paquete", "Visibilidad", "Tamaño", "Peso", "Detalles / Miembros"},
                new int[]{125, 115, 220, 110, 95, 85, 115, 55, 240}
        );
        tablaTipos.setItems(tiposFiltrados);

        TextField filtroTipos = new TextField();
        filtroTipos.setPromptText("Buscar tipo por nombre, categoría, equivalencia o paquete...");
        HBox.setHgrow(filtroTipos, Priority.ALWAYS);
        filtroTipos.textProperty().addListener((obs, o, q) -> {
            String busq = q == null ? "" : q.trim().toLowerCase();
            tiposFiltrados.setPredicate(f -> {
                if (busq.isEmpty()) return true;
                for (String c : f) if (c != null && c.toLowerCase().contains(busq)) return true;
                return false;
            });
        });

        HBox barraFiltro = new HBox(8, new Label("🔍"), filtroTipos);
        barraFiltro.getStyleClass().add("search-bar");

        BorderPane panelTipos = new BorderPane(tablaTipos);
        panelTipos.setTop(barraFiltro);

        // --- TAB 2: MATRICES DE COMPATIBILIDAD (ValidadorTipos) ---
        semantico.TipoDato[] primitivos = {
                semantico.TipoDato.ENTERO,
                semantico.TipoDato.DECIMAL,
                semantico.TipoDato.BOOLEANO,
                semantico.TipoDato.CARACTER,
                semantico.TipoDato.CADENA
        };

        TableView<String[]> tablaSuma = construirMatrizTipos("Suma (+)", primitivos,
                (a, b) -> semantico.ValidadorTipos.operarSuma(a, b).toString());
        TableView<String[]> tablaArit = construirMatrizTipos("Aritmética (-, *, /, %)", primitivos,
                (a, b) -> semantico.ValidadorTipos.operarAritmetica(a, b).toString());
        TableView<String[]> tablaAsig = construirMatrizTipos("Asignación (Destino = Origen)", primitivos,
                (a, b) -> semantico.ValidadorTipos.validarAsignacion(a, b) ? "✔ Válido" : "✖ Error");

        VBox panelMatrices = new VBox(10,
                crearTituloSeccion("Matriz de Suma (+)"), tablaSuma,
                crearTituloSeccion("Matriz Aritmética (-, *, /, %)"), tablaArit,
                crearTituloSeccion("Matriz de Asignación (=)   [Además: OBJETO ← NULO y OBJETO ← Subclase son válidos]"), tablaAsig
        );
        panelMatrices.setPadding(new Insets(10));

        TabPane tabsTipos = new TabPane(
                new Tab("Tipos Registrados (" + datosTipos.size() + ")", panelTipos),
                new Tab("Matrices de Compatibilidad", panelMatrices)
        );
        tabsTipos.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        Scene scene = new Scene(tabsTipos, 1180, 620);
        aplicarTemaOscuro(scene);
        stageTipos.setScene(scene);
        stageTipos.show();
    }

    private Label crearTituloSeccion(String titulo) {
        Label lbl = new Label(titulo);
        lbl.setStyle("-fx-text-fill: #9cdcfe; -fx-font-weight: bold; -fx-font-size: 13px;");
        return lbl;
    }

    private TableView<String[]> construirMatrizTipos(String esquina, semantico.TipoDato[] tipos,
                                                     java.util.function.BiFunction<semantico.TipoDato, semantico.TipoDato, String> eval) {
        String[] headers = new String[tipos.length + 1];
        int[] anchos = new int[tipos.length + 1];
        headers[0] = esquina;
        anchos[0] = 190;
        for (int i = 0; i < tipos.length; i++) {
            headers[i + 1] = tipos[i].toString();
            anchos[i + 1] = 150;
        }
        TableView<String[]> tabla = crearTablaColumnas(headers, anchos);
        tabla.setPrefHeight(175);
        for (semantico.TipoDato filaTipo : tipos) {
            String[] fila = new String[tipos.length + 1];
            fila[0] = filaTipo.toString();
            for (int j = 0; j < tipos.length; j++) {
                fila[j + 1] = eval.apply(filaTipo, tipos[j]);
            }
            tabla.getItems().add(fila);
        }
        return tabla;
    }

    private void recolectarSimbolosRecursivo(semantico.TablaSimbolos entorno, List<String[]> filas) {
        for (semantico.Simbolo sim : entorno.tabla.values()) {
            filas.add(new String[]{
                    entorno.nombreEntorno,
                    sim.id,
                    sim.firmaMetodo != null ? sim.firmaMetodo : sim.id,
                    sim.tipo,
                    sim.categoria,
                    sim.visibilidad,
                    sim.paquete != null ? sim.paquete : "",
                    String.valueOf(sim.direccionMemoria),
                    String.valueOf(sim.tamano)
            });
        }
        for (semantico.TablaSimbolos hijo : entorno.hijos) {
            recolectarSimbolosRecursivo(hijo, filas);
        }
    }

    private void imprimirErrores() {
        List<errores.ErrorCompilacion> lista = errores.GestorErrores.getInstancia().getListaErrores();
        List<String[]> filas = new ArrayList<>();
        lblEstadoGlobal.setText("✖ Compilación fallida — " + lista.size() + " errores encontrados.");
        consola.appendText("⚠ SE ENCONTRARON " + lista.size() + " ERRORES DE COMPILACIÓN:\n");
        for (errores.ErrorCompilacion error : lista) {
            consola.appendText("  • " + error.toString() + "\n");
            filas.add(new String[]{
                    error.getArchivo() != null ? error.getArchivo() : "",
                    error.getTipo() != null ? error.getTipo().toString() : "",
                    String.valueOf(error.getLinea()),
                    String.valueOf(error.getColumna()),
                    error.getDescripcion() != null ? error.getDescripcion() : ""
            });
        }
        tablaErrores.getItems().setAll(filas);
        tabErrores.setText("Errores (" + filas.size() + ")");
        panelSalidas.getSelectionModel().select(tabErrores);
    }

    // =========================================================================
    // GESTIÓN DE ARCHIVOS Y PESTAÑAS
    // =========================================================================

    private void actualizarEstadoBotones(Tab pestana) {
        String ruta = (pestana != null && pestana.getUserData() != null) ? ((String) pestana.getUserData()).toLowerCase() : "";
        boolean esPig = ruta.endsWith(".pig");
        boolean tieneC = ruta.endsWith(".c") || (ultimoArchivoC != null && ultimoArchivoC.isFile());
        boolean tieneS = ruta.endsWith(".s") || (ultimoArchivoRiscV != null && ultimoArchivoRiscV.isFile());

        btnCompilar.setDisable(!esPig);
        itemCompilar.setDisable(!esPig);

        btnEjecutarC.setDisable(!tieneC);
        itemEjecutarC.setDisable(!tieneC);

        btnEjecutarRiscV.setDisable(!tieneS);
        itemEjecutarRiscV.setDisable(!tieneS);
        btnAbrirRars.setDisable(!tieneS);
        itemAbrirRars.setDisable(!tieneS);
    }

    private void crearNuevoArchivo() {
        EditorCodigoNativo nuevoEditor = new EditorCodigoNativo();
        nuevoEditor.setTipoLenguaje("piglatin");
        Tab nuevaPestana = new Tab("sin_titulo.pig");
        nuevaPestana.setContent(nuevoEditor);
        gestorPestanas.getTabs().add(nuevaPestana);
        gestorPestanas.getSelectionModel().select(nuevaPestana);
    }

    private void guardarArchivoActual() {
        Tab pestanaActiva = gestorPestanas.getSelectionModel().getSelectedItem();
        if (pestanaActiva != null && pestanaActiva.getUserData() != null
                && pestanaActiva.getContent() instanceof EditorCodigoNativo) {
            String rutaArchivo = (String) pestanaActiva.getUserData();
            File archivo = new File(rutaArchivo);
            EditorCodigoNativo editor = (EditorCodigoNativo) pestanaActiva.getContent();

            try {
                Files.writeString(archivo.toPath(), editor.getText());
                lblEstadoGlobal.setText("✔ Guardado: " + archivo.getName());
            } catch (IOException ex) {
                consola.appendText("✖ Error al guardar el archivo: " + ex.getMessage() + "\n");
            }
        } else if (pestanaActiva != null) {
            descargarArchivo();
        }
    }

    private void descargarArchivo() {
        EditorCodigoNativo editor = obtenerEditorActivo();
        if (editor != null) {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Descargar / Guardar Como");
            fileChooser.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("Archivos PigLatin (*.pig)", "*.pig"),
                    new FileChooser.ExtensionFilter("Archivos Zetariano (*.z)", "*.z"),
                    new FileChooser.ExtensionFilter("Archivos Lenguaje Y (*.y)", "*.y"),
                    new FileChooser.ExtensionFilter("Archivos C (*.c)", "*.c"),
                    new FileChooser.ExtensionFilter("Archivos RISC-V (*.s)", "*.s"),
                    new FileChooser.ExtensionFilter("Todos los Archivos", "*.*")
            );

            File archivoDestino = fileChooser.showSaveDialog(escenarioPrincipal);

            if (archivoDestino != null) {
                try {
                    Files.writeString(archivoDestino.toPath(), editor.getText());
                    consola.appendText("✔ Archivo guardado en: " + archivoDestino.getAbsolutePath() + "\n");
                    Tab pestanaActiva = gestorPestanas.getSelectionModel().getSelectedItem();
                    pestanaActiva.setText(archivoDestino.getName());
                    pestanaActiva.setUserData(archivoDestino.getAbsolutePath());
                    aplicarLenguajeSegunNombre(editor, archivoDestino.getName());
                    actualizarEstadoBotones(pestanaActiva);
                    refrescarArbol();
                } catch (IOException ex) {
                    consola.appendText("✖ Error al guardar el archivo: " + ex.getMessage() + "\n");
                }
            }
        } else {
            consola.appendText("⚠ No hay ningún editor abierto para guardar.\n");
        }
    }

    private void aplicarLenguajeSegunNombre(EditorCodigoNativo editor, String nombreArchivo) {
        String lower = nombreArchivo.toLowerCase();
        if (lower.endsWith(".z")) editor.setTipoLenguaje("zetariano");
        else if (lower.endsWith(".pig")) editor.setTipoLenguaje("piglatin");
        else if (lower.endsWith(".y")) editor.setTipoLenguaje("y");
        else editor.setTipoLenguaje("texto_plano");
    }

    private void abrirCarpeta() {
        DirectoryChooser directoryChooser = new DirectoryChooser();
        directoryChooser.setTitle("Seleccionar Carpeta de Trabajo");
        File directorioSeleccionado = directoryChooser.showDialog(escenarioPrincipal);

        if (directorioSeleccionado != null) {
            this.ultimoDirectorioRaiz = directorioSeleccionado;
            cargarDirectorioEnArbol(directorioSeleccionado, arbolArchivos);
            lblEstadoGlobal.setText("Carpeta abierta: " + directorioSeleccionado.getName());
            consola.appendText("Carpeta abierta: " + directorioSeleccionado.getAbsolutePath() + "\n");
            actualizarIndicadorHerramientas();
        }
    }

    private void abrirArchivoEnPestana(File archivo) {
        String rutaAbsoluta = archivo.getAbsolutePath();

        for (Tab pestana : gestorPestanas.getTabs()) {
            if (pestana.getUserData() != null && pestana.getUserData().equals(rutaAbsoluta)) {
                gestorPestanas.getSelectionModel().select(pestana);
                return;
            }
        }

        try {
            String contenido = Files.readString(archivo.toPath()).replace("\r", "");
            String nombreArchivo = archivo.getName().toLowerCase();

            EditorCodigoNativo nuevoEditor = new EditorCodigoNativo();
            aplicarLenguajeSegunNombre(nuevoEditor, archivo.getName());
            nuevoEditor.setText(contenido);

            Tab nuevaPestana = new Tab(archivo.getName());
            nuevaPestana.setContent(nuevoEditor);
            nuevaPestana.setUserData(rutaAbsoluta);

            gestorPestanas.getTabs().add(nuevaPestana);
            gestorPestanas.getSelectionModel().select(nuevaPestana);

            actualizarEstadoBotones(nuevaPestana);
        } catch (IOException ex) {
            consola.appendText("✖ Error al leer el archivo: " + ex.getMessage() + "\n");
        }
    }

    public EditorCodigoNativo obtenerEditorActivo() {
        Tab pestanaActiva = gestorPestanas.getSelectionModel().getSelectedItem();
        if (pestanaActiva != null && pestanaActiva.getContent() instanceof EditorCodigoNativo) {
            return (EditorCodigoNativo) pestanaActiva.getContent();
        }
        return null;
    }

    private void cargarDirectorioEnArbol(File directorioRaiz, TreeView<File> arbol) {
        TreeItem<File> rootItem = crearNodoArbol(directorioRaiz);
        rootItem.setExpanded(true);
        arbol.setRoot(rootItem);
    }

    private TreeItem<File> crearNodoArbol(File archivoODirectorio) {
        TreeItem<File> nodo = new TreeItem<>(archivoODirectorio);
        if (archivoODirectorio.isDirectory()) {
            File[] hijos = archivoODirectorio.listFiles();
            if (hijos != null) {
                java.util.Arrays.sort(hijos, (a, b) -> {
                    if (a.isDirectory() != b.isDirectory()) return a.isDirectory() ? -1 : 1;
                    return a.getName().compareToIgnoreCase(b.getName());
                });
                for (File hijo : hijos) {
                    if (!hijo.isHidden()) {
                        nodo.getChildren().add(crearNodoArbol(hijo));
                    }
                }
            }
        }
        return nodo;
    }

    private void configurarAparienciaArbol(TreeView<File> arbol) {
        arbol.setCellFactory(tv -> new TreeCell<File>() {
            @Override
            protected void updateItem(File item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    String icono = iconoParaArchivo(item);
                    setText(icono + " " + item.getName());
                }
            }
        });
    }

    private String iconoParaArchivo(File f) {
        if (f.isDirectory()) return "📁";
        String n = f.getName().toLowerCase();
        if (n.endsWith(".pig")) return "🐷";
        if (n.endsWith(".z")) return "☕";
        if (n.endsWith(".y")) return "⚡";
        if (n.endsWith(".c") || n.endsWith(".s")) return "⚙";
        return "📄";
    }

    private void refrescarArbol() {
        if (arbolArchivos != null && arbolArchivos.getRoot() != null) {
            File directorioActual = arbolArchivos.getRoot().getValue();
            cargarDirectorioEnArbol(directorioActual, arbolArchivos);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
