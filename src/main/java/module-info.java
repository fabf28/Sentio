module app {
    requires ai.djl.api;
    requires ai.djl.tokenizers;
    requires org.json;
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    exports app;
    opens app to javafx.fxml;
    exports shell;
    opens shell to javafx.fxml;
    exports emotion;
    opens emotion to javafx.fxml;
    exports enums;
    opens enums to javafx.fxml;
}