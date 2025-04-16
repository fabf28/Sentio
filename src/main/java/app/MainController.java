package app;

import emotion.EmotionLog;
import emotion.EmotionLogs;
import emotion.EmotionTracker;
import enums.GUIState;
import ai.djl.ModelException;
import ai.djl.translate.TranslateException;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javafx.event.ActionEvent;
import java.util.*;
import javafx.scene.layout.HBox;
import util.Reader;
import util.Writer;

public class MainController {

    @FXML private VBox mainPane;
    @FXML private VBox wellnessPane;
    @FXML private VBox logPane;
    @FXML private VBox journalPane;
    @FXML private VBox logsContainer;
    @FXML private VBox loggingContainer;
    @FXML private HBox submittedContainer;
    @FXML private TextArea WellnessPaneDetailBox;
    @FXML private MenuItem TotalNegDays;
    @FXML private MenuItem TotalPosDays;

    private GUIState currentState;

    @FXML
    public void initialize() {
        currentState = GUIState.MAIN;
        updatePaneVisibility();
    }

    private void updatePaneVisibility() {
        mainPane.setVisible(currentState == GUIState.MAIN);
        wellnessPane.setVisible(currentState == GUIState.WELLNESS);
        logPane.setVisible(currentState == GUIState.LOG);
        journalPane.setVisible(currentState == GUIState.JOURNAL);
    }

    private void setState(GUIState newState) {
        currentState = newState;
        updatePaneVisibility();
    }

    @FXML
    private MenuItem LongestPosStreak;

    @FXML
    private MenuButton functionsDropdown;


    @FXML
    private TextArea feelings;

    @FXML
    private Label submitMsg;

    // basically visibility toggles - Will change to be ENUM instead (yay so we can fill a fulfillment) and just toggle between the pane states
    @FXML
    private void showMainPane() {
        setState(GUIState.MAIN);
        Writer.writeToCSV(EmotionLogs.logs);
    }

    @FXML
    private void showWellnessPane() {
        setState(GUIState.WELLNESS);
    }

    @FXML
    private void showLogPane() {
        setState(GUIState.LOG);
    }

    @FXML
    private void showJournalPane() {
        setState(GUIState.JOURNAL);

        if(logsContainer.getChildren().isEmpty()) {
            Label notice = new Label("Try loading your journal or create new logs! :P");
            notice.setStyle("-fx-background-color: #f0f0f0; -fx-font-size: 16; ");
            logsContainer.getChildren().add(notice);
        }
    }

