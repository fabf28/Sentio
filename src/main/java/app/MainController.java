package app;

import emotion.EmotionLog;
import emotion.EmotionLogs;
import emotion.EmotionTracker;
import enums.GUIState;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.layout.Priority;
import javafx.scene.chart.CategoryAxis;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javafx.event.ActionEvent;
import java.util.*;
import javafx.scene.layout.HBox;
import util.Reader;
import util.Writer;
import javafx.stage.FileChooser;
import java.io.File;
import java.io.IOException;
/**
 * Class responsible for controlling JavaFX components in Main.fxml
 *
 * @author Rumeza Fatima, Subomi Ibitowa, Favour Iheanyichukwu
 * @date 16/4/25
 * @tutorial T12
 */
public class MainController {

    @FXML private VBox mainPane;
    @FXML private VBox wellnessPane;
    @FXML private VBox logPane;
    @FXML private VBox journalPane;
    @FXML private VBox logsContainer;
    @FXML private TextArea WellnessPaneDetailBox;
    @FXML private TextArea feelings;
    @FXML private Label dateRangeLabel;
    @FXML private Label currentDate;
    @FXML private Label graphPlaceholder;
    @FXML private Label statusLabel;
    
    private LineChart<String, Number> mainChart;
    private LineChart<String, Number> wellnessChart;

    private GUIState currentState;

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("MMM dd");
    private static final DateTimeFormatter CURRENT_DATE_FORMATTER = DateTimeFormatter.ofPattern("MMMM dd, yyyy");

    private LocalDate currentStartDate;
    private List<LocalDate> allDates = new ArrayList<>();

    @FXML
    public void initialize() {
        currentState = GUIState.MAIN;
        setupCharts();
        updatePaneVisibility();
        
        // Set current date in the navigation bar
        currentDate.setText(LocalDate.now().format(CURRENT_DATE_FORMATTER));
    }

    /**
     * Function to updates status in bottom of screen after an operation
     * @param message
     */
    private void updateStatus(String message) {
        statusLabel.setText(message);
    }

    /**
     * Function to initialize charts
     */
    private void setupCharts() {
        // use category axis for the dates
        CategoryAxis xAxisMain = new CategoryAxis();
        NumberAxis yAxisMain = new NumberAxis(0, 10, 1);
        CategoryAxis xAxisWellness = new CategoryAxis();
        NumberAxis yAxisWellness = new NumberAxis(0, 10, 1);

        mainChart = new LineChart<>(xAxisMain, yAxisMain);
        wellnessChart = new LineChart<>(xAxisWellness, yAxisWellness);

        configureChart(mainChart, "Mood Trend");
        configureChart(wellnessChart, "Detailed Mood Analysis");

        mainPane.getChildren().add(2, mainChart);
        wellnessPane.getChildren().add(1, wellnessChart);

        VBox.setVgrow(mainChart, Priority.ALWAYS);
        VBox.setVgrow(wellnessChart, Priority.ALWAYS);

        updateAllDates();
        updateMainChartVisibility();
    }

    /**
     * Function to stylize charts
     */
    private void configureChart(LineChart<String, Number> chart, String title) {
        chart.setTitle(title);
        chart.setCreateSymbols(true);
        chart.setAnimated(false);
        chart.setLegendVisible(false);
        chart.getXAxis().setLabel("Date");
        chart.getYAxis().setLabel("Mood Score");
        chart.setMinHeight(200);
        chart.setStyle("-fx-background-color: transparent;");
        
        // style the chart
        chart.getXAxis().setTickLabelRotation(45);
        chart.getXAxis().setTickLabelGap(10);
        chart.getXAxis().setStyle("-fx-text-fill: #2b231b;");
        chart.getYAxis().setStyle("-fx-text-fill: #2b231b;");
        
        // set the line color and style
        chart.lookupAll(".chart-series-line").forEach(node -> 
            node.setStyle("-fx-stroke: #2b231b; -fx-stroke-width: 2px;")
        );
        
        // set the line colors
        chart.lookupAll(".chart-line-symbol").forEach(node ->
            node.setStyle("-fx-background-color: #2b231b, white; -fx-background-insets: 0, 2;")
        );

        chart.setVerticalGridLinesVisible(true);
        chart.setHorizontalGridLinesVisible(true);
        chart.setVerticalZeroLineVisible(false);

        chart.lookupAll(".axis").forEach(node ->
            node.setStyle("-fx-tick-label-fill: #2b231b;")
        );
        chart.lookup(".chart-title").setStyle("-fx-text-fill: #2b231b;");
    }

