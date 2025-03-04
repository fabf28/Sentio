import java.util.*;
import java.io.*;

import org.json.JSONArray;
import org.json.JSONObject;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;





public class MainMenu {
    static Scanner sc = new Scanner(System.in);// sets scanner for user input for the menu
    static ArrayList<HashMap<String, String>> logs = new ArrayList<>();//used to store the log entries
    static final String FILE_NAME = "log.json"; //Log file name


    public static void main(String[] args) {

        loadLogsFromFile(); // loads the logs from previously saved file on startup

        while(true) {//continuous loop
            System.out.println("\n--- Emotional Wellness Tracker ---");//menu line output
            System.out.println("1. Log Feelings");
            System.out.println("2. View Logs");
            System.out.println("3. View Emotional Wellness");
            System.out.println("4. Exit");
            System.out.print("Please Enter your choice: ");
            int choice = getUserInput();

            if(choice == 1) {
                logFeelings();
            }
            else if(choice == 2) {
                viewLogs();
            }
            else if(choice == 3) {
                viewEmotionalWellness();
            }
            else if(choice == 4) {
                saveLogsToFile();
                System.out.println("Program finished.");
                System.out.println("\n--- Emotional Wellness Tracker ---");
                break;//if user enters 4, program ends.
            }else{
                System.out.println("Invalid choice. Please Try again and input a valid option.");
            }
        }
    }
    /**
     *  function to Log Feelings from user
     */
    public static void logFeelings() {
        System.out.println("\n ---- Log your Feelings :) ---");//menu line output
        System.out.print("Enter your Feelings: ");//menu line output
        String feelings = sc.nextLine();//scanner stores the string of text user inputs on how they're feeling
        int sentimentScore;
        while(true) {
            System.out.println("Rate your mood today (1-10, where 10 is the happiest level)");//menu line output
            sentimentScore = getUserInput();//stores the sentimentScore that the user was feeling
            if(sentimentScore>=1 && sentimentScore<=10) {//if the sentimentScore is between 1 and 10
                break;//end the while loop
            }
            System.out.println("Invalid rating. Please enter a number between 1 and 10.");//else the program continues to ask for validinput
        }


        HashMap<String, String> logEntry = new HashMap<>();//Hashmap initialization
        logEntry.put("log", feelings);
        logEntry.put("logDate", java.time.LocalDate.now().toString());//stores the date of the log entry
        logEntry.put("logTime", java.time.LocalTime.now().toString());//stores local time of feeling log
        logEntry.put("sentimentScore",String.valueOf(sentimentScore));//stores the int to string value in the logEntry hashmap
        logs.add(logEntry);
        System.out.println("Log Feelings successfully added.");
    }
    /**
     * function that views entries of Logs of users
     */
    public static void viewLogs() {
        if(logs.isEmpty()) {//if there are no log entries available
            System.out.println("There are no log entries of feelings to view.");//menu line output
            return;

        }
        System.out.println("\n ---Emotional Wellness Tracker ---");//menu line output
        for(HashMap<String, String> logEntry : logs) {
            System.out.println("Date: " + logEntry.get("logDate") + " |Mood: " + logEntry.get("sentimentScore"));//gets the date of the log entry and the sentimentScore the user input
            System.out.println("Log of Feelings: " + logEntry.get("log"));//prints out the feeling input the user put at first
            System.out.println("------------End of Log for the Date: " +logEntry.get("logDate") + " at the time of: "+logEntry.get("logTime") +"------------");
        }
    }

    /**
     * function to view a users emotional wellness, basically has multiple(8) functions within each(submenu) and a user can input numbers to select a specific
     * emotion tracking.
     */
    public static void viewEmotionalWellness() {
        while(true){
            System.out.println("\n ---Emotional Wellness Sub-Tracker ---");
            System.out.println("Enter a number to view the sub-function listed");
            System.out.println("1. View your most positive days");
            System.out.println("2. View your most negative days");
            System.out.println("3. View your total positive entries");
            System.out.println("4.View your total negative entries");
            System.out.println("5.View your average sentiment score");
            System.out.println("6. View your highest mood improvement");
            System.out.println("7.View your longest positive streak of days");
            System.out.println("8.View your oldest entry in the log");
            System.out.println("9. Exit");
            System.out.print("Please Enter your choice: ");

           int choice = getUserInput();

            if(choice == 1) {
                mostPositiveDays();
            }else if(choice == 2) {
                mostNegativeDays();
            }else if(choice == 3) {
                totalPositiveEntries();
            }else if(choice == 4) {
                totalNegativeEntries();
            }else if(choice == 5) {
                averageSentimentScore();
            }else if(choice == 6) {
                highestMoodImprovement();
            }else if(choice == 7) {
                longestPositiveStreak();
            }else if(choice == 8) {
                oldestLogEntry();
            }else if(choice == 9) {
                break;
            }

        }

    }

