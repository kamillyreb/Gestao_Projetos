package ui;

import controller.RelatorioController;
import javafx.collections.FXCollections;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import model.Projeto;

public class RelatoriosView {
    private final RelatorioController controller = new RelatorioController();
    private TextArea output;

    public Node getView() {
        VBox root = new VBox(20);
        root.setAlignment(Pos.TOP_LEFT);
        root.setFillWidth(true);

        Label title = new Label("Relatorios");
        title.setStyle(Styles.TITLE);

        VBox card = new VBox(14);
        card.setStyle(Styles.CARD_BG + " -fx-padding: 20;");
        card.setMaxWidth(Double.MAX_VALUE);

        FlowPane row = new FlowPane(12, 12);
        row.setAlignment(Pos.CENTER_LEFT);

        ComboBox<Projeto> cbProjeto = new ComboBox<>(FXCollections.observableArrayList(controller.listarProjetos()));
        cbProjeto.setPromptText("Selecionar projeto...");
        cbProjeto.setStyle(Styles.INPUT + " -fx-pref-width: 260;");

        Button btnProjeto = new Button("Relatorio do Projeto");
        btnProjeto.setStyle(Styles.BTN_PRIMARY);
        btnProjeto.setOnAction(e -> {
            Projeto projeto = cbProjeto.getValue();
            if (projeto == null) {
                alert("Selecione um projeto.");
                return;
            }
            output.setText(controller.gerarProjeto(projeto));
        });

        Button btnGeral = new Button("Relatorio Geral");
        btnGeral.setStyle(Styles.BTN_SUCCESS);
        btnGeral.setOnAction(e -> output.setText(controller.gerarGeral()));

        row.getChildren().addAll(cbProjeto, btnProjeto, btnGeral);
        card.getChildren().addAll(new Label("Selecione um projeto para o relatorio detalhado:"), row);

        output = new TextArea("Selecione um relatorio acima...");
        output.setEditable(false);
        output.setMinHeight(300);
        output.setStyle("-fx-font-family: monospace; -fx-font-size: 13px; "
            + "-fx-background-radius: 8; -fx-background-color: #1e2a3a; -fx-text-fill: #e2e8f0;");

        root.getChildren().addAll(title, card, output);
        VBox.setVgrow(output, Priority.ALWAYS);
        return root;
    }

    private void alert(String msg) {
        new Alert(Alert.AlertType.WARNING, msg, ButtonType.OK).showAndWait();
    }
}
