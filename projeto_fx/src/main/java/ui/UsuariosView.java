package ui;

import controller.Resultado;
import controller.UsuarioController;
import javafx.collections.FXCollections;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import model.Usuario;

public class UsuariosView {
    private final UsuarioController controller = new UsuarioController();
    private TableView<Usuario> table;

    public Node getView() {
        VBox root = new VBox(20);
        root.setAlignment(Pos.TOP_LEFT);
        root.setFillWidth(true);

        Label title = new Label("Gerenciar Usuarios");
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

        Label subtitle = new Label("Novo Usuario");
        subtitle.setStyle("-fx-font-size:15px; -fx-font-weight:bold; -fx-text-fill:#1e293b;");

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(10);
        configureGrid(grid);

        TextField fNome = field("Nome completo");
        TextField fCpf = field("CPF");
        TextField fEmail = field("E-mail");
        TextField fCargo = field("Cargo");
        TextField fLogin = field("Login");
        PasswordField fSenha = new PasswordField();
        fSenha.setPromptText("Senha");
        fSenha.setStyle(Styles.INPUT);
        fSenha.setMaxWidth(Double.MAX_VALUE);
        ComboBox<String> cbPerfil = new ComboBox<>(FXCollections.observableArrayList("administrador", "gerente", "colaborador"));
        cbPerfil.setPromptText("Perfil");
        cbPerfil.setStyle(Styles.INPUT);
        cbPerfil.setMaxWidth(Double.MAX_VALUE);

        grid.add(label("Nome"), 0, 0); grid.add(fNome, 1, 0);
        grid.add(label("CPF"), 2, 0); grid.add(fCpf, 3, 0);
        grid.add(label("E-mail"), 0, 1); grid.add(fEmail, 1, 1);
        grid.add(label("Cargo"), 2, 1); grid.add(fCargo, 3, 1);
        grid.add(label("Login"), 0, 2); grid.add(fLogin, 1, 2);
        grid.add(label("Senha"), 2, 2); grid.add(fSenha, 3, 2);
        grid.add(label("Perfil"), 0, 3); grid.add(cbPerfil, 1, 3);

        Button btnSalvar = new Button("Cadastrar");
        btnSalvar.setStyle(Styles.BTN_PRIMARY);
        btnSalvar.setOnAction(e -> {
            Resultado resultado = controller.cadastrar(
                fNome.getText(), fCpf.getText(), fEmail.getText(), fCargo.getText(),
                fLogin.getText(), fSenha.getText(), cbPerfil.getValue()
            );
            if (!resultado.sucesso()) {
                alert(resultado.mensagem());
                return;
            }

            fNome.clear(); fCpf.clear(); fEmail.clear(); fCargo.clear();
            fLogin.clear(); fSenha.clear(); cbPerfil.setValue(null);
            refreshTable();
        });

        card.getChildren().addAll(subtitle, grid, btnSalvar);
        return card;
    }

    @SuppressWarnings("unchecked")
    private TableView<Usuario> buildTable() {
        TableView<Usuario> tv = new TableView<>();
        tv.setStyle(Styles.TABLE);
        tv.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tv.setMinHeight(220);

        TableColumn<Usuario, Integer> cId = col("ID", "id", 60);
        TableColumn<Usuario, String> cNome = col("Nome", "nomeCompleto", 200);
        TableColumn<Usuario, String> cCpf = col("CPF", "cpf", 130);
        TableColumn<Usuario, String> cEmail = col("E-mail", "email", 180);
        TableColumn<Usuario, String> cCargo = col("Cargo", "cargo", 120);
        TableColumn<Usuario, String> cPerfil = col("Perfil", "perfil", 110);

        TableColumn<Usuario, Void> cAcao = new TableColumn<>("Acao");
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
                    Usuario usuario = getTableView().getItems().get(getIndex());
                    controller.remover(usuario.getId());
                    refreshTable();
                });
                setGraphic(btn);
            }
        });

        tv.getColumns().addAll(cId, cNome, cCpf, cEmail, cCargo, cPerfil, cAcao);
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

    private <T> TableColumn<Usuario, T> col(String title, String prop, double width) {
        TableColumn<Usuario, T> column = new TableColumn<>(title);
        column.setCellValueFactory(new PropertyValueFactory<>(prop));
        column.setPrefWidth(width);
        return column;
    }

    private void alert(String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING, msg, ButtonType.OK);
        alert.setHeaderText(null);
        alert.showAndWait();
    }
}
