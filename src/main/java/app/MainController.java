package app;

import javafx.fxml.FXML;
import javafx.scene.layout.VBox;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import java.time.format.DateTimeFormatter;
import javafx.event.ActionEvent;
import java.util.*;
import javafx.scene.layout.HBox;

public class MainController {

    @FXML private VBox mainPane;
    @FXML private VBox wellnessPane;
    @FXML private VBox logPane;
    @FXML private VBox journalPane;
    @FXML private VBox logsContainer;

    @FXML
    private MenuItem AvgSentScore;

    @FXML
    private MenuItem HighMoodImp;

    @FXML
    private MenuItem LongestPosStreak;

    @FXML
    private MenuButton functionsDropdown;

    @FXML
    private TextArea WellnessPaneDetailBox;

    // basically visibility toggles - Will change to be ENUM instead (yay so we can fill a fulfillment) and just toggle between the pane states
    @FXML
    private void showMainPane() {
        mainPane.setVisible(true);
        wellnessPane.setVisible(false);
        logPane.setVisible(false);
        journalPane.setVisible(false);
    }

    @FXML
    private void showWellnessPane() {
        mainPane.setVisible(false);
        wellnessPane.setVisible(true);
        logPane.setVisible(false);
        journalPane.setVisible(false);
    }

    @FXML
    private void showLogPane() {
        mainPane.setVisible(false);
        wellnessPane.setVisible(false);
        logPane.setVisible(true);
        journalPane.setVisible(false);
    }

    @FXML
    private void showJournalPane() {
        mainPane.setVisible(false);
        wellnessPane.setVisible(false);
        logPane.setVisible(false);
        journalPane.setVisible(true);

        if(logsContainer.getChildren().isEmpty()) {
            Label notice = new Label("Try loading your journal or create new logs! :P");
            notice.setStyle("-fx-background-color: #f0f0f0; -fx-font-size: 16; ");
            logsContainer.getChildren().add(notice);
        }

    }


    @FXML
    private void loadLogs() {
        logsContainer.getChildren().clear(); // Clear existing logs
        List<EmotionLog> logs = EmotionLogs.loadLogsFromFile();
        
        if (logs.isEmpty()) {
            Label emptyLabel = new Label("No logs found");
            emptyLabel.setStyle("-fx-font-size: 16;");
            HBox centerBox = new HBox(emptyLabel);
            centerBox.setAlignment(Pos.CENTER);
            centerBox.setPrefWidth(Double.MAX_VALUE);
            logsContainer.getChildren().add(centerBox);
            return;
        }

        // Sort logs by date and time
        logs.sort(new EmotionLog.EmotionLogComparator());

        for (EmotionLog log : logs) {
            // Create a preview card for each log
            VBox logCard = createLogPreviewCard(log);
            logsContainer.getChildren().add(logCard);
        }
    }

    private VBox createLogPreviewCard(EmotionLog log) {
        VBox card = new VBox(5);
        card.setStyle("-fx-background-color: #f0f0f0; -fx-padding: 10; -fx-background-radius: 5;");
        card.setPrefWidth(logsContainer.getWidth() - 20);
        String dateStr = log.getDate().format(DateTimeFormatter.ofPattern("MMM dd, yyyy"));
        String timeStr = log.getTime().format(DateTimeFormatter.ofPattern("HH:mm"));
        Label dateTimeLabel = new Label(dateStr + " at " + timeStr);
        dateTimeLabel.setStyle("-fx-font-weight: bold;");

        // this creates preview of the entry (first 50 characters)
        String previewText = log.getEntry();
        if (previewText.length() > 50) {
            previewText = previewText.substring(0, 47) + "...";
        }
        Label previewLabel = new Label(previewText);

        // add sentiment score - for now we will round it to 2 decimal places (change?)
        Label scoreLabel = new Label(String.format("Mood Score: %.1f", log.getScore()));
        
        card.getChildren().addAll(dateTimeLabel, previewLabel, scoreLabel);

        // if someone clicks on the card should pop up a view with all of the log details
        card.setOnMouseClicked(e -> showLogDetails(log));

        return card;
    }

