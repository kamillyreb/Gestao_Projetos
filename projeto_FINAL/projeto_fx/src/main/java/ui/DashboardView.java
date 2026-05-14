package ui;

import controller.DashboardController;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class DashboardView {
    private final DashboardController controller = new DashboardController();

    public Node getView() {
        VBox root = new VBox(24);
        root.setAlignment(Pos.TOP_LEFT);
        root.setFillWidth(true);

        Label title = new Label("Dashboard");
        title.setStyle(Styles.TITLE);

        FlowPane cards = new FlowPane(16, 16);
        cards.setPrefWrapLength(720);
        cards.getChildren().addAll(
            card("Usuarios", String.valueOf(controller.totalUsuarios()), "#3b82f6"),
            card("Projetos", String.valueOf(controller.totalProjetos()), "#8b5cf6"),
            card("Equipes", String.valueOf(controller.totalEquipes()), "#22c55e"),
            card("Tarefas", String.valueOf(controller.totalTarefas()), "#f59e0b")
        );

        Label subTitle = new Label("Status dos Projetos");
        subTitle.setStyle("-fx-font-size:16px; -fx-font-weight:bold; -fx-text-fill:#1e293b;");

        FlowPane statusCards = new FlowPane(12, 12);
        statusCards.setPrefWrapLength(720);
        statusCards.getChildren().addAll(
            statusCard("Planejados", controller.totalProjetosPorStatus("planejado"), "#64748b"),
            statusCard("Em andamento", controller.totalProjetosPorStatus("em andamento"), "#3b82f6"),
            statusCard("Concluidos", controller.totalProjetosPorStatus("concluido"), "#22c55e"),
            statusCard("Cancelados", controller.totalProjetosPorStatus("cancelado"), "#ef4444")
        );

        root.getChildren().addAll(title, cards, subTitle, statusCards);
        return root;
    }

    private VBox card(String titulo, String valor, String cor) {
        VBox box = new VBox(8);
        box.setStyle(Styles.CARD_BG + " -fx-padding: 20; -fx-pref-width: 160;");
        box.setAlignment(Pos.CENTER_LEFT);

        Label label = new Label(titulo);
        label.setStyle("-fx-font-size:13px; -fx-text-fill:#64748b;");

        Label value = new Label(valor);
        value.setStyle("-fx-font-size:32px; -fx-font-weight:bold; -fx-text-fill:" + cor + ";");

        box.getChildren().addAll(label, value);
        return box;
    }

    private VBox statusCard(String titulo, long valor, String cor) {
        VBox box = new VBox(6);
        box.setStyle(Styles.CARD_BG + " -fx-padding: 16; -fx-pref-width: 150;");
        box.setAlignment(Pos.CENTER_LEFT);

        Region bar = new Region();
        bar.setStyle("-fx-background-color:" + cor + "; -fx-pref-height:4; -fx-background-radius:2;");
        bar.setPrefWidth(40);

        Label label = new Label(titulo);
        label.setStyle("-fx-font-size:12px; -fx-text-fill:#64748b;");

        Label value = new Label(String.valueOf(valor));
        value.setStyle("-fx-font-size:26px; -fx-font-weight:bold; -fx-text-fill:" + cor + ";");

        box.getChildren().addAll(bar, label, value);
        return box;
    }
}
