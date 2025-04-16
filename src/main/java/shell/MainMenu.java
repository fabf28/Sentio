package shell;

import ai.djl.ModelException;
import ai.djl.translate.TranslateException;
import emotion.EmotionLog;
import emotion.EmotionLogs;
import emotion.EmotionTracker;
import util.Reader;
import util.Writer;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Class that handles shell for Sentio
 *
 * @author Rumeza Fatima, Subomi Ibitowa, Favour Iheanyichukwu
 * @date 16/4/25
 * @tutorial T12
 */
public class MainMenu {
    public static void main(String[] args) throws ModelException, TranslateException, IOException {

        Scanner sc = new Scanner(System.in);
        while (true) {//continuous loop
            System.out.println("\n--- Emotional Wellness Tracker ---");//menu line output
            System.out.println("1. Load Logs");
            System.out.println("2. Log Feelings");
            System.out.println("3. View Logs");
            System.out.println("4. View Emotional Wellness");
            System.out.println("5. Save Logs");
            System.out.println("6. Clear Logs");
            System.out.println("7. Exit");
            System.out.print("Please Enter your choice: ");
            int choice = EmotionTracker.getUserInput();

            switch (choice) {
                case 1:
                    Reader.readFromCSV(new File("logs.csv"));
                    System.out.println("\n --- select option 3 to view logs ---");
                    break;
                case 2:
                    System.out.println("\n ---- Log your Feelings :) ---");//menu line output
                    System.out.print("Enter your Feelings: ");//menu line output
                    String feelings = sc.nextLine();  //scanner stores the string of text user inputs on how they're feeling
                    EmotionLogs.logFeelings(feelings);
                    break;
                case 3:
                    ArrayList<EmotionLog> logs = EmotionLogs.getLogs();
                    System.out.println("\n --- Emotional Wellness Tracker ---");//menu line output
                    for(EmotionLog logEntry : logs) {
                        System.out.println("Date: " + logEntry.getDate() + " |Mood: " + logEntry.getScore());//gets the date of the log entry and the sentimentScore the user input
                        System.out.println("Log of Feelings: " + logEntry.getEntry());//prints out the feeling input the user put at first
                        System.out.println("------------End of Log for the Date: " +logEntry.getDate() + " at the time of: "+logEntry.getTime() +"------------");
                    }
                    break;
                case 4:
                    WellnessAnalyzer.viewWellness();
                    break;
                case 5:
                    Writer.writeToCSV(new File("logs.csv"),EmotionLogs.logs);
                    System.out.println("\nSaved logs to CSV successfully!");
                    break;
                case 6:
                    EmotionLogs.clearLogs();
                    break;

                case 7:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Please Try again and input a valid option.");

            }
        }

    }
}


