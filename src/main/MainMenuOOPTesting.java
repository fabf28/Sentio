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

                break;//if user enters 4, program ends.
            }else{
                System.out.println("Invalid choice. Please Try again and input a valid option.");
            }
        }
    }

}
