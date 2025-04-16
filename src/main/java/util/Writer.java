package util;

import emotion.EmotionLog;
import emotion.EmotionLogs;
import java.io.*;
import java.util.ArrayList;

public class Writer {
    public static void writeToCSV(File file, ArrayList<EmotionLog> logs) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            // Write header
            writer.write("Date|Time|Entry|Score");
            writer.newLine();
            
            // Write logs
            for (EmotionLog log : logs) {
                writer.write(String.format("%s|%s|%s|%s",
                    log.getDate(),
                    log.getTime(),
                    log.getEntry(),
                    log.getScore()));
                writer.newLine();
            }
        }
    }
}
