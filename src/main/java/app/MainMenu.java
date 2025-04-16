package app;

import ai.djl.ModelException;
import ai.djl.translate.TranslateException;

import java.io.IOException;
import java.util.Scanner;


public class MainMenu {
    static final Scanner sc = new Scanner(System.in);// sets scanner for user input for the menu
    //static ArrayList<HashMap<String, String>> logs = new ArrayList<>();//used to store the log entries
    static final String FILE_NAME = "log.json"; //Log file name

    public static void main(String[] args) throws ModelException, TranslateException, IOException {

        EmotionLogs.loadLogsFromFile(); // loads the logs from previously saved file on startup
        while(true) {//continuous loop
            System.out.println("\n--- Emotional Wellness Tracker ---");//menu line output
            System.out.println("1. Log Feelings");
            System.out.println("2. View Logs");
            System.out.println("3. View Emotional Wellness");
            System.out.println("4. Clear Logs");
            System.out.println("5. Exit");
            System.out.print("Please Enter your choice: ");
            int choice = EmotionTracker.getUserInput();

            if(choice == 1) {
                System.out.println("\n ---- Log your Feelings :) ---");//menu line output
                System.out.print("Enter your Feelings: ");//menu line output
                String feelings = sc.nextLine();  //scanner stores the string of text user inputs on how they're feeling
                EmotionLogs.logFeelings(feelings);
            }
            else if(choice == 2) {
                EmotionLogs.viewLogs();
            }
            else if(choice == 3) {
                EmotionTracker.viewEmotionalWellness();
            }
            else if(choice == 4) {
                EmotionLogs.clearLogs();
            }
            else if(choice == 5) {
                EmotionLogs.saveLogsToFile();//saves logs to json file

                break;//if user enters 4, program ends.
            }else{
                System.out.println("Invalid choice. Please Try again and input a valid option.");
            }
        }
    }

}


