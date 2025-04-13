module cpsc233.project {
    requires ai.djl.api;
    requires ai.djl.tokenizers;
    requires org.json;
    requires javafx.controls;
    requires javafx.fxml;

    exports cpsc233.project;
    opens cpsc233.project to javafx.fxml;
}