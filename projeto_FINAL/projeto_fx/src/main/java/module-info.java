module com.gestao {
    requires javafx.controls;
    requires javafx.fxml;

    opens ui to javafx.graphics, javafx.fxml;
    opens model to javafx.base;
    opens service to javafx.base;
    opens controller to javafx.base;
}
