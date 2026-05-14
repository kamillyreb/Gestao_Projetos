package ui;
 
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
 
public class MainView {
    private ScrollPane contentArea;
    private Button activeButton;
 
    public Scene getScene() {
        BorderPane root = new BorderPane();
        contentArea = new ScrollPane();
        contentArea.setStyle(Styles.CONTENT_BG);
        contentArea.setPadding(new Insets(30));
        contentArea.setFitToWidth(true);
        contentArea.setFitToHeight(true);
        contentArea.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        contentArea.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
 
        root.setLeft(buildSidebar());
        root.setCenter(contentArea);
        showContent(new DashboardView().getView());
 
        return new Scene(root, 960, 640);
    }
 
    private VBox buildSidebar() {
        VBox sidebar = new VBox();
        sidebar.setStyle(Styles.SIDEBAR_BG);
        sidebar.setPrefWidth(210);
 
        Label logo = new Label("»Nexxus");
        logo.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: white; -fx-padding: 24 20 24 20;");
        sidebar.getChildren().add(logo);
 
        Region separator = new Region();
        separator.setStyle("-fx-background-color: #2d3f55; -fx-pref-height: 1;");
        sidebar.getChildren().add(separator);
 
        addMenu(sidebar, "Dashboard",  () -> new DashboardView().getView(),  true);
        addMenu(sidebar, "Usuários",   () -> new UsuariosView().getView(),   false);
        addMenu(sidebar, "Projetos",   () -> new ProjetosView().getView(),   false);
        addMenu(sidebar, "Equipes",    () -> new EquipesView().getView(),    false);
        addMenu(sidebar, "Tarefas",    () -> new TarefasView().getView(),    false);
        addMenu(sidebar, "Alocações",  () -> new AlocacoesView().getView(),  false);
        addMenu(sidebar, "Relatórios", () -> new RelatoriosView().getView(), false);
 
        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);
        sidebar.getChildren().add(spacer);
 
        Button logoutButton = new Button("Sair");
        logoutButton.setStyle(Styles.BTN_SIDEBAR);
        logoutButton.setMaxWidth(Double.MAX_VALUE);
        logoutButton.setOnAction(e -> App.showScene(new LoginView().getScene()));
        sidebar.getChildren().add(logoutButton);
        return sidebar;
    }
 
    private void addMenu(VBox sidebar, String label, ViewFactory viewFactory, boolean active) {
        Button button = new Button(label);
        button.setStyle(active ? Styles.BTN_SIDEBAR_ACTIVE : Styles.BTN_SIDEBAR);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setOnAction(e -> {
            setActive(button);
            showContent(viewFactory.create());
        });
 
        if (active) {
            activeButton = button;
        }
        sidebar.getChildren().add(button);
    }
 
    private void setActive(Button button) {
        if (activeButton != null) {
            activeButton.setStyle(Styles.BTN_SIDEBAR);
        }
        button.setStyle(Styles.BTN_SIDEBAR_ACTIVE);
        activeButton = button;
    }
 
    private void showContent(Node view) {
        contentArea.setContent(view);
    }
 
    private interface ViewFactory {
        Node create();
    }
}