    /**
     * function to save the logged feelings from logFeelings() to the log.json file
     */
    public static void saveLogsToFile() {
        //create json array
        JSONArray jsonlogs = new JSONArray();

        //create json object for each hashmap
        for (HashMap<String, String> logEntry : logs) {
            JSONObject jsonLog = new JSONObject();
            jsonLog.put("log", logEntry.get("log"));
            jsonLog.put("logDate", logEntry.get("logDate"));
            jsonLog.put("logTime", logEntry.get("logTime"));
            jsonLog.put("sentimentScore", logEntry.get("sentimentScore"));
            jsonlogs.put(jsonLog);
        }

        //write the json file
        try (FileWriter file = new FileWriter(FILE_NAME)) {

            file.write(jsonlogs.toString());
            file.flush();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * uses I/O to get previously saved Logs
     */
    public static void loadLogsFromFile() {
        //create new file
        try (FileReader file = new FileReader(FILE_NAME)){
            BufferedReader reader = new BufferedReader(file);

            //read file into string
            String jsonString = "";
            String line = reader.readLine();
            while (line != null) {
                jsonString += line;
                line = reader.readLine();
            }
            reader.close();

            //turn string into json array
            JSONArray jsonlogs = new JSONArray(jsonString);

            //create hashmaps for each json object
            for (int i = 0; i < jsonlogs.length(); i++) {
                HashMap<String, String> logEntry = new HashMap<>();
                JSONObject jsonLog = jsonlogs.getJSONObject(i);
                logEntry.put("log", jsonLog.getString("log"));
                logEntry.put("logDate", jsonLog.getString("logDate"));
                logEntry.put("logTime", jsonLog.getString("logTime"));
                logEntry.put("sentimentScore", jsonLog.getString("sentimentScore"));
                logs.add(logEntry); //add hasmap to logs array
            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /** function to grab UserInput and avoid user inputting wrong data Type
     * gives them a set number of valid attempts so there's no infinite loop
     *
     * @return returns the VALID choice the user inputs, if they get it within the max amount of attempts
     */
   public static int getUserInput(){
        int choice = -1;
        int attempts = 0;
        int MaxAttempts = 5;
        while(attempts < MaxAttempts) {
            try{
                choice = sc.nextInt();//gets user input
                sc.nextLine();//clears the buffer
                return choice; //exit if input is invalid

            }catch (InputMismatchException e){
                System.out.println("Invalid input. Please try again.");
                sc.nextLine();//Clears the invalid input
                attempts++; //increments values
            }
        }
        return -1;//returns -1 if input is invalid
   }


    /**
     * function that sorts sentiment scores and outputs the most positive days stored in the log(sentiment scores 6 and above)
     */
    public static void mostPositiveDays(){
        List<HashMap<String, String >> sortedLogs = new ArrayList<>(logs);
        sortedLogs.sort(Comparator.comparingInt(log -> -Integer.parseInt(log.get("sentimentScore"))));
        for(int i = 0; i<Math.min(5,sortedLogs.size()); i++) {
            HashMap<String , String> logEntry = sortedLogs.get(i);
            System.out.println("\n Date: " + logEntry.get("logDate") + "\n | Positive Mood for that day: " + logEntry.get("sentimentScore") + "\n | Feeling for that day : " +logEntry.get("log"));
        }
    }

    /**
     * function that sorts sentiment scores, and outputs the most negative days stored in the log.(sentiment scores from 1-5)
     */
    public static void mostNegativeDays(){
       List<HashMap<String, String >> sortedNegLogs = new ArrayList<>(logs);
        sortedNegLogs.sort(Comparator.comparingInt(log -> -Integer.parseInt(log.get("sentimentScore"))));
        for(int i = 0; i<Math.min(5,sortedNegLogs.size()); i++) {
            HashMap<String , String> logEntry = sortedNegLogs.get(i);
            System.out.println("\n Date: " + logEntry.get("logDate") + "\n | Negative Mood for that day: " + logEntry.get("sentimentScore") + "\n | Feeling for that day : " +logEntry.get("log"));
        }

    }

    public static void totalNegativeEntries(){}

    public static void totalPositiveEntries(){}

    public static void averageSentimentScore(){}

    public static void longestPositiveStreak(){}

    public static void highestMoodImprovement(){}

    public static void oldestLogEntry(){}
}


