package gui;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import semantico.Simbolo;
import semantico.TablaSimbolos;
import semantico.TablaTipos;
import semantico.TipoDato;
import semantico.ValidadorTipos;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;

/**
 * Ventanas modales del IDE para visualizar la Tabla de Símbolos, la Tabla de Tipos
 * y las matrices de compatibilidad de tipos.
 */
public class DialogosTablas {

    public static TableView<String[]> crearTablaColumnas(String[] nombres, int[] anchos) {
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

    public static void mostrarTablaSimbolos(TablaSimbolos entornoGlobal, Consumer<Scene> aplicarTema) {
        if (entornoGlobal == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Debes compilar el código exitosamente primero para generar la tabla.");
            alert.show();
            return;
        }

        Stage stageTabla = new Stage();
        stageTabla.setTitle("Tabla de Símbolos (Memoria, Scopes y Paquetes)");

        ObservableList<String[]> datosSimbolos = FXCollections.observableArrayList();
        List<String[]> filas = new ArrayList<>();
        recolectarSimbolosRecursivo(entornoGlobal, filas);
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
        aplicarTema.accept(scene);
        stageTabla.setScene(scene);
        stageTabla.show();
    }

    public static void mostrarTablaTipos(Consumer<Scene> aplicarTema) {
        Stage stageTipos = new Stage();
        stageTipos.setTitle("Tabla de Tipos y Compatibilidad");

        ObservableList<String[]> datosTipos = FXCollections.observableArrayList(
                TablaTipos.getInstancia().aFilasTabla()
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

        TipoDato[] primitivos = {
                TipoDato.ENTERO,
                TipoDato.DECIMAL,
                TipoDato.BOOLEANO,
                TipoDato.CARACTER,
                TipoDato.CADENA
        };

        TableView<String[]> tablaSuma = construirMatrizTipos("Suma (+)", primitivos,
                (a, b) -> ValidadorTipos.operarSuma(a, b).toString());
        TableView<String[]> tablaArit = construirMatrizTipos("Aritmética (-, *, /, %)", primitivos,
                (a, b) -> ValidadorTipos.operarAritmetica(a, b).toString());
        TableView<String[]> tablaAsig = construirMatrizTipos("Asignación (Destino = Origen)", primitivos,
                (a, b) -> ValidadorTipos.validarAsignacion(a, b) ? "✔ Válido" : "✖ Error");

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
        aplicarTema.accept(scene);
        stageTipos.setScene(scene);
        stageTipos.show();
    }

    private static Label crearTituloSeccion(String titulo) {
        Label lbl = new Label(titulo);
        lbl.setStyle("-fx-text-fill: #9cdcfe; -fx-font-weight: bold; -fx-font-size: 13px;");
        return lbl;
    }

    private static TableView<String[]> construirMatrizTipos(String esquina, TipoDato[] tipos,
                                                            BiFunction<TipoDato, TipoDato, String> eval) {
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
        for (TipoDato filaTipo : tipos) {
            String[] fila = new String[tipos.length + 1];
            fila[0] = filaTipo.toString();
            for (int j = 0; j < tipos.length; j++) {
                fila[j + 1] = eval.apply(filaTipo, tipos[j]);
            }
            tabla.getItems().add(fila);
        }
        return tabla;
    }

    private static void recolectarSimbolosRecursivo(TablaSimbolos entorno, List<String[]> filas) {
        for (Simbolo sim : entorno.tabla.values()) {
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
        for (TablaSimbolos hijo : entorno.hijos) {
            recolectarSimbolosRecursivo(hijo, filas);
        }
    }
}
