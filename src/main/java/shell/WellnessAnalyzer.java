package shell;

import emotion.EmotionLog;
import emotion.EmotionTracker;

import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
/**
 * Class that handles loading the wellness menu for shell
 *
 * @author Rumeza Fatima, Subomi Ibitowa, Favour Iheanyichukwu
 * @date 16/4/25
 * @tutorial T12
 */
public class WellnessAnalyzer {
    public static final Scanner sc = new Scanner(System.in);
    public static void viewWellness() {
        while(true) {
            System.out.println("\n ---Emotional Wellness Sub-Tracker ---");
            System.out.println("Enter a number to view the sub-function listed");
            System.out.println("1. View your most positive days");
            System.out.println("2. View your most negative days");
            System.out.println("3. View your total positive entries");
            System.out.println("4. View your total negative entries");
            System.out.println("5. View your average sentiment score");
            System.out.println("6. View your highest mood improvement");
            System.out.println("7. View your longest positive streak of days");
            System.out.println("8. View your oldest entry in the log");
            System.out.println("9. Exit");
            System.out.print("Please Enter your choice: ");

            int choice = EmotionTracker.getUserInput();

            if(choice == 1) {
                List<EmotionLog> results = EmotionTracker.mostPositiveDays();
                for(EmotionLog logEntry : results) {
                    System.out.println("\nDate: " + logEntry.getDate() +
                            " Time: " + logEntry.getTime() +
                            " | Positive Mood for that day: " + logEntry.getScore() +
                            " | Feelings for that day: " + logEntry.getEntry());
                }
            } else if(choice == 2) {
                List<EmotionLog> results = EmotionTracker.mostNegativeDays();
                for(EmotionLog logEntry : results) {
                    System.out.println("\nDate: " + logEntry.getDate() +
                            " Time: " + logEntry.getTime() +
                            " | Negative Mood for that day: " + logEntry.getScore() +
                            " | Feelings for that day: " + logEntry.getEntry());
                }
            } else if(choice == 3) {
                int count = EmotionTracker.totalPositiveEntries();
                System.out.println("You've had " + count + " positive entries in your log book.");
            } else if(choice == 4) {
                int count = EmotionTracker.totalNegativeEntries();
                System.out.println("You've had " + count + " negative entries in your log book.");
            } else if(choice == 5) {
                double avg = EmotionTracker.averageSentimentScore();
                String mood = avg > 5 ? "Positive" : "Negative";
                System.out.println("\nYour average mood has been: " + mood + " (Score: " + String.format("%.2f", avg) + ")");
            } else if(choice == 6) {
                int improvement = EmotionTracker.highestMoodImprovement();
                System.out.println("\nYour greatest mood improvement jumped up by " + improvement + "\n" + "p.s we're proud of you ");
            } else if(choice == 7) {
                HashMap<String, String> streakData = EmotionTracker.longestPositiveStreak();
                System.out.println("\nYour longest streak was: " + streakData.get("streak")+ "\n" + "Between: " + streakData.get("streakStart") +" to "+ streakData.get("streakEnd"));
            } else if(choice == 8) {
                EmotionTracker.oldestLogEntry();
            } else if(choice == 9) {
                break;
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