    /**
     * Handles adding dates to category axis based on changes (10 + days, 10 - days) - only 10 days are shown at a time
     */
    private void updateAllDates() {
        allDates.clear();
        List<EmotionLog> logs = EmotionLogs.logs;
        
        if (!logs.isEmpty()) {
            Set<LocalDate> uniqueDates = new HashSet<>();

            for (EmotionLog log : logs) {
                uniqueDates.add(log.getDate());
            }

            allDates = new ArrayList<>(uniqueDates);
            // sort the dates
            Collections.sort(allDates);
        }
    }

    /**
     * Toggles previous 10 days of data in the wellness chart
     */
    @FXML
    private void previousTenDays() {
        if (currentStartDate != null) {
            // move back exactly 10 days
            currentStartDate = currentStartDate.minusDays(10);
            updateWellnessChart();
        }
    }
    /**
     * Toggles next 10 days of data in the wellness chart
     */
    @FXML
    private void nextTenDays() {
        if (currentStartDate != null) {
            // move forward exactly 10 days
            currentStartDate = currentStartDate.plusDays(10);
            updateWellnessChart();
        }
    }

    /**
     * Refreshes wellness chart is new data is added or user views 10 next days or 10 prev days
     */
    private void updateWellnessChart() {
        wellnessChart.getData().clear();
        
        if (currentStartDate == null || allDates.isEmpty()) {
            dateRangeLabel.setText("No data available");
            return;
        }

        List<LocalDate> displayDates = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            displayDates.add(currentStartDate.plusDays(i));
        }
        
        String startDateStr = displayDates.get(0).format(DATE_FORMATTER);
        String endDateStr = displayDates.get(displayDates.size() - 1).format(DATE_FORMATTER);
        dateRangeLabel.setText(startDateStr + " - " + endDateStr);

        Map<LocalDate, Double> dailyAverages = EmotionTracker.calculateDailyAverages();
        
        XYChart.Series<String, Number> wellnessSeries = new XYChart.Series<>();
        
        // add data points for all 10 days, creating empty points for days without data
        for (LocalDate date : displayDates) {
            String formattedDate = date.format(DATE_FORMATTER);
            XYChart.Data<String, Number> dataPoint;
            if (dailyAverages.containsKey(date)) {
                double avgScore = dailyAverages.get(date);
                dataPoint = new XYChart.Data<>(formattedDate, avgScore);
            } else {
                // null value for days without data
                dataPoint = new XYChart.Data<>(formattedDate, null);
            }
            wellnessSeries.getData().add(dataPoint);
        }

        wellnessChart.getData().add(wellnessSeries);

        String lineStyle = "-fx-stroke: #2b231b; -fx-stroke-width: 2px;";
        wellnessSeries.getNode().setStyle(lineStyle);
        
