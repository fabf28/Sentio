import java.util.*;
import java.io.*;





public class MainMenu {
    static Scanner sc = new Scanner(System.in);// sets scanner for user input for the menu
    static ArrayList<HashMap<String, String>> logs = new ArrayList<>();//used to store the log entries


    public static void main(String[] args) {

        while(true) {//continuous loop
            System.out.println("\n--- Emotional Wellness Tracker ---");
            System.out.println("1. Log Feelings");
            System.out.println("2. View Logs");
            System.out.println("3. View Emotional Wellness");
            System.out.println("4. Exit");
            System.out.print("Please Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if(choice == 1) {
                logFeelings(sc);
            }
            else if(choice == 2) {
                viewLogs(sc);
            }
            else if(choice == 3) {
                viewEmotionalWellness(sc);
            }
            else if(choice == 4) {
                saveLogsToFile();
                System.out.println("Program finished.");
                System.out.println("\n--- Emotional Wellness Tracker ---");
                break;
            }else{
                System.out.println("Invalid choice. Please Try again and input a valid option.");
            }
        }
    }

    //function to Log Feelings from user
    public static void logFeelings(Scanner sc) {
        System.out.println("\n ---- Log your Feelings :) ---");//
        System.out.print("Enter your Feelings: ");
        String feelings = sc.nextLine();

        HashMap<String, String> logEntry = new HashMap<>();
        logEntry.put("log", feelings);
        logEntry.put("logDate", java.time.LocalDate.now().toString());//stores the date of the log entry
        logs.add(logEntry);
        System.out.println("Log Feelings successfully added.");
        //test
        System.out.println(logs);
    }

    public static void viewLogs(Scanner sc) {

    }

    public static void viewEmotionalWellness(Scanner sc) {

    }

    public static void saveLogsToFile() {

    }
}


