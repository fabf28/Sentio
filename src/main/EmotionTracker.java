package src.main;

import java.util.ArrayList;
import java.util.List;
import java.util.*;


import static src.main.EmotionLog.logs;
import static src.main.EmotionLog.sc;

public class EmotionTracker {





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

}


