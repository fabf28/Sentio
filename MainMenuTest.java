import ai.djl.ModelException;
import ai.djl.translate.TranslateException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainMenuTest {

    @BeforeEach
    void setUp() throws Exception {
        //clear all pre-existing logs before "each" test to prevent data contamination
        EmotionLog.logs.clear();

        //Add random missing logs as samples

        HashMap<String, String> entry1 = new HashMap<>();
        entry1.put("log", "Feeling okay.");
        entry1.put("logDate", "2025-02-15");
        entry1.put("logTime", "11:50:00");
        entry1.put("sentimentScore", "6");

        HashMap<String, String> entry2 = new HashMap<>();
        entry2.put("log", "Worst day ever...");
        entry2.put("logDate", "2025-02-16");
        entry2.put("logTime", "20:10:00");
        entry2.put("sentimentScore", "1");

        HashMap<String, String> entry3 = new HashMap<>();
        entry3.put("log", "Feeling neutral.");
        entry3.put("logDate", "2025-02-17");
        entry3.put("logTime", "09:20:00");
        entry3.put("sentimentScore", "5");


        HashMap<String, String> entry4 = new HashMap<>();
        entry4.put("log", "Super happy and excited!");
        entry4.put("logDate", "2025-02-18");
        entry4.put("logTime", "08:45:00");
        entry4.put("sentimentScore", "10");

        HashMap<String, String> entry5 = new HashMap<>();
        entry5.put("log", "Feeling sad today.");
        entry5.put("logDate", "2025-02-19");
        entry5.put("logTime", "14:15:00");
        entry5.put("sentimentScore", "3");


        HashMap<String, String> entry6 = new HashMap<>();
        entry6.put("log", "Had a great day!");
        entry6.put("logDate", "2025-02-20");
        entry6.put("logTime", "10:30:00");
        entry6.put("sentimentScore", "9");


        HashMap<String, String> entry7 = new HashMap<>();
        entry7.put("log", "Feeling good.");
        entry7.put("logDate", "2025-02-21");
        entry7.put("logTime", "11:50:00");
        entry7.put("sentimentScore", "10");

        HashMap<String, String> entry8 = new HashMap<>();
        entry8.put("log", "Feeling good.");
        entry8.put("logDate", "2025-02-22");
        entry8.put("logTime", "11:50:00");
        entry8.put("sentimentScore", "7");




        //adds examples of entries to main menu logs
        EmotionLog.logs.add(entry1);
        EmotionLog.logs.add(entry2);
        EmotionLog.logs.add(entry3);
        EmotionLog.logs.add(entry4);
        EmotionLog.logs.add(entry5);
        EmotionLog.logs.add(entry6);
        EmotionLog.logs.add(entry7);
        EmotionLog.logs.add(entry8);


    }

    @Test
    void testMostPositiveDays(){
        List<HashMap<String,String>> result = EmotionTracker.mostPositiveDays();
        int expected = 5;//since from the example logs, there are 3 sent values greater than6
        int actual = result.size();//actual values the function returns
        assertEquals(expected, actual);

        //assertEquals checks the first 'expected' entries after checking if the expected logs = actual size of return logs
        assertEquals("10", result.get(0).get("sentimentScore"));
        assertEquals("10", result.get(1).get("sentimentScore"));//should list in descending order(highest sent score first)
        assertEquals("9", result.get(2).get("sentimentScore"));
        assertEquals("7", result.get(3).get("sentimentScore"));
        assertEquals("6", result.get(4).get("sentimentScore"));

    }

    @Test
    void testMostNegativeDays(){
        List<HashMap<String,String>> result = EmotionTracker.mostNegativeDays();
        int expected = 2;//there are 2 negative days in the example logs
        int actual = result.size();//actual values the function returns
        assertEquals(expected, actual);
        //checks if the expected logs = actual size of return logs

        assertEquals("1", result.get(0).get("sentimentScore"));//lowest score first(ascending order)
        assertEquals("3", result.get(1).get("sentimentScore"));
    }

    @Test
    void testGetSentimentPositive() throws ModelException, TranslateException, IOException {

        boolean expected = true; // the score should be greater than 5 to be positive so true
        String text = "Today I had an amazing day.";
        double result = Sentiment.getSentiment(text);
        assertEquals(expected, result > 5); // checks if the result is greater than 5 to be positive
    }

    @Test
    void testGetSentimentNegative() throws ModelException, TranslateException, IOException {

        boolean expected = true; // the score should be less than 5 to be positive so true
        String text = "Today I had a terrible day.";
        double result = Sentiment.getSentiment(text);
        assertEquals(expected, result < 5); // checks if the result is less than 5 to be positive
    }
    @Test
    void testLongestPositiveStreak() {

        int expected = 3; // the longest consecutive streak in the test logs
        HashMap<String,String> entry = EmotionTracker.longestPositiveStreak();

        assertEquals(expected, Integer.parseInt(entry.get("streak")));

    }

    @Test void testHigestImprovement() {

        int expected= 9; // highest jump in mood from test log
        int result = EmotionTracker.highestMoodImprovement();

        assertEquals(expected, result); // checks if the same improvement is found

    }

    @Test void testAverageSentiment() {

        String expected = "Positive";
        double result = EmotionTracker.averageSentimentScore();

        String Mood = result > 5 ? "Positive" : "Negative"; // the result returns an double but check if simply the average is negative or positive

        assertEquals(expected, Mood);

    }


    @Test
    void testTotalNegativeEntries(){
        int expected = 3;
        int actual = EmotionTracker.totalNegativeEntries();
        assertEquals(expected, actual);
    }

    @Test
    void testTotalPositiveEntries(){
        int expected = 5;
        int actual = EmotionTracker.totalPositiveEntries();
        assertEquals(expected, actual);
    }

    @Test
    void testOldestEntry(){
        String expected = "2025-02-15" + "11:50:00";
        String actual = EmotionTracker.oldestLogEntry();
        assertEquals(expected, actual);
    }

    @Test
    void testSaveandLoadLogs1(){
        EmotionLog.logs.clear();
        //EmotionLog.saveLogsToFile();
        EmotionLog.loadLogsFromFile();
        int expected = 0;
        int actual = EmotionLog.logs.size();
        assertEquals(expected, actual);
    }

    @Test
    void testclearLogs1(){
        EmotionLog.clearLogs();
        //EmotionLog.saveLogsToFile();
        EmotionLog.loadLogsFromFile();
        int expected = 0;
        int actual = EmotionLog.logs.size();
        assertEquals(expected, actual);
    }}


