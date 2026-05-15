package ui;

import controller.EquipeController;
import controller.Resultado;
import javafx.collections.FXCollections;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import model.Equipe;
import model.Usuario;

public class EquipesView {
    private final EquipeController controller = new EquipeController();
    private ListView<Equipe> listEquipes;
    private ListView<Usuario> listMembros;

    public Node getView() {
        VBox root = new VBox(20);
        root.setAlignment(Pos.TOP_LEFT);
        root.setFillWidth(true);

        Label title = new Label("Gerenciar Equipes");
        title.setStyle(Styles.TITLE);

        FlowPane content = new FlowPane(16, 16, buildEquipePanel(), buildMembroPanel());
        content.setPrefWrapLength(720);
        root.getChildren().addAll(title, content);
        return root;
    }

    private VBox buildEquipePanel() {
        VBox panel = new VBox(14);
        panel.setStyle(Styles.CARD_BG + " -fx-padding: 20;");
        panel.setPrefWidth(340);
        panel.setMaxWidth(Double.MAX_VALUE);

        Label subtitle = sectionTitle("Nova Equipe");
        TextField fNome = field("Nome da equipe");
        TextField fDesc = field("Descricao");

        Button btnCadastrar = new Button("Cadastrar");
        btnCadastrar.setStyle(Styles.BTN_PRIMARY);
        btnCadastrar.setOnAction(e -> {
            Resultado resultado = controller.cadastrar(fNome.getText(), fDesc.getText());
            if (!resultado.sucesso()) {
                alert(resultado.mensagem());
                return;
            }
            fNome.clear();
            fDesc.clear();
            refreshEquipes();
        });

        listEquipes = new ListView<>();
        listEquipes.setMinHeight(220);
        VBox.setVgrow(listEquipes, Priority.ALWAYS);
        refreshEquipes();
        listEquipes.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, equipe) -> {
            if (equipe != null) {
                refreshMembros(equipe);
            }
        });

        Button btnRemover = new Button("Remover equipe selecionada");
        btnRemover.setStyle(Styles.BTN_DANGER);
        btnRemover.setOnAction(e -> {
            Equipe equipe = listEquipes.getSelectionModel().getSelectedItem();
            if (equipe == null) {
                alert("Selecione uma equipe.");
                return;
            }
            controller.remover(equipe.getId());
            refreshEquipes();
            listMembros.setItems(FXCollections.observableArrayList());
        });

        panel.getChildren().addAll(subtitle, fNome, fDesc, btnCadastrar,
            sectionTitle("Equipes"), listEquipes, btnRemover);
        return panel;
    }

    private VBox buildMembroPanel() {
        VBox panel = new VBox(14);
        panel.setStyle(Styles.CARD_BG + " -fx-padding: 20;");
        panel.setPrefWidth(360);
        panel.setMaxWidth(Double.MAX_VALUE);

        listMembros = new ListView<>();
        listMembros.setMinHeight(220);
        VBox.setVgrow(listMembros, Priority.ALWAYS);

        ComboBox<Usuario> cbUsuario = new ComboBox<>(FXCollections.observableArrayList(controller.listarUsuarios()));
        cbUsuario.setPromptText("Selecionar usuario");
        cbUsuario.setStyle(Styles.INPUT);
        cbUsuario.setMaxWidth(Double.MAX_VALUE);

        Button btnAdd = new Button("Adicionar membro");
        btnAdd.setStyle(Styles.BTN_SUCCESS);
        btnAdd.setOnAction(e -> {
            Equipe equipe = listEquipes.getSelectionModel().getSelectedItem();
            Resultado resultado = controller.adicionarMembro(equipe, cbUsuario.getValue());
            if (!resultado.sucesso()) {
                alert(resultado.mensagem());
                return;
            }
            refreshMembros(equipe);
            cbUsuario.setValue(null);
        });

        Button btnRem = new Button("Remover membro selecionado");
        btnRem.setStyle(Styles.BTN_DANGER);
        btnRem.setOnAction(e -> {
            Equipe equipe = listEquipes.getSelectionModel().getSelectedItem();
            Resultado resultado = controller.removerMembro(equipe, listMembros.getSelectionModel().getSelectedItem());
            if (!resultado.sucesso()) {
                alert(resultado.mensagem());
                return;
            }
            refreshMembros(equipe);
        });

        panel.getChildren().addAll(sectionTitle("Membros da Equipe"), listMembros,
            new Label("Adicionar usuario:"), cbUsuario, btnAdd, btnRem);
        return panel;
    }

    private void refreshEquipes() {
        listEquipes.setItems(FXCollections.observableArrayList(controller.listar()));
    }

    private void refreshMembros(Equipe equipe) {
        listMembros.setItems(FXCollections.observableArrayList(equipe.getMembros()));
    }

    private Label sectionTitle(String text) {
        Label label = new Label(text);
        label.setStyle("-fx-font-size:14px; -fx-font-weight:bold; -fx-text-fill:#1e293b;");
        return label;
    }

    private TextField field(String prompt) {
        TextField textField = new TextField();
        textField.setPromptText(prompt);
        textField.setStyle(Styles.INPUT);
        textField.setMaxWidth(Double.MAX_VALUE);
        return textField;
    }

    private void alert(String msg) {
        new Alert(Alert.AlertType.WARNING, msg, ButtonType.OK).showAndWait();
    }
}