    private void showLogDetails(EmotionLog log) {
        // create a popup to show the entire log information
        Stage popup = new Stage();
        popup.setTitle("Log Details");

        VBox content = new VBox(10);
        content.setPadding(new Insets(20));
        content.setAlignment(Pos.TOP_LEFT);

        String dateStr = log.getDate().format(DateTimeFormatter.ofPattern("MMMM dd, yyyy"));
        String timeStr = log.getTime().format(DateTimeFormatter.ofPattern("HH:mm"));

        Label dateTimeLabel = new Label("Date: " + dateStr);
        Label timeLabel = new Label("Time: " + timeStr);
        Label scoreLabel = new Label(String.format("Mood Score: %.1f", log.getScore()));

        TextArea entryArea = new TextArea(log.getEntry());
        entryArea.setWrapText(true);
        entryArea.setEditable(false); // we don't want logs to be editable
        entryArea.setPrefRowCount(5);

        Button closeButton = new Button("Close");
        closeButton.setOnAction(e -> popup.close());

        content.getChildren().addAll(
            dateTimeLabel,
            timeLabel,
            scoreLabel,
            new Label("Entry:"),
            entryArea,
            closeButton
        );

        Scene popupScene = new Scene(content, 400, 300);
        popup.setScene(popupScene);
        popup.show();
    }

    @FXML
    private void clearLogs() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Clear Logs");
        alert.setHeaderText("Are you sure you want to clear all logs?");
        alert.setContentText("This action cannot be undone.");

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            EmotionLogs.clearLogs();

            loadLogs(); // to refresh the view
        }
    }

    @FXML
    void AverageSentScore(ActionEvent event) {
        try {
            double avgScore = EmotionTracker.averageSentimentScore();
            String mood = avgScore > 5 ? "Positive" : "Negative";
            String result = String.format("Your average mood has been: %s (Score: %.2f)", mood, avgScore);
            WellnessPaneDetailBox.setText(result);
        } catch (IndexOutOfBoundsException e) {
            WellnessPaneDetailBox.setText("No log entries available to calculate average score.");
        } catch (Exception e) {
            WellnessPaneDetailBox.setText("Error calculating average sentiment: " + e.getMessage());
        }
    }

    @FXML
    void HighMoodImp(ActionEvent event) {
        try {
            int improvement = EmotionTracker.highestMoodImprovement();
            String result = String.format("Your greatest mood improvement jumped up by %d points\np.s we're proud of you", improvement);
            WellnessPaneDetailBox.setText(result);
        } catch (IndexOutOfBoundsException e) {
            WellnessPaneDetailBox.setText("No log entries available to calculate mood improvement.");
        } catch (Exception e) {
            WellnessPaneDetailBox.setText("Error calculating mood improvement: " + e.getMessage());
        }
    }

    @FXML
    void LongestPosStreak(ActionEvent event) {
        try {
            HashMap<String, String> streakData = EmotionTracker.longestPositiveStreak();
            String result = String.format("Your longest positive streak was: %s days\nBetween: %s to %s",
                    streakData.get("streak"),
                    streakData.get("streakStart"),
                    streakData.get("streakEnd"));
            WellnessPaneDetailBox.setText(result);
        } catch (IndexOutOfBoundsException e) {
            WellnessPaneDetailBox.setText("No log entries available to calculate streaks.");
        } catch (Exception e) {
            WellnessPaneDetailBox.setText("Error calculating positive streaks: " + e.getMessage());
        }
    }

    public void ShowOldest(ActionEvent actionEvent) {
    }

    public void ShowAllNeg(ActionEvent actionEvent) {
    }

    public void ShowAllPos(ActionEvent actionEvent) {
    }

    public void MostNegLogs(ActionEvent actionEvent) {
    }

    public void MostPosLogs(ActionEvent actionEvent) {
    }
} 