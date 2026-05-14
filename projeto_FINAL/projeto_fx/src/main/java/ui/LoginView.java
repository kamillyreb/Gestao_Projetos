package ui;
 
import controller.AuthController;
import controller.Resultado;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.control.ScrollPane.ScrollBarPolicy;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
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
 
    public LoginView() {
    }
 
    public Scene getScene() {
        BorderPane root = new BorderPane();
        root.setPrefSize(900.0, 600.0);
        VBox left = this.buildLeftPanel();
        VBox right = this.buildRightPanel();
        left.visibleProperty().bind(root.widthProperty().greaterThan(760));
        left.managedProperty().bind(left.visibleProperty());
        root.setLeft(left);
        ScrollPane rightScroll = new ScrollPane(right);
        rightScroll.setFitToWidth(true);
        rightScroll.setFitToHeight(true);
        rightScroll.setHbarPolicy(ScrollBarPolicy.NEVER);
        rightScroll.setVbarPolicy(ScrollBarPolicy.AS_NEEDED);
        root.setCenter(rightScroll);
        return new Scene(root, 900.0, 600.0);
    }
 
    private VBox buildLeftPanel() {
        VBox panel = new VBox(16.0);
        panel.setAlignment(Pos.CENTER);
        panel.setPadding(new Insets(48.0));
        panel.setStyle("-fx-background-color: #1a1a2e;");
        panel.setMinWidth(320.0);
        panel.setPrefWidth(420.0);
 
        // Linha vermelha decorativa
        Region linha = new Region();
        linha.setPrefHeight(3);
        linha.setPrefWidth(200);
        linha.setStyle("-fx-background-color: #e63946;");
 
        // Nome »Nexxus
        Label title = new Label("»Nexxus");
        title.setStyle("-fx-font-size: 36px; -fx-font-weight: bold; -fx-text-fill: #e63946;");
 
        // Subtítulo
        Label sub = new Label("A Nexxus que conecta equipes & projetos");
        sub.setStyle("-fx-font-size: 13px; -fx-text-fill: #94a3b8; -fx-font-style: italic;");
        sub.setTextAlignment(TextAlignment.CENTER);
 
        // Engrenagens decorativas (usando texto unicode)
        Label gears = new Label("⚙  ⚙  ⚙");
        gears.setStyle("-fx-font-size: 38px; -fx-text-fill: #e63946;");
 
        Region spacer = new Region();
        spacer.setPrefHeight(20.0);
 
        // Linha separadora
        Region linha2 = new Region();
        linha2.setPrefHeight(1);
        linha2.setPrefWidth(200);
        linha2.setStyle("-fx-background-color: #2d2d44;");
 
        // Features
        VBox features = new VBox(10.0);
        features.setAlignment(Pos.CENTER_LEFT);
        String[] itens = new String[]{
            "▸ Gestão completa de projetos",
            "▸ Controle de equipes",
            "▸ Acompanhamento de tarefas",
            "▸ Relatórios de desempenho"
        };
        for (String item : itens) {
            Label label = new Label(item);
            label.setStyle("-fx-font-size: 13px; -fx-text-fill: #cbd5e1;");
            features.getChildren().add(label);
        }
 
        panel.getChildren().addAll(linha, title, sub, gears, spacer, linha2, features);
        return panel;
    }
 
    private VBox buildRightPanel() {
        VBox panel = new VBox(20.0);
        panel.setAlignment(Pos.CENTER);
        panel.setPadding(new Insets(48.0, 52.0, 48.0, 52.0));
        panel.setStyle("-fx-background-color: #f8f9fa;");
        panel.setMinWidth(360.0);
 
        this.lblTitulo = new Label("Bem-vindo de volta");
        this.lblTitulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #1e293b;");
 
        this.lblSub = new Label("Faça login para continuar");
        this.lblSub.setStyle("-fx-font-size: 13px; -fx-text-fill: #64748b;");
 
        VBox card = new VBox(14.0);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 8; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 8, 0, 0, 2); -fx-padding: 28;");
        card.setFillWidth(true);
        card.setMaxWidth(360.0);
 
        this.fLogin = this.field("Login");
        this.fSenha = new PasswordField();
        this.fSenha.setPromptText("Senha");
        this.fSenha.setStyle("-fx-background-radius: 6; -fx-border-radius: 6; -fx-border-color: #e2e8f0; -fx-border-width: 1; -fx-padding: 8; -fx-font-size: 13px;");
        this.fSenha.setMaxWidth(Double.MAX_VALUE);
 
        this.fNome = this.field("Nome completo");
        this.fCpf = this.field("CPF");
        this.fEmail = this.field("E-mail");
        this.fCargo = this.field("Cargo");
        this.cbPerfil = new ComboBox<>(FXCollections.observableArrayList("administrador", "gerente", "colaborador"));
        this.cbPerfil.setPromptText("Perfil");
        this.cbPerfil.setStyle("-fx-background-radius: 6; -fx-border-radius: 6; -fx-border-color: #e2e8f0; -fx-border-width: 1; -fx-padding: 8; -fx-font-size: 13px;");
        this.cbPerfil.setMaxWidth(Double.MAX_VALUE);
 
        this.cadastroExtras = new VBox(10.0,
            this.lbl("Nome completo"), this.fNome,
            this.lbl("CPF"), this.fCpf,
            this.lbl("E-mail"), this.fEmail,
            this.lbl("Cargo"), this.fCargo,
            this.lbl("Perfil"), this.cbPerfil
        );
        this.cadastroExtras.setVisible(false);
        this.cadastroExtras.setManaged(false);
 
        this.lblErro = new Label();
        this.lblErro.setStyle("-fx-text-fill: #e63946; -fx-font-size: 12px;");
        this.lblErro.setVisible(false);
 
        this.btnAcao = new Button("Entrar");
        this.btnAcao.setStyle(
            "-fx-background-color: #e63946; " +
            "-fx-text-fill: white; " +
            "-fx-background-radius: 6; " +
            "-fx-font-size: 14px; " +
            "-fx-padding: 12 0 12 0; " +
            "-fx-cursor: hand; " +
            "-fx-font-weight: bold;"
        );
        this.btnAcao.setMaxWidth(Double.MAX_VALUE);
        this.btnAcao.setOnAction(e -> this.handleAcao());
        this.fLogin.setOnAction(e -> this.handleAcao());
        this.fSenha.setOnAction(e -> this.handleAcao());
 
        card.getChildren().addAll(
            this.lbl("Login"), this.fLogin,
            this.lbl("Senha"), this.fSenha,
            this.cadastroExtras,
            this.lblErro,
            this.btnAcao
        );
 
        this.lblAlternar = new Label("Não tem conta? Cadastre-se");
        this.lblAlternar.setStyle("-fx-font-size: 13px; -fx-text-fill: #e63946; -fx-cursor: hand;");
        this.lblAlternar.setOnMouseClicked(e -> this.alternarModo());
 
        panel.getChildren().addAll(this.lblTitulo, this.lblSub, card, this.lblAlternar);
        return panel;
    }
 
    private void handleAcao() {
        this.lblErro.setVisible(false);
        if (this.modoLogin) {
            Usuario usuario = this.controller.autenticar(this.fLogin.getText(), this.fSenha.getText());
            if (usuario == null) {
                this.erro("Login ou senha incorretos.");
            } else {
                App.showScene((new MainView()).getScene());
            }
        } else {
            Resultado resultado = this.controller.cadastrar(
                this.fNome.getText(), this.fCpf.getText(), this.fEmail.getText(),
                this.fCargo.getText(), this.fLogin.getText(), this.fSenha.getText(),
                this.cbPerfil.getValue()
            );
            if (!resultado.sucesso()) {
                this.erro(resultado.mensagem());
            } else {
                App.showScene((new MainView()).getScene());
            }
        }
    }
 
    private void alternarModo() {
        this.modoLogin = !this.modoLogin;
        this.lblTitulo.setText(this.modoLogin ? "Bem-vindo de volta" : "Criar conta");
        this.lblSub.setText(this.modoLogin ? "Faça login para continuar" : "Preencha os dados para se cadastrar");
        this.btnAcao.setText(this.modoLogin ? "Entrar" : "Cadastrar e entrar");
        this.lblAlternar.setText(this.modoLogin ? "Não tem conta? Cadastre-se" : "Já tem conta? Fazer login");
        this.cadastroExtras.setVisible(!this.modoLogin);
        this.cadastroExtras.setManaged(!this.modoLogin);
        this.lblErro.setVisible(false);
    }
 
    private void erro(String msg) {
        this.lblErro.setText(msg);
        this.lblErro.setVisible(true);
    }
 
    private TextField field(String prompt) {
        TextField textField = new TextField();
        textField.setPromptText(prompt);
        textField.setStyle("-fx-background-radius: 6; -fx-border-radius: 6; -fx-border-color: #e2e8f0; -fx-border-width: 1; -fx-padding: 8; -fx-font-size: 13px;");
        textField.setMaxWidth(Double.MAX_VALUE);
        return textField;
    }
 
    private Label lbl(String text) {
        Label label = new Label(text + ":");
        label.setStyle("-fx-font-size: 13px; -fx-text-fill: #64748b;");
        return label;
    }
}
