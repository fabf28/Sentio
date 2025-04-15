package app;

import ai.djl.ModelException;
import ai.djl.translate.TranslateException;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;



public class EmotionLogs {
    public static final ArrayList<EmotionLog> logs = new ArrayList<>();
    private static final String FILE_NAME = "logs.json";
    public static final Scanner sc = new Scanner(System.in);

    public static List<EmotionLog> loadLogsFromFile() {
        //check if no file
        File f = new File(FILE_NAME);
        if (!(f.exists() && !f.isDirectory())) {
            saveLogsToFile();
        }
        else {
            //create new file
            try (FileReader file = new FileReader(FILE_NAME)) {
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

                    JSONObject jsonLog = jsonlogs.getJSONObject(i);
                    EmotionLog logEntry = new EmotionLog(jsonLog.getString("logDate"), jsonLog.getString("logTime"), jsonLog.getString("log"), jsonLog.getString("sentimentScore"));
                    logs.add(logEntry); //add hasmap to logs array
                }

            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (ModelException e) {
                throw new RuntimeException(e);
            } catch (TranslateException e) {
                throw new RuntimeException(e);
            }
        }
        return logs;
    }

    public static void saveLogsToFile(){
        //create json array
        JSONArray jsonlogs = new JSONArray();

        //create json object for each hashmap
        for (EmotionLog logEntry : logs) {
            JSONObject jsonLog = new JSONObject();
            jsonLog.put("log", logEntry.getEntry());
            jsonLog.put("logDate", logEntry.getDate());
            jsonLog.put("logTime", logEntry.getTime());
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
        System.out.println("Program finished.");
        System.out.println("\n--- Emotional Wellness Tracker ---");
    }

    public static void clearLogs() {
        logs.clear();
        // Overwrite the file with an empty JSON array
        try (FileWriter file = new FileWriter(FILE_NAME)) {
            file.write("[]");
            file.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("Your logs have been cleared.");
    }


    public static void viewLogs(){
        if(logs.isEmpty()) {//if there are no log entries available
            System.out.println("There are no log entries of feelings to view.");//menu line output
            return;

        }
        System.out.println("\n ---Emotional Wellness Tracker ---");//menu line output
        for(EmotionLog logEntry : logs) {
            System.out.println("Date: " + logEntry.getDate() + " |Mood: " + logEntry.getScore());//gets the date of the log entry and the sentimentScore the user input
            System.out.println("Log of Feelings: " + logEntry.getEntry());//prints out the feeling input the user put at first
            System.out.println("------------End of Log for the Date: " +logEntry.getDate() + " at the time of: "+logEntry.getTime() +"------------");
        }
    }

    public static void logFeelings() throws ModelException, TranslateException, IOException {
        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.now();

        System.out.println("\n ---- Log your Feelings :) ---");//menu line output
        System.out.print("Enter your Feelings: ");//menu line output
        String feelings = sc.nextLine();  //scanner stores the string of text user inputs on how they're feeling

        EmotionLog logEntry = new EmotionLog(date.toString(), time.toString(), feelings); //Hashmap initialization

        logs.add(logEntry);
        System.out.println("Log Feelings successfully added.");

    }
}
