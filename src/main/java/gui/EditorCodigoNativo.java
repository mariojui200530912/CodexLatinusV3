package gui;

import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.Tooltip;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import org.fxmisc.flowless.VirtualizedScrollPane;
import org.fxmisc.richtext.CodeArea;
import org.fxmisc.richtext.LineNumberFactory;

import java.util.ArrayList;
import java.util.List;

public class EditorCodigoNativo extends BorderPane {

    private final CodeArea codeArea;
    private final Label lblLenguaje;
    private final Label statusBar;
    private String tipoLenguajeActual = "zetariano";

    // Barra de búsqueda interna (Ctrl+F)
    private final HBox barraBusqueda;
    private final TextField campoBusqueda;
    private final ToggleButton btnMatchCase;
    private final Label lblCoincidencias;
    private final List<int[]> coincidencias = new ArrayList<>();
    private int indiceCoincidencia = -1;

    public EditorCodigoNativo() {
        codeArea = new CodeArea();
        codeArea.setParagraphGraphicFactory(LineNumberFactory.get(codeArea));

        // --- BARRA DE BÚSQUEDA (Ctrl+F) ---
        barraBusqueda = new HBox();
        barraBusqueda.getStyleClass().add("search-bar");

        Label lblIcono = new Label("🔍");
        campoBusqueda = new TextField();
        campoBusqueda.setPromptText("Buscar en el editor... (Enter: siguiente, Shift+Enter: anterior, Esc: cerrar)");
        campoBusqueda.setPrefWidth(280);
        HBox.setHgrow(campoBusqueda, Priority.SOMETIMES);

        // Coloreado sintáctico en la cola de JavaFX
        codeArea.textProperty().addListener((obs, viejo, nuevo) -> {
            Platform.runLater(() -> {
                if (codeArea.getLength() > 0) {
                    try {
                        codeArea.setStyleSpans(0, ResaltadorSintactico.calcularResaltado(codeArea.getText(), tipoLenguajeActual));
                    } catch (Exception ignored) {}
                }
                if (barraBusqueda.isVisible() && !campoBusqueda.getText().isEmpty()) {
                    recalcularCoincidencias(false);
                }
            });
        });

        btnMatchCase = new ToggleButton("Aa");
        btnMatchCase.getStyleClass().add("btn-compact");
        btnMatchCase.setTooltip(new Tooltip("Distinguir mayúsculas y minúsculas"));

        Button btnAnterior = new Button("▲");
        btnAnterior.getStyleClass().add("btn-compact");
        btnAnterior.setTooltip(new Tooltip("Coincidencia anterior (Shift+Enter)"));

        Button btnSiguiente = new Button("▼");
        btnSiguiente.getStyleClass().add("btn-compact");
        btnSiguiente.setTooltip(new Tooltip("Siguiente coincidencia (Enter)"));

        lblCoincidencias = new Label("");
        lblCoincidencias.getStyleClass().add("search-count");

        Region espaciadorBusqueda = new Region();
        HBox.setHgrow(espaciadorBusqueda, Priority.ALWAYS);

        Button btnCerrar = new Button("✕");
        btnCerrar.getStyleClass().add("btn-compact");
        btnCerrar.setTooltip(new Tooltip("Cerrar buscador (Esc)"));

        barraBusqueda.getChildren().addAll(
                lblIcono, campoBusqueda, btnMatchCase, btnAnterior, btnSiguiente, lblCoincidencias, espaciadorBusqueda, btnCerrar
        );
        barraBusqueda.setVisible(false);
        barraBusqueda.setManaged(false);

        campoBusqueda.textProperty().addListener((obs, o, n) -> recalcularCoincidencias(true));
        btnMatchCase.selectedProperty().addListener((obs, o, n) -> recalcularCoincidencias(true));
        btnSiguiente.setOnAction(e -> navegarCoincidencia(1));
        btnAnterior.setOnAction(e -> navegarCoincidencia(-1));
        btnCerrar.setOnAction(e -> ocultarBuscador());

        campoBusqueda.addEventFilter(KeyEvent.KEY_PRESSED, e -> {
            if (e.getCode() == KeyCode.ENTER) {
                navegarCoincidencia(e.isShiftDown() ? -1 : 1);
                e.consume();
            } else if (e.getCode() == KeyCode.ESCAPE) {
                ocultarBuscador();
                e.consume();
            }
        });

        KeyCodeCombination ctrlF = new KeyCodeCombination(KeyCode.F, KeyCombination.CONTROL_DOWN);
        this.addEventFilter(KeyEvent.KEY_PRESSED, e -> {
            if (ctrlF.match(e)) {
                mostrarBuscador();
                e.consume();
            } else if (e.getCode() == KeyCode.ESCAPE && barraBusqueda.isVisible()) {
                ocultarBuscador();
                e.consume();
            }
        });

        // --- BARRA DE ESTADO DEL EDITOR ---
        lblLenguaje = new Label("ZETARIANO");
        statusBar = new Label("Línea: 1, Columna: 0");
        Region espaciadorStatus = new Region();
        HBox.setHgrow(espaciadorStatus, Priority.ALWAYS);

        HBox statusBox = new HBox(10, lblLenguaje, espaciadorStatus, statusBar);
        statusBox.setAlignment(Pos.CENTER_LEFT);
        statusBox.getStyleClass().add("editor-status");

        codeArea.caretPositionProperty().addListener((obs, oldPos, newPos) -> {
            int linea = codeArea.getCurrentParagraph() + 1;
            int columna = codeArea.getCaretColumn();
            statusBar.setText("Línea: " + linea + "  |  Columna: " + columna);
        });

        VirtualizedScrollPane<CodeArea> scrollPane = new VirtualizedScrollPane<>(codeArea);

        this.setTop(barraBusqueda);
        this.setCenter(scrollPane);
        this.setBottom(statusBox);
    }

