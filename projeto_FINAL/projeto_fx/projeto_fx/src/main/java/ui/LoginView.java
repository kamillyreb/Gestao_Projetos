package ui;

import controller.AuthController;
import controller.Resultado;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.TextAlignment;
import model.Usuario;

public class LoginView {
    private final AuthController controller = new AuthController();
    private boolean modoLogin = true;

    private TextField fLogin;
    private PasswordField fSenha;
    private TextField fNome;
    private TextField fCpf;
    private TextField fEmail;
    private TextField fCargo;
    private ComboBox<String> cbPerfil;
    private VBox cadastroExtras;
    private Label lblTitulo;
    private Label lblSub;
    private Label lblAlternar;
    private Button btnAcao;
    private Label lblErro;

    public Scene getScene() {
        BorderPane root = new BorderPane();
        root.setPrefSize(900, 600);

        VBox left = buildLeftPanel();
        VBox right = buildRightPanel();

        left.visibleProperty().bind(root.widthProperty().greaterThan(760));
        left.managedProperty().bind(left.visibleProperty());
        root.setLeft(left);

        ScrollPane rightScroll = new ScrollPane(right);
        rightScroll.setFitToWidth(true);
        rightScroll.setFitToHeight(true);
        rightScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        rightScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        root.setCenter(rightScroll);

        return new Scene(root, 900, 600);
    }

    private VBox buildLeftPanel() {
        VBox panel = new VBox(16);
        panel.setAlignment(Pos.CENTER);
        panel.setPadding(new Insets(48));
        panel.setStyle("-fx-background-color: #1e2a3a;");
        panel.setMinWidth(320);
        panel.setPrefWidth(420);

        Label icon = new Label("GP");
        icon.setStyle("-fx-font-size: 42px; -fx-font-weight: bold; -fx-text-fill: white;");

        Label title = new Label("GestaoPro");
        title.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-text-fill: white;");

        Label sub = new Label("Sistema de Gestao de\nProjetos e Equipes");
        sub.setStyle("-fx-font-size: 15px; -fx-text-fill: #94a3b8; -fx-text-alignment: center;");
        sub.setTextAlignment(TextAlignment.CENTER);

        VBox features = new VBox(12);
        features.setAlignment(Pos.CENTER_LEFT);
        String[] itens = {
            "Gestao completa de projetos",
            "Controle de equipes",
            "Acompanhamento de tarefas",
            "Relatorios de desempenho"
        };
        for (String item : itens) {
            Label label = new Label(item);
            label.setStyle("-fx-font-size: 13px; -fx-text-fill: #cbd5e1;");
            features.getChildren().add(label);
        }

        Region spacer = new Region();
        spacer.setPrefHeight(30);
        panel.getChildren().addAll(icon, title, sub, spacer, features);
        return panel;
    }

    private VBox buildRightPanel() {
        VBox panel = new VBox(20);
        panel.setAlignment(Pos.CENTER);
        panel.setPadding(new Insets(48, 52, 48, 52));
        panel.setStyle("-fx-background-color: #f0f2f5;");
        panel.setMinWidth(360);

        lblTitulo = new Label("Bem-vindo de volta");
        lblTitulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #1e293b;");

        lblSub = new Label("Faca login para continuar");
        lblSub.setStyle("-fx-font-size: 13px; -fx-text-fill: #64748b;");

        VBox card = new VBox(14);
        card.setStyle(Styles.CARD_BG + " -fx-padding: 28;");
        card.setFillWidth(true);
        card.setMaxWidth(360);

        fLogin = field("Login");
        fSenha = new PasswordField();
        fSenha.setPromptText("Senha");
        fSenha.setStyle(Styles.INPUT);
        fSenha.setMaxWidth(Double.MAX_VALUE);

        fNome = field("Nome completo");
        fCpf = field("CPF");
        fEmail = field("E-mail");
        fCargo = field("Cargo");
        cbPerfil = new ComboBox<>(FXCollections.observableArrayList("administrador", "gerente", "colaborador"));
        cbPerfil.setPromptText("Perfil");
        cbPerfil.setStyle(Styles.INPUT);
        cbPerfil.setMaxWidth(Double.MAX_VALUE);

        cadastroExtras = new VBox(10,
            lbl("Nome completo"), fNome,
            lbl("CPF"), fCpf,
            lbl("E-mail"), fEmail,
            lbl("Cargo"), fCargo,
            lbl("Perfil"), cbPerfil
        );
        cadastroExtras.setVisible(false);
        cadastroExtras.setManaged(false);

        lblErro = new Label();
        lblErro.setStyle("-fx-text-fill: #ef4444; -fx-font-size: 12px;");
        lblErro.setVisible(false);

        btnAcao = new Button("Entrar");
        btnAcao.setStyle(Styles.BTN_PRIMARY + " -fx-font-size: 14px; -fx-padding: 12 0 12 0;");
        btnAcao.setMaxWidth(Double.MAX_VALUE);
        btnAcao.setOnAction(e -> handleAcao());
        fLogin.setOnAction(e -> handleAcao());
        fSenha.setOnAction(e -> handleAcao());

        card.getChildren().addAll(lbl("Login"), fLogin, lbl("Senha"), fSenha, cadastroExtras, lblErro, btnAcao);

        lblAlternar = new Label("Nao tem conta? Cadastre-se");
        lblAlternar.setStyle("-fx-font-size: 13px; -fx-text-fill: #3b82f6; -fx-cursor: hand;");
        lblAlternar.setOnMouseClicked(e -> alternarModo());

        panel.getChildren().addAll(lblTitulo, lblSub, card, lblAlternar);
        return panel;
    }

    private void handleAcao() {
        lblErro.setVisible(false);

        if (modoLogin) {
            Usuario usuario = controller.autenticar(fLogin.getText(), fSenha.getText());
            if (usuario == null) {
                erro("Login ou senha incorretos.");
                return;
            }
            App.showScene(new MainView().getScene());
            return;
        }

        Resultado resultado = controller.cadastrar(
            fNome.getText(), fCpf.getText(), fEmail.getText(), fCargo.getText(),
            fLogin.getText(), fSenha.getText(), cbPerfil.getValue()
        );
        if (!resultado.sucesso()) {
            erro(resultado.mensagem());
            return;
        }
        App.showScene(new MainView().getScene());
    }

    private void alternarModo() {
        modoLogin = !modoLogin;
        lblTitulo.setText(modoLogin ? "Bem-vindo de volta" : "Criar conta");
        lblSub.setText(modoLogin ? "Faca login para continuar" : "Preencha os dados para se cadastrar");
        btnAcao.setText(modoLogin ? "Entrar" : "Cadastrar e entrar");
        lblAlternar.setText(modoLogin ? "Nao tem conta? Cadastre-se" : "Ja tem conta? Fazer login");
        cadastroExtras.setVisible(!modoLogin);
        cadastroExtras.setManaged(!modoLogin);
        lblErro.setVisible(false);
    }

    private void erro(String msg) {
        lblErro.setText(msg);
        lblErro.setVisible(true);
    }

    private TextField field(String prompt) {
        TextField textField = new TextField();
        textField.setPromptText(prompt);
        textField.setStyle(Styles.INPUT);
        textField.setMaxWidth(Double.MAX_VALUE);
        return textField;
    }

    private Label lbl(String text) {
        Label label = new Label(text + ":");
        label.setStyle(Styles.LABEL);
        return label;
    }
}
