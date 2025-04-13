module app {
    requires ai.djl.api;
    requires ai.djl.tokenizers;
    requires org.json;
    requires javafx.controls;
    requires javafx.fxml;

    exports app;
    opens app to javafx.fxml;
}