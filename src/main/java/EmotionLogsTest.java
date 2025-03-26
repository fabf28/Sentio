import ai.djl.ModelException;
import ai.djl.translate.TranslateException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EmotionLogsTest {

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
    void testSaveandLoadLogs1(){
        EmotionLogs.logs.clear();
        //EmotionLog.saveLogsToFile();
        EmotionLogs.loadLogsFromFile();
        int expected = 0;
        int actual = EmotionLogs.logs.size();
        assertEquals(expected, actual);
    }

    @Test
    void testclearLogs1(){
        EmotionLogs.clearLogs();
        //EmotionLog.saveLogsToFile();
        EmotionLogs.loadLogsFromFile();
        int expected = 0;
        int actual = EmotionLogs.logs.size();
        assertEquals(expected, actual);
    }

}


