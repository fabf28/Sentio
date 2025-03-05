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
            int choice = sc.nextInt();
            sc.nextLine();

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

        System.out.println("Rate your mood today (1-10, where 10 is the happiest level)");//menu line output
        int sentimentScore = sc.nextInt();//stores the sentimentScore that the user was feeling
        sc.nextLine();//scanner skips to next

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


    }

    /**
     * function to view a users emotional wellness, basically has multiple(8) functions within each(submenu) and a user can input numbers to select a specific
     * emotion tracking.
     */
    public static float averageSentimentScore() {
        int numOfScores = logs.size();
        float totalScores = 0;

        //iterate over sentiment scores
        for (HashMap<String, String> logEntry : logs) {
            totalScores += Float.parseFloat(logEntry.get("sentimentScore"));
        }

        //find average
        float avgScore = totalScores / numOfScores;

        return avgScore; //need to format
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
}


