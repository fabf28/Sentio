package emotion;

import ai.djl.ModelException;
import ai.djl.translate.TranslateException;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Scanner;


/**
 * Class that handles storing a collection of logs
 *
 * @author Rumeza Fatima, Subomi Ibitowa, Favour Iheanyichukwu
 * @date 16/4/25
 * @tutorial T12
 */
public class EmotionLogs {
    public static final ArrayList<EmotionLog> logs = new ArrayList<>();

    /**
     * Function to clear users current logs
     */
    public static void clearLogs() {
        logs.clear();
        System.out.println("Your logs have been cleared.");
    }


    /**
     * Getter function to get user's logs
     * @return
     */
    public static ArrayList<EmotionLog> getLogs(){
        if(logs.isEmpty()) {//if there are no log entries available
            System.out.println("There are no log entries of feelings to view.");//menu line output
            return new ArrayList<>();
        }

        return logs;
    }

    /**
     * Function to adding a new log object
     * @param feelings
     * @throws ModelException
     * @throws TranslateException
     * @throws IOException
     */
    public static void logFeelings(String feelings) throws ModelException, TranslateException, IOException {
        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.now();

        EmotionLog logEntry = new EmotionLog(date.toString(), time.toString(), feelings); //Hashmap initialization
        logs.add(logEntry);
        System.out.println("Log Feelings successfully added.");

    }
}
