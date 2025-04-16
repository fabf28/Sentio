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



public class EmotionLogs {
    public static final ArrayList<EmotionLog> logs = new ArrayList<>();
    public static final Scanner sc = new Scanner(System.in);

    public static void clearLogs() {
        logs.clear();

        System.out.println("Your logs have been cleared.");
    }


    public static ArrayList<EmotionLog> getLogs(){
        if(logs.isEmpty()) {//if there are no log entries available
            System.out.println("There are no log entries of feelings to view.");//menu line output
            return new ArrayList<>();
        }

        return logs;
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