    @FXML
    private void loadLogs() {
        // don't load if logs have already been loaded
        if(logsContainer.getChildren().size()>2) {
            return;
        }
        logsContainer.getChildren().clear(); // Clear existing logs
        Reader.readFromCSV();
        List<EmotionLog> logs = EmotionLogs.logs;
        
        if (logs.isEmpty()) {
            Label emptyLabel = new Label("No logs found");
            emptyLabel.setStyle("-fx-font-size: 16;");
            HBox centerBox = new HBox(emptyLabel);
            centerBox.setAlignment(Pos.CENTER);
            centerBox.setPrefWidth(Double.MAX_VALUE);
            logsContainer.getChildren().add(centerBox);
            return;
        }

        // sort logs by date and time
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
            logsContainer.getChildren().clear();
            showNoLogsMessage();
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

    @FXML
    void TotalPositiveEntries(ActionEvent event) {
        try {
            int count = EmotionTracker.totalPositiveEntries();
            WellnessPaneDetailBox.setText("You've had " + count + " positive entries in your log book.");
        } catch (Exception e) {
            WellnessPaneDetailBox.setText("Error counting positive entries: " + e.getMessage());
        }
    }

    @FXML
    void TotalNegativeEntries(ActionEvent event) {
        try {
            int count = EmotionTracker.totalNegativeEntries();
            WellnessPaneDetailBox.setText("You've had " + count + " negative entries in your log book.");
        } catch (Exception e) {
            WellnessPaneDetailBox.setText("Error counting negative entries: " + e.getMessage());
        }
    }

    public void ShowOldest(ActionEvent actionEvent) {
        logsContainer.getChildren().clear();
        List<EmotionLog> logs = EmotionLogs.logs;
        if (logs.isEmpty()) {
            showNoLogsMessage();
            return;
        }
        // make the oldestLog function return this.. will address
        EmotionLog oldestLog = logs.get(0);
        EmotionLog.EmotionLogComparator comparator = new EmotionLog.EmotionLogComparator();
        for (EmotionLog log : logs) {
            if (comparator.compare(log, oldestLog) < 0) {
                oldestLog = log;
            }
        }

        VBox logCard = createLogPreviewCard(oldestLog);
        logsContainer.getChildren().add(logCard);
    }

    public void ShowAllNeg(ActionEvent actionEvent) {
        logsContainer.getChildren().clear();
        List<EmotionLog> logs = EmotionLogs.logs;
        if (logs.isEmpty()) {
            showNoLogsMessage();
            return;
        }

        List<EmotionLog> negativeLogs = new ArrayList<>();
        for (EmotionLog log : logs) {
            if (log.getScore() <= 5) { // 5 and below are considered negative
                negativeLogs.add(log);
            }
        }

        if (negativeLogs.isEmpty()) {
            Label noNegLabel = new Label("No negative logs found");
            noNegLabel.setStyle("-fx-font-size: 16;");
            HBox centerBox = new HBox(noNegLabel);
            centerBox.setAlignment(Pos.CENTER);
            centerBox.setPrefWidth(Double.MAX_VALUE);
            logsContainer.getChildren().add(centerBox);
            return;
        }
        negativeLogs.sort(new EmotionLog.EmotionLogComparator());
        
        // display all negative logs
        for (EmotionLog log : negativeLogs) {
            VBox logCard = createLogPreviewCard(log);
            logsContainer.getChildren().add(logCard);
        }
    }

    public void ShowAllPos(ActionEvent actionEvent) {
        logsContainer.getChildren().clear();
        List<EmotionLog> logs = EmotionLogs.logs;
        
        if (logs.isEmpty()) {
            showNoLogsMessage();
            return;
        }

        List<EmotionLog> positiveLogs = new ArrayList<>();
        for (EmotionLog log : logs) {
            if (log.getScore() > 5) { // Above 5 is considered positive
                positiveLogs.add(log);
            }
        }

        if (positiveLogs.isEmpty()) {
            Label noPosLabel = new Label("No positive logs found");
            noPosLabel.setStyle("-fx-font-size: 16;");
            HBox centerBox = new HBox(noPosLabel);
            centerBox.setAlignment(Pos.CENTER);
            centerBox.setPrefWidth(Double.MAX_VALUE);
            logsContainer.getChildren().add(centerBox);
            return;
        }

        positiveLogs.sort(new EmotionLog.EmotionLogComparator());
        
        // Display all positive logs
        for (EmotionLog log : positiveLogs) {
            VBox logCard = createLogPreviewCard(log);
            logsContainer.getChildren().add(logCard);
        }
    }

    private void showNoLogsMessage() {
        Label emptyLabel = new Label("No logs found");
        emptyLabel.setStyle("-fx-font-size: 16;");
        HBox centerBox = new HBox(emptyLabel);
        centerBox.setAlignment(Pos.CENTER);
        centerBox.setPrefWidth(Double.MAX_VALUE);
        logsContainer.getChildren().add(centerBox);
    }

    public void MostNegLogs(ActionEvent actionEvent) {
        logsContainer.getChildren().clear();
        List<EmotionLog> logs = EmotionTracker.mostNegativeDays();
        for (EmotionLog log : logs) {
            VBox logCard = createLogPreviewCard(log);
            logsContainer.getChildren().add(logCard);
        }
    }

    public void MostPosLogs(ActionEvent actionEvent) {
        logsContainer.getChildren().clear();
        List<EmotionLog> logs = EmotionTracker.mostPositiveDays();
        for (EmotionLog log : logs) {
            VBox logCard = createLogPreviewCard(log);
            logsContainer.getChildren().add(logCard);
        }

    }

    public void ShowAll(ActionEvent actionEvent) {
        logsContainer.getChildren().clear();
        List<EmotionLog> logs = EmotionLogs.logs;
        for (EmotionLog log : logs) {
            VBox logCard = createLogPreviewCard(log);
            logsContainer.getChildren().add(logCard);
        }
    }

    public void submitFeelings(){
        loggingContainer.setVisible(false);
        submittedContainer.setVisible(true);
        String entry = feelings.getText();
        try {
            EmotionLogs.logFeelings(entry);
        } catch (Exception e) {
            e.printStackTrace();
        }
        submitMsg.setText("Feelings submitted");
    }

    public void resetLogPane(){
        feelings.setText("");
        submittedContainer.setVisible(false);
        loggingContainer.setVisible(true);
        submitMsg.setText("Loading...");
        showMainPane();
    }

    @FXML
    private void showPopup(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        String text = "Authors: Favour I, Rumeza F, Subomi I \nEmail: rumeza.fatima@ucalgary.ca\nVersion: v1.0\nThis is an emotion tracker using sentiment analysis,";
        alert.setTitle("About");
        alert.setHeaderText("Message");
        alert.setContentText(text);
        alert.showAndWait();
    }

    @FXML
    private void showDate(ActionEvent event) {
        LocalDate today = LocalDate.now();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        String text = "Today's Date: " + today;
        alert.setTitle("About");
        alert.setHeaderText("Message");
        alert.setContentText(text);
        alert.showAndWait();
    }
}