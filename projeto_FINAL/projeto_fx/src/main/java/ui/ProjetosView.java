package ui;

import controller.ProjetoController;
import controller.Resultado;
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
import model.Usuario;

import java.time.LocalDate;

public class ProjetosView {
    private final ProjetoController controller = new ProjetoController();
    private TableView<Projeto> table;

    public Node getView() {
        VBox root = new VBox(20);
        root.setAlignment(Pos.TOP_LEFT);
        root.setFillWidth(true);

        Label title = new Label("Gerenciar Projetos");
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

        Label subtitle = new Label("Novo Projeto");
        subtitle.setStyle("-fx-font-size:15px; -fx-font-weight:bold; -fx-text-fill:#1e293b;");

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(10);
        configureGrid(grid);

        TextField fNome = field("Nome do projeto");
        TextField fDesc = field("Descricao");
        DatePicker fInicio = new DatePicker(LocalDate.now());
        DatePicker fFim = new DatePicker(LocalDate.now().plusDays(30));
        fInicio.setStyle(Styles.INPUT);
        fFim.setStyle(Styles.INPUT);
        fInicio.setMaxWidth(Double.MAX_VALUE);
        fFim.setMaxWidth(Double.MAX_VALUE);

        ComboBox<String> cbStatus = new ComboBox<>(FXCollections.observableArrayList(
            "planejado", "em andamento", "concluido", "cancelado"));
        cbStatus.setPromptText("Status");
        cbStatus.setStyle(Styles.INPUT);
        cbStatus.setMaxWidth(Double.MAX_VALUE);

        ComboBox<Usuario> cbGerente = new ComboBox<>(FXCollections.observableArrayList(controller.listarGerentes()));
        cbGerente.setPromptText("Gerente responsavel");
        cbGerente.setStyle(Styles.INPUT);
        cbGerente.setMaxWidth(Double.MAX_VALUE);

        grid.add(label("Nome"), 0, 0); grid.add(fNome, 1, 0);
        grid.add(label("Desc."), 2, 0); grid.add(fDesc, 3, 0);
        grid.add(label("Inicio"), 0, 1); grid.add(fInicio, 1, 1);
        grid.add(label("Termino"), 2, 1); grid.add(fFim, 3, 1);
        grid.add(label("Status"), 0, 2); grid.add(cbStatus, 1, 2);
        grid.add(label("Gerente"), 2, 2); grid.add(cbGerente, 3, 2);

        Button btnSalvar = new Button("Cadastrar");
        btnSalvar.setStyle(Styles.BTN_PRIMARY);
        btnSalvar.setOnAction(e -> {
            Resultado resultado = controller.cadastrar(
                fNome.getText(), fDesc.getText(), fInicio.getValue(),
                fFim.getValue(), cbStatus.getValue(), cbGerente.getValue()
            );
            if (!resultado.sucesso()) {
                alert(resultado.mensagem());
                return;
            }

            fNome.clear();
            fDesc.clear();
            fInicio.setValue(LocalDate.now());
            fFim.setValue(LocalDate.now().plusDays(30));
            cbStatus.setValue(null);
            cbGerente.setValue(null);
            refreshTable();
        });

        card.getChildren().addAll(subtitle, grid, btnSalvar);
        return card;
    }

    @SuppressWarnings("unchecked")
    private TableView<Projeto> buildTable() {
        TableView<Projeto> tv = new TableView<>();
        tv.setStyle(Styles.TABLE);
        tv.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tv.setMinHeight(230);

        TableColumn<Projeto, Integer> cId = col("ID", "id", 50);
        TableColumn<Projeto, String> cNome = col("Nome", "nome", 160);
        TableColumn<Projeto, String> cStatus = col("Status", "status", 110);
        TableColumn<Projeto, LocalDate> cIni = col("Inicio", "dataInicio", 100);
        TableColumn<Projeto, LocalDate> cFim = col("Termino", "dataTerminoPrevista", 110);

        TableColumn<Projeto, String> cGerente = new TableColumn<>("Gerente");
        cGerente.setCellValueFactory(d ->
            new SimpleStringProperty(d.getValue().getGerente().getNomeCompleto()));

        TableColumn<Projeto, Void> cAcoes = new TableColumn<>("Acoes");
        cAcoes.setPrefWidth(90);
        cAcoes.setCellFactory(tc -> new TableCell<>() {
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
                    Projeto projeto = getTableView().getItems().get(getIndex());
                    controller.remover(projeto.getId());
                    refreshTable();
                });
                setGraphic(btn);
            }
        });

        tv.getColumns().addAll(cId, cNome, cStatus, cIni, cFim, cGerente, cAcoes);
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
        label1.setMinWidth(70);
        ColumnConstraints field1 = new ColumnConstraints();
        field1.setHgrow(Priority.ALWAYS);
        field1.setFillWidth(true);
        ColumnConstraints label2 = new ColumnConstraints();
        label2.setMinWidth(70);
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

    private <T> TableColumn<Projeto, T> col(String title, String prop, double width) {
        TableColumn<Projeto, T> column = new TableColumn<>(title);
        column.setCellValueFactory(new PropertyValueFactory<>(prop));
        column.setPrefWidth(width);
        return column;
    }

    private void alert(String msg) {
        new Alert(Alert.AlertType.WARNING, msg, ButtonType.OK).showAndWait();
    }
}
