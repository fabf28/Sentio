package src.main;

import ai.djl.ModelException;
import ai.djl.huggingface.translator.TextClassificationTranslatorFactory;
import ai.djl.inference.Predictor;
import ai.djl.modality.Classifications;
import ai.djl.repository.zoo.Criteria;
import ai.djl.repository.zoo.ZooModel;
import ai.djl.training.util.ProgressBar;
import ai.djl.translate.TranslateException;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

import static src.main.EmotionLog.logs;


public class MainMenuOOPTesting {
    static final Scanner sc = new Scanner(System.in);// sets scanner for user input for the menu
    //static ArrayList<HashMap<String, String>> logs = new ArrayList<>();//used to store the log entries
    static final String FILE_NAME = "log.json"; //Log file name

    public static void main(String[] args) throws ModelException, TranslateException, IOException {

        loadLogsFromFile(); // loads the logs from previously saved file on startup
        while(true) {//continuous loop
            System.out.println("\n--- Emotional Wellness Tracker ---");//menu line output
            System.out.println("1. Log Feelings");
            System.out.println("2. View Logs");
            System.out.println("3. View Emotional Wellness");
            System.out.println("4. Clear Logs");
            System.out.println("5. Exit");
            System.out.print("Please Enter your choice: ");
            int choice = getUserInput();

            if(choice == 1) {
                EmotionLog.logFeelings();
            }
            else if(choice == 2) {
                EmotionLog.viewLogs();
            }
            else if(choice == 3) {
                viewEmotionalWellness();
            }
            else if(choice == 4) {
                EmotionLog.clearLogs();
            }
            else if(choice == 5) {
                EmotionLog.saveLogsToFile();//saves logs to json file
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
     *
    public static void logFeelings() throws ModelException, TranslateException, IOException {
        System.out.println("\n ---- Log your Feelings :) ---");//menu line output
        System.out.print("Enter your Feelings: ");//menu line output
        String feelings = sc.nextLine();  //scanner stores the string of text user inputs on how they're feeling

        double sentimentScore = getSentiment(feelings);

//        while(true) {
//            System.out.println("Rate your mood today (1-10, where 10 is the happiest level)");//menu line output
//            sentimentScore = getUserInput();//stores the sentimentScore that the user was feeling
//            if(sentimentScore>=1 && sentimentScore<=10) {//if the sentimentScore is between 1 and 10
//                break;//end the while loop
//            }
//            System.out.println("Invalid rating. Please enter a number between 1 and 10.");//else the program continues to ask for valid input
//        }


        HashMap<String, String> logEntry = new HashMap<>();//Hashmap initialization
        logEntry.put("log", feelings);
        logEntry.put("logDate", LocalDate.now().toString());//stores the date of the log entry
        logEntry.put("logTime", java.time.LocalTime.now().toString());//stores local time of feeling log
        logEntry.put("sentimentScore",String.valueOf(sentimentScore));//stores the int to string value in the logEntry hashmap
        logs.add(logEntry);
        System.out.println("Log Feelings successfully added.");
    }/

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
            //System sub menu options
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

            int choice = getUserInput();//calls helper function to obtain input

            //if else statements which call on sub-functions depending on user input.
            if(choice == 1) {
                List<HashMap<String, String>> results = mostPositiveDays();
                for(HashMap<String, String> logEntry : results) {
                    System.out.println("\nDate: " + logEntry.get("logDate") +
                            " Time: " + logEntry.get("logTime") +
                            " | Positive Mood for that day: " + logEntry.get("sentimentScore") +
                            " | Feelings for that day: " + logEntry.get("log"));
                }
            }else if(choice == 2) {
                List<HashMap<String,String>> results = mostNegativeDays();
                for(HashMap<String, String> logEntry : results) {
                    System.out.println("\nDate: " + logEntry.get("logDate") +
                            " Time: " + logEntry.get("logTime") +
                            " | Negative Mood for that day: " + logEntry.get("sentimentScore") +
                            " | Feelings for that day: " + logEntry.get("log"));
                }
            }else if(choice == 3) {
                int count = totalPositiveEntries();
                System.out.println("You've had " + count + " positive entries in your log book.");
            }else if(choice == 4) {
                int count = totalNegativeEntries();
                System.out.println("You've had " + count + " negative entries in your log book.");
            }else if(choice == 5) {
                double avg = averageSentimentScore();

                String mood = avg > 5 ? "Positive" : "Negative";

                System.out.println("\nYour average mood has been: " + mood);
            }else if(choice == 6) {
                int improvement = highestMoodImprovement();
                System.out.println("\nYour greatest mood improvement jumped up by " + improvement + "\n" + "p.s we're proud of you ");
            }else if(choice == 7) {
                HashMap<String, String> streakData = longestPositiveStreak();
                System.out.println("\nYour longest streak was: " + streakData.get("streak")+ "\n" + "Between: " + streakData.get("streakStart") +" to "+ streakData.get("streakEnd"));
            }else if(choice == 8) {
                oldestLogEntry();
            }else if(choice == 9) {
                break;
            }
        }
    }

    /**
     * function to view a users emotional wellness, basically has multiple(8) functions within each(submenu) and a user can input numbers to select a specific
     * emotion tracking.
     */
    public static double averageSentimentScore() {
        int numOfScores = logs.size();
        double totalScores = 0;

        //iterate over sentiment scores
        for (HashMap<String, String> logEntry : logs) {
            totalScores += Double.parseDouble(logEntry.get("sentimentScore"));
        }

        //find average
        double avgScore = totalScores;
        avgScore /= numOfScores;

        return avgScore; //need to format
    }

    /**
     * function to save the logged feelings from logFeelings() to the log.json file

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
    }*/

    /**
     * uses I/O to get previously saved Logs
     */
    public static void loadLogsFromFile() {

        //check if no file
        File f = new File(FILE_NAME);
        if (!(f.exists() && !f.isDirectory())) {
            //saveLogsToFile();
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
    }

    /** function to grab UserInput and avoid user inputting wrong data Type
     * gives them a set number of valid attempts so there's no infinite loop
     *
     * @return returns the VALID choice the user inputs, if they get it within the max amount of attempts
     */
    public static int getUserInput(){
        int choice = -1;//def choice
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
     * function that sorts sentiment scores, and outputs the most positive days stored in the log (sentiment scores from 6-10)
     * @return list of top 5 positive log entries
     */
    public static List<HashMap<String, String>> mostPositiveDays() {
        List<HashMap<String, String>> sortedLogs = new ArrayList<>(); // creates a new list for storing logs
        // filters log entries from scores 6-10
        for (HashMap<String, String> logEntry : logs) { // for every entry in logs
            String scoreString = logEntry.get("sentimentScore"); // gets the sentiment score from the key
            if (scoreString != null && !scoreString.isEmpty()) { // if that key does exist
                double score = Double.parseDouble(scoreString); // parses the key(score) from string to int
                if (score >= 6) { // if score is greater than or equal to 6
                    sortedLogs.add(logEntry); // add to sortedLogs
                }
            } else {
                System.out.println("Sentiment score is empty. Please try again."); // if key does not exist
            }
        }
        // sorting of orders for positive sentiment scores in descending order
        // uses comparator inbuilt function
        // uses lambda expression as log1 and log2 are elements of sortedLogs and compares them
        // the order of log2 before log1 ensures that it is in descending (log1 before log2 = ascending)
        sortedLogs.sort((log1, log2) -> Double.compare(Double.parseDouble(log2.get("sentimentScore")), Double.parseDouble(log1.get("sentimentScore"))));
        //returns sublist(a portion of the sortedLogs list(only the top 5)
        return sortedLogs.subList(0, Math.min(5, sortedLogs.size())); // return top 5 entries
    }

    /**
     * function that sorts sentiment scores, and outputs the most negative days stored in the log.(sentiment scores from 1-4)(5 being neutral)
     * @return List of top 5 neg Log entries
     */
    public static List<HashMap<String, String>> mostNegativeDays() {
        List<HashMap<String, String>> sortedNegLogs = new ArrayList<>(); // creates a new list for storing logs
        for (HashMap<String, String> logEntry : logs) { // for every entry in logs
            String scoreString = logEntry.get("sentimentScore"); // gets the sentiment score from the key
            if (scoreString != null && !scoreString.isEmpty()) { // if that key does exist
                double score = Double.parseDouble(scoreString); // parses the key(score) from string to an int
                if (score <= 4) { // if the score is less than or equal to 4
                    sortedNegLogs.add(logEntry); // adds to negativeLogs
                }
            } else {
                System.out.println("Sentiment score is empty. Please try again."); // if key does not exist
            }
        }
        // sorts new list of negative log entries in ascending order (starting with least happy day)
        sortedNegLogs.sort(Comparator.comparingInt(log -> (int) Double.parseDouble(log.get("sentimentScore"))));
        //returns sublist(a portion of the sortedNegLogs list(only the top 5)
        return sortedNegLogs.subList(0, Math.min(5, sortedNegLogs.size())); // return top 5 entries
    }

    /**
     * function that finds total negative entries
     * @return an object with the streak, the start of the streak and the end of the streak
     */
    public static int totalNegativeEntries(){
        int negativeCount = 0;
        for (HashMap<String, String> logEntry : logs) {
            double sentScore = Double.parseDouble(logEntry.get("sentimentScore"));
            if (sentScore <= 5){
                negativeCount++;
            }
        }
        return negativeCount;
    }

    /**
     * function that finds total positive
     * @return an object with the streak, the start of the streak and the end of the streak
     */
    public static int totalPositiveEntries(){
        int positiveCount = 0;
        for (HashMap<String, String> logEntry : logs) {
            double sentScore = Double.parseDouble(logEntry.get("sentimentScore"));
            if (sentScore > 5){
                positiveCount++;
            }
        }
        return positiveCount;
    }

    /**
     * function that finds the longest positive mood streak (between consecutive days)
     * @return an object with the streak, the start of the streak and the end of the streak
     */
    public static HashMap<String, String> longestPositiveStreak(){
        // occurs when the consecutive days show mood above 5

        int streak = 1;
        
        ArrayList<HashMap<String, String>> streaks = new ArrayList<>();

        LocalDate prevDate = LocalDate.parse(logs.get(0).get("logDate"));

        LocalDate streakStart = prevDate; // Start with the first date
        LocalDate streakEnd = prevDate; // Will update this if streak continues

        for (int i = 1; i < logs.size() - 1; i++) {
            if (logs.get(i) == null || logs.get(i).get("logDate") == null) {
                continue; // skip this entry if it's null
            }
            String compareDate = logs.get(i).get("logDate");
            LocalDate date = LocalDate.parse(compareDate);

            // check if days are 1 day apart
            int diff = date.getDayOfMonth() - prevDate.getDayOfMonth();
            
            // if the log's sentiment score is above 5, and was logged on the same month and year then increment the streak
            if (Double.parseDouble(logs.get(i).get("sentimentScore")) > 5 && date.getMonth() == prevDate.getMonth() && date.getYear() == prevDate.getYear()) {
                if (diff == 1) {
                    streak++;
                    streakEnd = date; // Update streak end date

                } else if (diff > 1) { // if the difference between the days was greater than 1 restart the streak
                    HashMap<String,String> entry = new HashMap<>(); // keep track of previous streaks and compare them with new ones
                    entry.put("streak", String.valueOf(streak));
                    entry.put("streakStart", streakStart.toString());
                    entry.put("streakEnd", streakEnd.toString());
                    streaks.add(entry);
                    streak = 1; // start the streak at 1, not 0 as the mood is positive on this day
                    streakStart = date; // Reset streak start
                    streakEnd = date;
                }
            }
            // Handle month change ( Jan 31 -> Feb 1) -> check if the months are 1 month apart
            else if ((Double.parseDouble(logs.get(i).get("sentimentScore")) > 5) && (date.getYear() == prevDate.getYear() && date.getMonthValue() - prevDate.getMonthValue() == 1) ||
                    (date.getYear() - prevDate.getYear() == 1 && prevDate.getMonthValue() == 12 && date.getMonthValue() == 1)) { //check if we change a years here

                // if they are then the previous date should be the last day of the month, and the current one should be the first
                if (prevDate.getDayOfMonth() == prevDate.lengthOfMonth() && date.getDayOfMonth() == 1) {
                    streak++;
                    streakEnd = date;
                } else {
                    HashMap<String,String> entry = new HashMap<>();
                    entry.put("streak", String.valueOf(streak));
                    entry.put("streakStart", streakStart.toString());
                    entry.put("streakEnd", streakEnd.toString());
                    streaks.add(entry);
                    streak = 1;
                    streakStart = date;
                    streakEnd = date;
                }
            } else {
                HashMap<String,String> entry = new HashMap<>();
                entry.put("streak", String.valueOf(streak));
                entry.put("streakStart", streakStart.toString());
                entry.put("streakEnd", streakEnd.toString());
                streaks.add(entry);
                streak = 1;
                streakStart = date;
                streakEnd = date;
            }

            // set the current date as the prev as we move on
            prevDate = date;
        }

        // add final entry
        HashMap<String,String> entry = new HashMap<>();
        entry.put("streak", String.valueOf(streak));
        entry.put("streakStart", streakStart.toString());
        entry.put("streakEnd", streakEnd.toString());
        streaks.add(entry);

        // find the highest streak
        HashMap<String,String> maxStreak = entry;

        for (HashMap<String,String> log : streaks) {
            if (Double.parseDouble(log.get("streak")) > Double.parseDouble(maxStreak.get("streak"))) {
                maxStreak = log; // Update if a log with a higher streak is found
            }
        }

        return maxStreak;

    }

    /**
     * function that finds the highest mood improvement (from negative to positive) using two pointer technique
     * @return an integer with the highest improvement
     */
    public static int highestMoodImprovement(){
        // should return the start and end days which the user had the largest improvement

        int start = 0;
        int end = 1;
        int biggestImprovement = 0;

        // applied leetcode in the real world - two pointer approach
        while (end < logs.size()) {
            double prevScore = Double.parseDouble(logs.get(start).get("sentimentScore"));
            double currScore = Double.parseDouble(logs.get(end).get("sentimentScore"));

            // check if the previous sentiment score (leftmost) is less than rhe right most
            if (prevScore < currScore) {

                double improvement = currScore - prevScore;
                // keep track of the largest improvement between leftmost and rightmost
                biggestImprovement = (int) Math.max(biggestImprovement, improvement);
            } else {
                // if its not then turn the leftmost into rightmost
                start = end;
            }

            end++;
        }

        return biggestImprovement;


    }

    /**
     * function that returns the first entry a user logges
     */
    public static String oldestLogEntry() {
        System.out.println();
        System.out.println("Oldest Log Entry:");
        if (logs.isEmpty()) {
            System.out.println("No logs found.");
            return "None";
        } else {
            HashMap<String, String> logEntry = logs.get(0);
            System.out.println("Date: " + logEntry.get("logDate") + " |Mood: " + logEntry.get("sentimentScore"));//gets the date of the log entry and the sentimentScore the user input
            System.out.println("Log of Feelings: " + logEntry.get("log"));//prints out the feeling input the user put at first
            System.out.println("------------End of Log for the Date: " + logEntry.get("logDate") + " at the time of: " + logEntry.get("logTime") + "------------");
            return logEntry.get("logDate") + logEntry.get("logTime");
        }
    }

    /**
     * function that clears the logs of the user
     */
    public static void clearLogs() {
        System.out.println();
        logs.clear();
        System.out.println("You're logs have been cleared.");
    }

    /**
     * function that predicts sentiment scoring using distiliBERT model from DJL ModelZoo, and then maps the positive and negative probabilities to desire mood scale range
     * @param text
     * @return an integer with the highest improvement
     */
    public static double getSentiment(String text) throws IOException, ModelException, TranslateException {

        // setting up the model - creating the pipeline
        // this code was made using aid from the DJL example https://github.com/deepjavalibrary/djl/blob/master/examples/src/main/java/ai/djl/examples/inference/nlp/SentimentAnalysis.java
        Criteria<String, Classifications> criteria =
                Criteria.builder()
                        .setTypes(String.class, Classifications.class)
                        .optModelUrls("djl://ai.djl.huggingface.pytorch/distilbert-base-uncased-finetuned-sst-2-english")
                        .optEngine("PyTorch")
                        .optTranslatorFactory(new TextClassificationTranslatorFactory())
                        .optProgress(new ProgressBar())
                        .build();
        ZooModel<String, Classifications> model = criteria.loadModel();
        Predictor<String, Classifications> predictor = model.newPredictor();

        Classifications res = predictor.predict(text);

        double input_start = 0;
        double input_end = 1;

        // get the probability from classification object
        double negPb = res.get("NEGATIVE").getProbability();
        double posPb = res.get("POSITIVE").getProbability();

        double input = Math.max(negPb, posPb) - Math.min(negPb, posPb);

        // set output range depending on whether the sentiment is more negative or positive
        double output_start = input == (negPb - posPb) ? 0 : 5;
        double output_end = input == (negPb - posPb) ? 5 : 10;

        // code from https://rosettacode.org/wiki/Map_range#Java
        // map to scale of 1-10
        double output = output_start + ((input - input_start)*(output_end - output_start))/(input_end - input_start);


        // if negative, closer to 0 is more negative
        if (input == (negPb-posPb)) {
            output = 5 - output;
        }

        return output;
    }

    /**public static void clearLogs() {
        System.out.println();
        logs.clear();
        System.out.println("You're logs have been cleared.");
    }*/

}
