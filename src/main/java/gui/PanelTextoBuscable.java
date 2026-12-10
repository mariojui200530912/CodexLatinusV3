package gui;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.Tooltip;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

import java.util.ArrayList;
import java.util.List;

/**
 * Envuelve un TextArea con una barra superior de búsqueda (con contador, Aa, anterior/siguiente)
 * y botón opcional de copiar todo el contenido.
 */
public class PanelTextoBuscable extends BorderPane {

    private final TextArea textArea;
    private final TextField campoBusqueda;
    private final ToggleButton btnMatchCase;
    private final Label lblCoincidencias;
    private final List<int[]> coincidencias = new ArrayList<>();
    private int indiceActual = -1;

    public PanelTextoBuscable(TextArea textArea, String placeholderBusqueda, boolean mostrarCopiar) {
        this.textArea = textArea;

        HBox barra = new HBox();
        barra.getStyleClass().add("search-bar");

        Label icono = new Label("🔍");
        campoBusqueda = new TextField();
        campoBusqueda.setPromptText(placeholderBusqueda);
        campoBusqueda.setPrefWidth(260);
        HBox.setHgrow(campoBusqueda, Priority.SOMETIMES);

        btnMatchCase = new ToggleButton("Aa");
        btnMatchCase.getStyleClass().add("btn-compact");
        btnMatchCase.setTooltip(new Tooltip("Distinguir mayúsculas y minúsculas"));

        Button btnAnterior = new Button("▲");
        btnAnterior.getStyleClass().add("btn-compact");
        btnAnterior.setTooltip(new Tooltip("Anterior (Shift+Enter)"));

        Button btnSiguiente = new Button("▼");
        btnSiguiente.getStyleClass().add("btn-compact");
        btnSiguiente.setTooltip(new Tooltip("Siguiente (Enter)"));

        lblCoincidencias = new Label("");
        lblCoincidencias.getStyleClass().add("search-count");

        Region espaciador = new Region();
        HBox.setHgrow(espaciador, Priority.ALWAYS);

        barra.getChildren().addAll(icono, campoBusqueda, btnMatchCase, btnAnterior, btnSiguiente, lblCoincidencias, espaciador);

        if (mostrarCopiar) {
            Button btnCopiar = new Button("📋 Copiar");
            btnCopiar.getStyleClass().add("btn-compact");
            btnCopiar.setOnAction(e -> {
                String txt = textArea.getText();
                if (txt != null && !txt.isEmpty()) {
                    ClipboardContent content = new ClipboardContent();
                    content.putString(txt);
                    Clipboard.getSystemClipboard().setContent(content);
                    lblCoincidencias.setText("Copiado");
                }
            });
            barra.getChildren().add(btnCopiar);
        }

        campoBusqueda.textProperty().addListener((obs, o, n) -> recalcular(true));
        btnMatchCase.selectedProperty().addListener((obs, o, n) -> recalcular(true));
        btnSiguiente.setOnAction(e -> navegar(1));
        btnAnterior.setOnAction(e -> navegar(-1));

        campoBusqueda.addEventFilter(KeyEvent.KEY_PRESSED, e -> {
            if (e.getCode() == KeyCode.ENTER) {
                navegar(e.isShiftDown() ? -1 : 1);
                e.consume();
            } else if (e.getCode() == KeyCode.ESCAPE) {
                campoBusqueda.clear();
                textArea.deselect();
                e.consume();
            }
        });

        textArea.textProperty().addListener((obs, o, n) -> {
            if (!campoBusqueda.getText().isEmpty()) {
                recalcular(false);
            }
        });

        this.setTop(barra);
        this.setCenter(textArea);
    }

    public void enfocarBuscador() {
        campoBusqueda.requestFocus();
        campoBusqueda.selectAll();
    }

    private void recalcular(boolean seleccionar) {
        coincidencias.clear();
        indiceActual = -1;

        String consulta = campoBusqueda.getText();
        if (consulta == null || consulta.isEmpty()) {
            actualizarEstado(false);
            return;
        }

        String texto = textArea.getText();
        if (texto == null || texto.isEmpty()) {
            actualizarEstado(true);
            return;
        }

        boolean matchCase = btnMatchCase.isSelected();
        String fuente = matchCase ? texto : texto.toLowerCase();
        String objetivo = matchCase ? consulta : consulta.toLowerCase();

        int pos = 0;
        while ((pos = fuente.indexOf(objetivo, pos)) != -1) {
            coincidencias.add(new int[]{pos, pos + objetivo.length()});
            pos += Math.max(1, objetivo.length());
        }

        if (coincidencias.isEmpty()) {
            actualizarEstado(true);
        } else if (seleccionar) {
            indiceActual = 0;
            resaltarActual();
        } else {
            indiceActual = 0;
            actualizarEstado(false);
        }
    }

    private void navegar(int paso) {
        if (coincidencias.isEmpty()) {
            recalcular(true);
            return;
        }
        indiceActual = (indiceActual + paso + coincidencias.size()) % coincidencias.size();
        resaltarActual();
    }

    private void resaltarActual() {
        if (indiceActual < 0 || indiceActual >= coincidencias.size()) return;
        int[] r = coincidencias.get(indiceActual);
        textArea.positionCaret(r[0]);
        textArea.selectRange(r[0], r[1]);
        actualizarEstado(false);
    }

    private void actualizarEstado(boolean sinResultados) {
        lblCoincidencias.getStyleClass().removeAll("search-count", "search-count-empty");
        if (campoBusqueda.getText().isEmpty()) {
            lblCoincidencias.setText("");
            lblCoincidencias.getStyleClass().add("search-count");
        } else if (sinResultados || coincidencias.isEmpty()) {
            lblCoincidencias.setText("Sin coincidencias");
            lblCoincidencias.getStyleClass().add("search-count-empty");
        } else {
            lblCoincidencias.setText((indiceActual + 1) + " de " + coincidencias.size());
            lblCoincidencias.getStyleClass().add("search-count");
        }
    }
}
