package app;

import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.util.*;

public class MainController {

    @FXML private VBox mainPane;
    @FXML private VBox wellnessPane;
    @FXML private VBox journalPane;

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



} 