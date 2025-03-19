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
import static src.main.EmotionTracker.*;
import static src.main.EmotionLog.*;



public class MainMenuOOPTesting {
    static final Scanner sc = new Scanner(System.in);// sets scanner for user input for the menu
    //static ArrayList<HashMap<String, String>> logs = new ArrayList<>();//used to store the log entries
    static final String FILE_NAME = "log.json"; //Log file name

    public static void main(String[] args) throws ModelException, TranslateException, IOException {

        EmotionLog.loadLogsFromFile(); // loads the logs from previously saved file on startup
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
                EmotionTracker.viewEmotionalWellness();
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
                List<HashMap<String,String>> results = EmotionTracker.mostNegativeDays();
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
}