    public void mostrarBuscador() {
        barraBusqueda.setVisible(true);
        barraBusqueda.setManaged(true);

        String seleccionado = codeArea.getSelectedText();
        if (seleccionado != null && !seleccionado.isEmpty() && !seleccionado.contains("\n")) {
            campoBusqueda.setText(seleccionado);
        }
        campoBusqueda.requestFocus();
        campoBusqueda.selectAll();
        if (!campoBusqueda.getText().isEmpty()) {
            recalcularCoincidencias(true);
        }
    }

    public void ocultarBuscador() {
        barraBusqueda.setVisible(false);
        barraBusqueda.setManaged(false);
        codeArea.requestFocus();
    }

    private void recalcularCoincidencias(boolean seleccionarPrimera) {
        coincidencias.clear();
        indiceCoincidencia = -1;

        String consulta = campoBusqueda.getText();
        if (consulta == null || consulta.isEmpty()) {
            actualizarEtiquetaCoincidencias(false);
            return;
        }

        String texto = codeArea.getText();
        boolean matchCase = btnMatchCase.isSelected();
        String fuente = matchCase ? texto : texto.toLowerCase();
        String objetivo = matchCase ? consulta : consulta.toLowerCase();

        int pos = 0;
        while ((pos = fuente.indexOf(objetivo, pos)) != -1) {
            coincidencias.add(new int[]{pos, pos + objetivo.length()});
            pos += Math.max(1, objetivo.length());
        }

        if (coincidencias.isEmpty()) {
            actualizarEtiquetaCoincidencias(true);
        } else if (seleccionarPrimera) {
            int caret = codeArea.getCaretPosition();
            int mejor = 0;
            for (int i = 0; i < coincidencias.size(); i++) {
                if (coincidencias.get(i)[0] >= caret) {
                    mejor = i;
                    break;
                }
            }
            indiceCoincidencia = mejor;
            resaltarActual();
        } else {
            indiceCoincidencia = 0;
            actualizarEtiquetaCoincidencias(false);
        }
    }

    private void navegarCoincidencia(int paso) {
        if (coincidencias.isEmpty()) {
            recalcularCoincidencias(true);
            return;
        }
        indiceCoincidencia = (indiceCoincidencia + paso + coincidencias.size()) % coincidencias.size();
        resaltarActual();
    }

    private void resaltarActual() {
        if (indiceCoincidencia < 0 || indiceCoincidencia >= coincidencias.size()) return;
        int[] rango = coincidencias.get(indiceCoincidencia);
        codeArea.selectRange(rango[0], rango[1]);
        codeArea.requestFollowCaret();
        actualizarEtiquetaCoincidencias(false);
    }

    private void actualizarEtiquetaCoincidencias(boolean sinResultados) {
        lblCoincidencias.getStyleClass().removeAll("search-count", "search-count-empty");
        if (campoBusqueda.getText().isEmpty()) {
            lblCoincidencias.setText("");
            lblCoincidencias.getStyleClass().add("search-count");
        } else if (sinResultados || coincidencias.isEmpty()) {
            lblCoincidencias.setText("Sin coincidencias");
            lblCoincidencias.getStyleClass().add("search-count-empty");
        } else {
            lblCoincidencias.setText((indiceCoincidencia + 1) + " de " + coincidencias.size());
            lblCoincidencias.getStyleClass().add("search-count");
        }
    }

    public void setTipoLenguaje(String tipo) {
        this.tipoLenguajeActual = tipo;
        lblLenguaje.setText(etiquetaLenguaje(tipo));
        Platform.runLater(() -> {
            if (codeArea.getLength() > 0) {
                try {
                    codeArea.setStyleSpans(0, ResaltadorSintactico.calcularResaltado(codeArea.getText(), tipoLenguajeActual));
                } catch (Exception ignored) {}
            }
        });
    }

    private String etiquetaLenguaje(String tipo) {
        if (tipo == null) return "TEXTO";
        switch (tipo.toLowerCase()) {
            case "piglatin": return "PIG LATIN (.pig)";
            case "y": return "LENGUAJE Y? (.y)";
            case "zetariano": return "ZETARIANO (.z)";
            default: return "TEXTO PLANO";
        }
    }

    public String getText() {
        return codeArea.getText();
    }

    public void setText(String texto) {
        String textoLimpio = texto != null ? texto.replace("\r", "") : "";
        codeArea.replaceText(textoLimpio);
        codeArea.getUndoManager().forgetHistory();
        codeArea.moveTo(0);
        codeArea.requestFollowCaret();
    }
}
