package app;

import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

public class MainController {

    @FXML private VBox mainPane;
    @FXML private VBox wellnessPane;
    @FXML private VBox journalPane;

    // basically visibility toggles - Will change to be ENUM instead (yay so we can fill a fulfillment) and just toggle between the pane states
    @FXML
    private void showMainPane() {
        mainPane.setVisible(true);
        wellnessPane.setVisible(false);
        journalPane.setVisible(false);
    }

    @FXML
    private void showWellnessPane() {
        mainPane.setVisible(false);
        wellnessPane.setVisible(true);
        journalPane.setVisible(false);
    }

    @FXML
    private void showJournalPane() {
        mainPane.setVisible(false);
        wellnessPane.setVisible(false);
        journalPane.setVisible(true);
    }
} 