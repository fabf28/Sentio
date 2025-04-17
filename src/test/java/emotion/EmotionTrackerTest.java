package emotion;

import ai.djl.ModelException;
import ai.djl.translate.TranslateException;
import emotion.EmotionLog;
import emotion.EmotionLogs;
import emotion.EmotionTracker;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EmotionTrackerTest {
    @BeforeEach
    void setUp() throws Exception {
        //clear all pre-existing logs before "each" test to prevent data contamination
        EmotionLogs.logs.clear();

        //Add random missing logs as samples
        EmotionLog entry1 = new EmotionLog(
                "2025-02-15",
                "11:50:00",
                "Feeling okay.",
                "6"
        );

        EmotionLog entry2 = new EmotionLog(
                "2025-02-16",
                "20:10:00",
                "Worst day ever...",
                "1"
        );

        EmotionLog entry3 = new EmotionLog(
                "2025-02-17",
                "09:20:00",
                "Feeling neutral.",
                "5"
        );

        EmotionLog entry4 = new EmotionLog(
                "2025-02-18",
                "08:45:00",
                "Super happy and excited!",
                "10"
        );

        EmotionLog entry5 = new EmotionLog(
                "2025-02-19",
                "14:15:00",
                "Feeling sad today.",
                "3"
        );

        EmotionLog entry6 = new EmotionLog(
                "2025-02-20",
                "10:30:00",
                "Had a great day!",
                "9"
        );

        EmotionLog entry7 = new EmotionLog(
                "2025-02-21",
                "11:50:00",
                "Feeling good.",
                "10"
        );

        EmotionLog entry8 = new EmotionLog(
                "2025-02-22",
                "11:50:00",
                "Feeling good.",
                "7"
        );



        //adds examples of entries to main menu logs
        EmotionLogs.logs.add(entry1);
        EmotionLogs.logs.add(entry2);
        EmotionLogs.logs.add(entry3);
        EmotionLogs.logs.add(entry4);
        EmotionLogs.logs.add(entry5);
        EmotionLogs.logs.add(entry6);
        EmotionLogs.logs.add(entry7);
        EmotionLogs.logs.add(entry8);


    }

    @Test
    void testMostPositiveDays(){
        List<EmotionLog> result = EmotionTracker.mostPositiveDays();
        int expected = 5;//since from the example logs, there are 3 sent values greater than6
        int actual = result.size();//actual values the function returns
        assertEquals(expected, actual);

        //assertEquals checks the first 'expected' entries after checking if the expected logs = actual size of return logs
        assertEquals(10, result.get(0).getScore());
        assertEquals(10, result.get(1).getScore());//should list in descending order(highest sent score first)
        assertEquals(9, result.get(2).getScore());
        assertEquals(7, result.get(3).getScore());
        assertEquals(6, result.get(4).getScore());

    }

    @Test
    void testMostNegativeDays(){
        List<EmotionLog> result = EmotionTracker.mostNegativeDays();
        int expected = 2;//there are 2 negative days in the example logs
        int actual = result.size();//actual values the function returns
        assertEquals(expected, actual);
        //checks if the expected logs = actual size of return logs

        assertEquals(1, result.get(0).getScore());//lowest score first(ascending order)
        assertEquals(3, result.get(1).getScore());
    }



    @Test
    void testLongestPositiveStreak() {

        int expected = 3; // the longest consecutive streak in the test logs
        HashMap<String, String> entry = EmotionTracker.longestPositiveStreak();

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
    void testOldestEntry() throws ModelException, TranslateException, IOException {
        EmotionLog expected = new EmotionLog(
                "2025-02-15",
                "11:50:00",
                "Feeling okay.",
                "6"
        );
        EmotionLog actual = EmotionTracker.oldestLogEntry();
        assertEquals(expected, actual);
    }

}


