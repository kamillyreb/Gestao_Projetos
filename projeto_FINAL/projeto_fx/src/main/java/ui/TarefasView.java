package ui;

import controller.Resultado;
import controller.TarefaController;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import model.Projeto;
import model.Tarefa;
import model.Usuario;

import java.time.LocalDate;

public class TarefasView {
    private final TarefaController controller = new TarefaController();
    private TableView<Tarefa> table;

    public Node getView() {
        VBox root = new VBox(20);
        root.setAlignment(Pos.TOP_LEFT);
        root.setFillWidth(true);

        Label title = new Label("Gerenciar Tarefas");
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

        Label subtitle = new Label("Nova Tarefa");
        subtitle.setStyle("-fx-font-size:15px; -fx-font-weight:bold; -fx-text-fill:#1e293b;");

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(10);
        configureGrid(grid);

        TextField fNome = field("Nome da tarefa");
        TextField fDesc = field("Descricao");
        DatePicker fPrazo = new DatePicker(LocalDate.now().plusDays(7));
        fPrazo.setStyle(Styles.INPUT);
        fPrazo.setMaxWidth(Double.MAX_VALUE);

        ComboBox<String> cbStatus = new ComboBox<>(FXCollections.observableArrayList("pendente", "em andamento", "concluida"));
        cbStatus.setPromptText("Status");
        cbStatus.setStyle(Styles.INPUT);
        cbStatus.setMaxWidth(Double.MAX_VALUE);

        ComboBox<Projeto> cbProjeto = new ComboBox<>(FXCollections.observableArrayList(controller.listarProjetos()));
        cbProjeto.setPromptText("Projeto");
        cbProjeto.setStyle(Styles.INPUT);
        cbProjeto.setMaxWidth(Double.MAX_VALUE);

        ComboBox<Usuario> cbResp = new ComboBox<>(FXCollections.observableArrayList(controller.listarUsuarios()));
        cbResp.setPromptText("Responsavel");
        cbResp.setStyle(Styles.INPUT);
        cbResp.setMaxWidth(Double.MAX_VALUE);

        grid.add(label("Nome"), 0, 0); grid.add(fNome, 1, 0);
        grid.add(label("Descricao"), 2, 0); grid.add(fDesc, 3, 0);
        grid.add(label("Prazo"), 0, 1); grid.add(fPrazo, 1, 1);
        grid.add(label("Status"), 2, 1); grid.add(cbStatus, 3, 1);
        grid.add(label("Projeto"), 0, 2); grid.add(cbProjeto, 1, 2);
        grid.add(label("Responsavel"), 2, 2); grid.add(cbResp, 3, 2);

        Button btnSalvar = new Button("Cadastrar");
        btnSalvar.setStyle(Styles.BTN_PRIMARY);
        btnSalvar.setOnAction(e -> {
            Resultado resultado = controller.cadastrar(
                fNome.getText(), fDesc.getText(), fPrazo.getValue(),
                cbStatus.getValue(), cbResp.getValue(), cbProjeto.getValue()
            );
            if (!resultado.sucesso()) {
                alert(resultado.mensagem());
                return;
            }

            fNome.clear();
            fDesc.clear();
            fPrazo.setValue(LocalDate.now().plusDays(7));
            cbStatus.setValue(null);
            cbProjeto.setValue(null);
            cbResp.setValue(null);
            refreshTable();
        });

        card.getChildren().addAll(subtitle, grid, btnSalvar);
        return card;
    }

    @SuppressWarnings("unchecked")
    private TableView<Tarefa> buildTable() {
        TableView<Tarefa> tv = new TableView<>();
        tv.setStyle(Styles.TABLE);
        tv.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tv.setMinHeight(230);

        TableColumn<Tarefa, Integer> cId = col("ID", "id", 40);
        TableColumn<Tarefa, String> cNome = col("Nome", "nome", 160);
        TableColumn<Tarefa, String> cStatus = col("Status", "status", 110);
        TableColumn<Tarefa, LocalDate> cPrazo = col("Prazo", "prazo", 100);

        TableColumn<Tarefa, String> cProj = new TableColumn<>("Projeto");
        cProj.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getProjeto().getNome()));

        TableColumn<Tarefa, String> cResp = new TableColumn<>("Responsavel");
        cResp.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getResponsavel().getNomeCompleto()));

        TableColumn<Tarefa, Void> cAcao = new TableColumn<>("Acao");
        cAcao.setPrefWidth(80);
        cAcao.setCellFactory(tc -> new TableCell<>() {
            final Button btn = new Button("Remover");
            { btn.setStyle(Styles.BTN_DANGER); }

            @Override
            protected void updateItem(Void value, boolean empty) {
                super.updateItem(value, empty);
                if (empty) {
                    setGraphic(null);
                    return;
                }
                btn.setOnAction(e -> {
                    Tarefa tarefa = getTableView().getItems().get(getIndex());
                    controller.remover(tarefa.getId());
                    refreshTable();
                });
                setGraphic(btn);
            }
        });

        tv.getColumns().addAll(cId, cNome, cStatus, cPrazo, cProj, cResp, cAcao);
        return tv;
    }

    private void refreshTable() {
        table.setItems(FXCollections.observableArrayList(controller.listar()));
    }

    private TextField field(String prompt) {
        TextField textField = new TextField();
        textField.setPromptText(prompt);
        textField.setStyle(Styles.INPUT);
        textField.setMaxWidth(Double.MAX_VALUE);
        return textField;
    }

    private void configureGrid(GridPane grid) {
        ColumnConstraints label1 = new ColumnConstraints();
        label1.setMinWidth(80);
        ColumnConstraints field1 = new ColumnConstraints();
        field1.setHgrow(Priority.ALWAYS);
        field1.setFillWidth(true);
        ColumnConstraints label2 = new ColumnConstraints();
        label2.setMinWidth(90);
        ColumnConstraints field2 = new ColumnConstraints();
        field2.setHgrow(Priority.ALWAYS);
        field2.setFillWidth(true);
        grid.getColumnConstraints().addAll(label1, field1, label2, field2);
    }

    private Label label(String text) {
        Label label = new Label(text + ":");
        label.setStyle(Styles.LABEL);
        return label;
    }

    private <T> TableColumn<Tarefa, T> col(String title, String prop, double width) {
        TableColumn<Tarefa, T> column = new TableColumn<>(title);
        column.setCellValueFactory(new PropertyValueFactory<>(prop));
        column.setPrefWidth(width);
        return column;
    }

    private void alert(String msg) {
        new Alert(Alert.AlertType.WARNING, msg, ButtonType.OK).showAndWait();
    }
}
