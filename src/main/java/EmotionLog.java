import org.json.JSONArray;
import org.json.JSONObject;
import java.time.LocalTime;
import java.util.*;
import java.io.*;
import java.time.LocalDate;


import ai.djl.ModelException;
import ai.djl.translate.TranslateException;



public class EmotionLog {
    public static LocalDate date;
    public static LocalTime time;
    private static String entry;
    private static final String FILE_NAME = "logs.json";
    public static final ArrayList<HashMap<String,String>> logs = new ArrayList<>();
    public static final Scanner sc = new Scanner(System.in);


    public EmotionLog(LocalDate date, LocalTime time, String entry) {
        this.date = date;
        this.time = time;
        this.entry = entry;
    }


    //getters for values
    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTime() {
        return time;
    }

    public String getEntry() {
        entry = sc.nextLine();
        return entry;
    }

    public static void logFeelings() throws ModelException, TranslateException, IOException {
        date = LocalDate.now();
        time = LocalTime.now();

        System.out.println("\n ---- Log your Feelings :) ---");//menu line output
        System.out.print("Enter your Feelings: ");//menu line output
        String feelings = sc.nextLine();  //scanner stores the string of text user inputs on how they're feeling

        double sentimentScore = Sentiment.getSentiment(feelings);

        HashMap<String, String> logEntry = new HashMap<>();//Hashmap initialization
        logEntry.put("log", feelings);
        logEntry.put("logDate", date.toString());//stores the date of the log entry
        logEntry.put("logTime", time.toString());//stores local time of feeling log
        logEntry.put("sentimentScore",String.valueOf(sentimentScore));//stores the int to string value in the logEntry hashmap
        logs.add(logEntry);
        System.out.println("Log Feelings successfully added.");

    }

    public static List<HashMap<String, String>> loadLogsFromFile() {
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
        return logs;
    }

    public static void saveLogsToFile(){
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
        System.out.println("Program finished.");
        System.out.println("\n--- Emotional Wellness Tracker ---");
    }

    public static void clearLogs() {
        System.out.println();
        logs.clear();
        System.out.println("Your logs have been cleared.");
    }


    public static void viewLogs(){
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


    @Override
    public String toString() {
        try {
            return "Date: " + date + ", Time: " + time + ", Sentiment Score: " + Sentiment.getSentiment(entry) + ", Entry: " + entry;
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ModelException e) {
            throw new RuntimeException(e);
        } catch (TranslateException e) {
            throw new RuntimeException(e);
        }
    }
}