        String pointStyle = "-fx-background-color: #2b231b, white; -fx-background-insets: 0, 2; -fx-background-radius: 5px; -fx-padding: 5px;";
        for (XYChart.Data<String, Number> data : wellnessSeries.getData()) {
            if (data.getNode() != null && data.getYValue() != null) {
                data.getNode().setStyle(pointStyle);
            }
        }
    }

    /**
     * handles whether charts should be loaded based on whether logs have been loaded
     */
    private void updateCharts() {
        mainChart.getData().clear();
        
        List<EmotionLog> logs = EmotionLogs.logs;
        if (logs.isEmpty()) {
            return;
        }

        updateAllDates();

        if (currentStartDate == null && !allDates.isEmpty()) {
            currentStartDate = allDates.get(0);
        }

        updateMainChart();
        updateWellnessChart();
    }

    /**
     * Refreshes main chart to show data from 10 most recent days
     */
    private void updateMainChart() {
        mainChart.getData().clear();

        Map<LocalDate, Double> dailyAverages = EmotionTracker.calculateDailyAverages();
        
        List<LocalDate> sortedDates = new ArrayList<>(dailyAverages.keySet());
        Collections.sort(sortedDates);
        
        //  most recent date
        if (sortedDates.isEmpty()) {
            return;
        }
        
        LocalDate mostRecentDate = sortedDates.get(sortedDates.size() - 1);
        
        // main chart always shows 10 most recent wellness days
        List<LocalDate> displayDates = new ArrayList<>();
        for (int i = 9; i >= 0; i--) {
            displayDates.add(mostRecentDate.minusDays(i));
        }

        XYChart.Series<String, Number> mainSeries = new XYChart.Series<>();
        
        // data points for all 10 days, creating empty points for days without data
        for (LocalDate date : displayDates) {
            String formattedDate = date.format(DATE_FORMATTER);
            XYChart.Data<String, Number> dataPoint;
            if (dailyAverages.containsKey(date)) {
                double avgScore = dailyAverages.get(date);
                dataPoint = new XYChart.Data<>(formattedDate, avgScore);
            } else {
                // null value for days without data
                dataPoint = new XYChart.Data<>(formattedDate, null);
            }
            mainSeries.getData().add(dataPoint);
        }
        
        mainChart.getData().add(mainSeries);

        String lineStyle = "-fx-stroke: #2b231b; -fx-stroke-width: 2px;";
        mainSeries.getNode().setStyle(lineStyle);
        
        String pointStyle = "-fx-background-color: #2b231b, white; -fx-background-insets: 0, 2; -fx-background-radius: 5px; -fx-padding: 5px;";
        for (XYChart.Data<String, Number> data : mainSeries.getData()) {
            if (data.getNode() != null && data.getYValue() != null) {
                data.getNode().setStyle(pointStyle);
            }
        }
    }
    /**
     * Handles visibility of journal pane
     */
    private void updatePaneVisibility() {
        mainPane.setVisible(currentState == GUIState.MAIN);
        wellnessPane.setVisible(currentState == GUIState.WELLNESS);
        logPane.setVisible(currentState == GUIState.LOG);
        journalPane.setVisible(currentState == GUIState.JOURNAL);
    }
    /**
     * Used to toggle between the states of the pane using our enum
     */
    private void setState(GUIState newState) {
        currentState = newState;
        updatePaneVisibility();
    }
    /**
     * Handles visibility of main pane
     */
    @FXML
    private void showMainPane() {
        setState(GUIState.MAIN);
        updateCharts();
        updateStatus("");
    }
    /**
     * Handles visibility of wellness pane
     */
    @FXML
    private void showWellnessPane() {
        setState(GUIState.WELLNESS);
        updateWellnessChart();
        updateStatus("");
    }
    /**
     * Handles visibility of log pane
     */
    @FXML
    private void showLogPane() {
        setState(GUIState.LOG);
        updateStatus("");
    }
    /**
     * Handles visibility of journal pane
     */
    @FXML
    private void showJournalPane() {
        setState(GUIState.JOURNAL);
        updateStatus("");

        refreshLogsDisplay();
    }
    /**
     * Function that loads logs from a csv file using filechooser
     */
    @FXML
    private void loadLogs() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open Log File");
        fileChooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("CSV Files", "*.csv")
        );
        fileChooser.setInitialFileName("logs.csv");
        
        File selectedFile = fileChooser.showOpenDialog(mainPane.getScene().getWindow());
        if (selectedFile == null) {
            selectedFile = new File("logs.csv");
        }
        
        logsContainer.getChildren().clear();
        try {
            Reader.readFromCSV(selectedFile);
            refreshLogsDisplay();
            updateAllDates();
            updateMainChartVisibility();
            updateStatus("Logs loaded successfully from " + selectedFile.getName());
        } catch (Exception e) {
            updateStatus("Error loading logs: " + e.getMessage());
        }
    }
    /**
     * Helper function to refresh log display if an operation like clear or load is called or if another log was created
     */
    private void refreshLogsDisplay() {
        logsContainer.getChildren().clear();
        List<EmotionLog> logs = EmotionLogs.logs;
        
        if (logs.isEmpty()) {
            showNoLogsMessage();
            return;
        }

        // Sort logs by date and time
        logs.sort(new EmotionLog.EmotionLogComparator());
        updateStatus("Logs loaded!");

        for (EmotionLog log : logs) {
            // Create a preview card for each log
            VBox logCard = createLogPreviewCard(log);
            logsContainer.getChildren().add(logCard);
        }
    }
    /**
     * Turns log objects into preview cards to populate log container
     * @param log
     */
    private VBox createLogPreviewCard(EmotionLog log) {
        VBox card = new VBox(5);
        card.setStyle("-fx-background-color: #f8efc2; -fx-padding: 10; -fx-background-radius: 5;");
        card.setPrefWidth(logsContainer.getWidth() - 20);
        String dateStr = log.getDate().format(DateTimeFormatter.ofPattern("MMM dd, yyyy"));
        String timeStr = log.getTime().format(DateTimeFormatter.ofPattern("HH:mm"));
        Label dateTimeLabel = new Label(dateStr + " at " + timeStr);
        dateTimeLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #2b231b");

        // this creates preview of the entry (first 50 characters)
        String previewText = log.getEntry();
        if (previewText.length() > 50) {
            previewText = previewText.substring(0, 47) + "...";
        }
        Label previewLabel = new Label(previewText);
        previewLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #2b231b");

        // add sentiment score - for now we will round it to 2 decimal places (change?)
        Label scoreLabel = new Label(String.format("Mood Score: %.1f", log.getScore()));
        scoreLabel.setStyle(" -fx-text-fill: #2b231b");
        
        card.getChildren().addAll(dateTimeLabel, previewLabel, scoreLabel);

        // if someone clicks on the card should pop up a view with all of the log details
        card.setOnMouseClicked(e -> showLogDetails(log));

        return card;
    }
    /**
     * Function that triggers a popup associated with each log preview card to view the log's full entry
     * @param log
     */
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
    /**
     * Handler to clear users log by giving them an alert
     */
    @FXML
    private void clearLogs() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Clear Logs");
        alert.setHeaderText("Are you sure you want to clear all logs?");
        alert.setContentText("This action cannot be undone.");

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            EmotionLogs.clearLogs();
            showNoLogsMessage();
            updateStatus("Logs cleared successfully.");
            refreshLogsDisplay();
        }
    }
    /**
     * Wellness Analysis function for the wellness pane to show average sentiment score
     * @param event
     */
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
    /**
     * Wellness Analysis function for the wellness pane to show highest mood improvement
     * @param event
     */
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
    /**
     * Wellness Analysis function for the wellness pane to show total neg entries
     * @param event
     */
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
    /**
     * Wellness Analysis function for the wellness pane to show total pos entries
     * @param event
     */
    @FXML
    void TotalPositiveEntries(ActionEvent event) {
        try {
            int count = EmotionTracker.totalPositiveEntries();
            WellnessPaneDetailBox.setText("You've had " + count + " positive entries in your log book.");
        } catch (Exception e) {
            WellnessPaneDetailBox.setText("Error counting positive entries: " + e.getMessage());
        }
    }
    /**
     * Wellness Analysis function for the wellness pane to show total neg entries
     * @param event
     */
    @FXML
    void TotalNegativeEntries(ActionEvent event) {
        try {
            int count = EmotionTracker.totalNegativeEntries();
            WellnessPaneDetailBox.setText("You've had " + count + " negative entries in your log book.");
        } catch (Exception e) {
            WellnessPaneDetailBox.setText("Error counting negative entries: " + e.getMessage());
        }
    }
    /**
     * Filter function for journal pane to show the oldest log
     * @param actionEvent
     */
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
        updateStatus("Showing oldest entry");
    }
    /**
     * Filter function for journal pane to show all negative logs
     * @param actionEvent
     */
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
            noNegLabel.setStyle("-fx-font-size: 16; -fx-text-fill: #2b231b");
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

        updateStatus("Showing all negative logs");
    }
    /**
     * Filter function for journal pane to show all positive logs
     * @param actionEvent
     *
     */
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
            noPosLabel.setStyle("-fx-font-size: 16; -fx-text-fill: #2b231b");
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

        updateStatus("Showing all positive logs");
    }
    /**
     * Helper function to display "no logs" if no logs are loaded/empty
     */
    private void showNoLogsMessage() {
        Label emptyLabel = new Label("No logs found");
        emptyLabel.setStyle("-fx-font-size: 16; -fx-text-fill: #2b231b");
        HBox centerBox = new HBox(emptyLabel);
        centerBox.setAlignment(Pos.CENTER);
        centerBox.setPrefWidth(Double.MAX_VALUE);
        logsContainer.getChildren().add(centerBox);
    }
    /**
     * Filter function for journal pane to show top 5 negative logs
     * @param actionEvent
     */
    public void MostNegLogs(ActionEvent actionEvent) {
        logsContainer.getChildren().clear();
        List<EmotionLog> logs = EmotionTracker.mostNegativeDays();
        for (EmotionLog log : logs) {
            VBox logCard = createLogPreviewCard(log);
            logsContainer.getChildren().add(logCard);
        }

        updateStatus("Showing most negative logs");
    }
    /**
     * Filter function for journal pane to show top 5 positive logs
     * @param actionEvent
     */
    public void MostPosLogs(ActionEvent actionEvent) {
        logsContainer.getChildren().clear();
        List<EmotionLog> logs = EmotionTracker.mostPositiveDays();
        for (EmotionLog log : logs) {
            VBox logCard = createLogPreviewCard(log);
            logsContainer.getChildren().add(logCard);
        }
        updateStatus("Showing most positive logs");

    }
    /**
     * Filter function for the journal pane that removes filters
     * @param actionEvent
     */
    public void ShowAll(ActionEvent actionEvent) {
        logsContainer.getChildren().clear();
        List<EmotionLog> logs = EmotionLogs.logs;
        for (EmotionLog log : logs) {
            VBox logCard = createLogPreviewCard(log);
            logsContainer.getChildren().add(logCard);
        }

        updateStatus("");
    }
    /**
     * Handles creating new log and adding it to EmotionLogs Object
     */
    public void submitFeelings() {
        String entry = feelings.getText();
        try {
            EmotionLogs.logFeelings(entry);
            updateAllDates();
            updateMainChartVisibility();
            feelings.clear();
            statusLabel.setText("Feelings submitted successfully");
        } catch (Exception e) {
            e.printStackTrace();
            statusLabel.setText("Error submitting feelings: " + e.getMessage());
        }
    }
    /**
     * Handles saving users logs to a csv file
     */
    @FXML
    private void saveLogs() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Log File");
        fileChooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("CSV Files", "*.csv")
        );
        fileChooser.setInitialFileName("logs.csv");
        
        File selectedFile = fileChooser.showSaveDialog(mainPane.getScene().getWindow());
        if (selectedFile != null) {
            try {
                Writer.writeToCSV(selectedFile, EmotionLogs.logs);
                updateStatus("Logs saved successfully to " + selectedFile.getName());
            } catch (IOException e) {
                updateStatus("Error saving logs: " + e.getMessage());
            }
        }
    }
    /**
     * About popup that shows information about our project
     */
    @FXML
    private void showPopup(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        String text = "Authors: Favour I, Rumeza F, Subomi I \nEmail: rumeza.fatima@ucalgary.ca\nVersion: v1.0\nThis is an emotion tracker using sentiment analysis,";
        alert.setTitle("About");
        alert.setHeaderText("Message");
        alert.setContentText(text);
        alert.showAndWait();
    }

    /**
     * Handles rendering MainChart if the User has data across multiple days
     */
    private void updateMainChartVisibility() {
        boolean hasMultipleDays = allDates.size() > 1;
        mainChart.setVisible(hasMultipleDays);
        mainChart.setManaged(hasMultipleDays);
        graphPlaceholder.setVisible(!hasMultipleDays);
        graphPlaceholder.setManaged(!hasMultipleDays);
        
        if (hasMultipleDays) {
            if (!allDates.isEmpty()) {
                currentStartDate = allDates.get(0);
            }
            updateCharts();
        }
    }

    /**
     * Loads an initial CSV file at program startup
     * @param file The CSV file to load
     */
    public void loadInitialCsv(File file) {
        try {
            Reader.readFromCSV(file);
            refreshLogsDisplay();
            updateAllDates();
            updateMainChartVisibility();
            updateStatus("Logs loaded successfully from " + file.getName());
        } catch (Exception e) {
            updateStatus("Error loading logs: " + e.getMessage());
        }
    }
} 