package ui;

import controller.AlocacaoController;
import controller.Resultado;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import model.AlocacaoProjeto;
import model.Equipe;
import model.Projeto;

public class AlocacoesView {
    private final AlocacaoController controller = new AlocacaoController();
    private TableView<AlocacaoProjeto> table;

    public Node getView() {
        VBox root = new VBox(20);
        root.setAlignment(Pos.TOP_LEFT);
        root.setFillWidth(true);

        Label title = new Label("Alocacao de Equipes em Projetos");
        title.setStyle(Styles.TITLE);

        table = buildTable();
        refreshTable();
        root.getChildren().addAll(title, buildForm(), table);
        VBox.setVgrow(table, Priority.ALWAYS);
        return root;
    }

    private VBox buildForm() {
        VBox card = new VBox(14);
        card.setStyle(Styles.CARD_BG + " -fx-padding: 20;");
        card.setMaxWidth(Double.MAX_VALUE);

        Label subtitle = new Label("Nova Alocacao");
        subtitle.setStyle("-fx-font-size:15px; -fx-font-weight:bold; -fx-text-fill:#1e293b;");

        FlowPane row = new FlowPane(12, 12);
        row.setAlignment(Pos.CENTER_LEFT);

        ComboBox<Equipe> cbEquipe = new ComboBox<>(FXCollections.observableArrayList(controller.listarEquipes()));
        cbEquipe.setPromptText("Selecionar equipe");
        cbEquipe.setStyle(Styles.INPUT + " -fx-pref-width: 220;");

        ComboBox<Projeto> cbProjeto = new ComboBox<>(FXCollections.observableArrayList(controller.listarProjetos()));
        cbProjeto.setPromptText("Selecionar projeto");
        cbProjeto.setStyle(Styles.INPUT + " -fx-pref-width: 220;");

        Button btnAlocar = new Button("Alocar");
        btnAlocar.setStyle(Styles.BTN_PRIMARY);
        btnAlocar.setOnAction(e -> {
            Resultado resultado = controller.alocar(cbEquipe.getValue(), cbProjeto.getValue());
            if (!resultado.sucesso()) {
                alert(resultado.mensagem());
                return;
            }
            cbEquipe.setValue(null);
            cbProjeto.setValue(null);
            refreshTable();
        });

        row.getChildren().addAll(new Label("Equipe:"), cbEquipe, new Label("Projeto:"), cbProjeto, btnAlocar);
        card.getChildren().addAll(subtitle, row);
        return card;
    }

    @SuppressWarnings("unchecked")
    private TableView<AlocacaoProjeto> buildTable() {
        TableView<AlocacaoProjeto> tv = new TableView<>();
        tv.setStyle(Styles.TABLE);
        tv.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tv.setMinHeight(260);

        TableColumn<AlocacaoProjeto, String> cEquipe = new TableColumn<>("Equipe");
        cEquipe.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getEquipe().getNome()));

        TableColumn<AlocacaoProjeto, String> cProjeto = new TableColumn<>("Projeto");
        cProjeto.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getProjeto().getNome()));

        TableColumn<AlocacaoProjeto, String> cStatus = new TableColumn<>("Status do Projeto");
        cStatus.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getProjeto().getStatus()));

        TableColumn<AlocacaoProjeto, String> cMembros = new TableColumn<>("Membros");
        cMembros.setCellValueFactory(d -> new SimpleStringProperty(
            String.valueOf(d.getValue().getEquipe().getMembros().size())));

        tv.getColumns().addAll(cEquipe, cProjeto, cStatus, cMembros);
        return tv;
    }

    private void refreshTable() {
        table.setItems(FXCollections.observableArrayList(controller.listar()));
    }

    private void alert(String msg) {
        new Alert(Alert.AlertType.WARNING, msg, ButtonType.OK).showAndWait();
    }
}
