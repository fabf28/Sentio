import java.util.*;
import java.io.*;





public class MainMenu {
    static Scanner sc = new Scanner(System.in);// sets scanner for user input for the menu
    static ArrayList<HashMap<String, String>> logs = new ArrayList<>();//used to store the log entries
    static final String FILE_NAME = "logs.txt"; //Log file name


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

        System.out.println("Rate your mood today(1-10, where 10 is the happiest level");
        int sentimentScore = sc.nextInt();
        sc.nextLine();

        HashMap<String, String> logEntry = new HashMap<>();
        logEntry.put("log", feelings);
        logEntry.put("logDate", java.time.LocalDate.now().toString());//stores the date of the log entry
        logEntry.put("logTime", java.time.LocalTime.now().toString());//stores local time of feeling log
        logEntry.put("sentimentScore",String.valueOf(sentimentScore));//stores the int to string value in the logEntry hashmap
        logs.add(logEntry);
        System.out.println("Log Feelings successfully added.");
    }

    public static void viewLogs() {
        if(logs.isEmpty()) {//if there are no log entries available
            System.out.println("There are no log entries of feelings to view.");
            return;

        }
        System.out.println("\n ---Emotional Wellness Tracker ---");
        for(HashMap<String, String> logEntry : logs) {
            System.out.println("Date: " + logEntry.get("logDate") + " |Mood: " + logEntry.get("sentimentScore"));//gets the date of the log entry and the sentimentScore the user input
            System.out.println("Log of Feelings: " + logEntry.get("log"));//prints out the feeling input the user put at first
            System.out.println("---------------------------End of Log for the Date: " +logEntry.get("logDate") + " at the time of: "+logEntry.get("logTime") +"---------------------------");
        }

    }

    public static void viewEmotionalWellness(Scanner sc) {

    }

    public static void saveLogsToFile() { //function to save the logged feelings from logFeelings() to the log.txt file

    }
}


