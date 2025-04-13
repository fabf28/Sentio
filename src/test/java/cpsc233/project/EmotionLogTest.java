package cpsc233.project;

import ai.djl.ModelException;
import ai.djl.translate.TranslateException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EmotionLogTest {

    @Test
    void testGetDate() {
        try {

            EmotionLog log1 = new EmotionLog("2025-02-22", "11:50:00", "I feel happy", "5");
            LocalDate expected = LocalDate.parse("2025-02-22", DateTimeFormatter.ISO_LOCAL_DATE);
            LocalDate actual = log1.getDate();

            //assertEquals checks the first 'expected' entries after checking if the expected logs = actual size of return logs
            assertEquals(expected, actual);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    void testGetEntry(){
        try {
            EmotionLog log2 = new EmotionLog("2025-02-22", "11:50:00", "I feel happy", "8");
            String expected = "I feel happy";
            String actual = log2.getEntry();

            //assertEquals checks the first 'expected' entries after checking if the expected logs = actual size of return logs
            assertEquals(expected, actual);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    void testGetTime() {
        try {
            EmotionLog log3 = new EmotionLog("2025-02-22", "11:50:00", "I feel happy", "5");
            LocalTime expected = LocalTime.parse("11:50:00", DateTimeFormatter.ISO_LOCAL_TIME);
            LocalTime actual = log3.getTime();

            //assertEquals checks the first 'expected' entries after checking if the expected logs = actual size of return logs
            assertEquals(expected, actual);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    void testGetSentiment(){
        try {
            EmotionLog log4 = new EmotionLog("2025-02-22", "11:50:00", "I feel happy", "8");
            double expected = 8;
            double actual = log4.getScore();

            //assertEquals checks the first 'expected' entries after checking if the expected logs = actual size of return logs
            assertEquals(expected, actual);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    void testToString(){
        try {
            EmotionLog log5 = new EmotionLog("2025-02-22", "11:50:00", "I feel happy", "8");
            String expected = "Date: 2025-02-22\nTime: 11:50\nSentiment Score: 8.0\nEntry: I feel happy";
            String actual = log5.toString();

            //assertEquals checks the first 'expected' entries after checking if the expected logs = actual size of return logs
            assertEquals(expected, actual);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    void testEqualsTrue(){
        try {
            EmotionLog log5 = new EmotionLog("2025-02-22", "11:50:00", "I feel happy", "8");
            EmotionLog log6 = new EmotionLog("2025-02-22", "11:50:00", "I feel happy", "8");
            boolean expected = true;
            boolean actual = log5.equals(log6);

            //assertEquals checks the first 'expected' entries after checking if the expected logs = actual size of return logs
            assertEquals(expected, actual);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    void testEqualsFalse(){
        try {
            EmotionLog log5 = new EmotionLog("2025-02-02", "11:50:00", "I feel happy", "8");
            EmotionLog log6 = new EmotionLog("2025-02-22", "11:50:00", "I feel happy", "8");
            boolean expected = false;
            boolean actual = log5.equals(log6);

            //assertEquals checks the first 'expected' entries after checking if the expected logs = actual size of return logs
            assertEquals(expected, actual);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

        //TODO: testHashCode
        //TODO: maybe testComparatorCompare

    @Test
    void testComparatorCompareLessthan(){
        try {
            EmotionLog log5 = new EmotionLog("2025-02-22", "11:40:00", "I feel happy", "8");
            EmotionLog log6 = new EmotionLog("2025-02-22", "11:50:00", "I feel happy", "8");
            System.out.println(log5.hashCode());
            EmotionLog.EmotionLogComparator comparator = new EmotionLog.EmotionLogComparator();
            boolean expected = true;
            boolean actual = comparator.compare(log5, log6) < 0;

            //assertEquals checks the first 'expected' entries after checking if the expected logs = actual size of return logs
            assertEquals(expected, actual);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    void testComparatorCompareEqual(){
        try {
            EmotionLog log5 = new EmotionLog("2025-02-22", "11:50:00", "I feel happy", "8");
            EmotionLog log6 = new EmotionLog("2025-02-22", "11:50:00", "I feel happy", "8");
            EmotionLog.EmotionLogComparator comparator = new EmotionLog.EmotionLogComparator();
            int expected = 0;
            int actual = comparator.compare(log5, log6);

            //assertEquals checks the first 'expected' entries after checking if the expected logs = actual size of return logs
            assertEquals(expected, actual);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    void testComparatorCompareMorethan(){
        try {
            EmotionLog log5 = new EmotionLog("2025-02-22", "11:50:00", "I feel happy", "8");
            EmotionLog log6 = new EmotionLog("2025-02-20", "11:50:00", "I feel happy", "8");
            EmotionLog.EmotionLogComparator comparator = new EmotionLog.EmotionLogComparator();
            boolean expected = true;
            boolean actual = comparator.compare(log5, log6) > 0;

            //assertEquals checks the first 'expected' entries after checking if the expected logs = actual size of return logs
            assertEquals(expected, actual);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    void testHashcode(){
        try {
            EmotionLog log6 = new EmotionLog("2025-02-20", "11:50:00", "I feel happy", "8");
            int expected = 1064568082;
            int actual = log6.hashCode();

            //assertEquals checks the first 'expected' entries after checking if the expected logs = actual size of return logs
            assertEquals(expected, actual);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}


