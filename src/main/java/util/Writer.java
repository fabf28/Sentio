package util;

import emotion.EmotionLog;
import java.io.*;
import java.util.List;

public class Writer {
    private static final String PIPE_DELIMITER = "|";
    private static final String FILE_NAME = "logs.csv";

    public static void writeToCSV(List<EmotionLog> logs) {
        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            // write header
            writer.write("Date|Time|Entry|Score\n");
            
            // write each log entry
            for (EmotionLog log : logs) {
                StringBuilder line = new StringBuilder();
                line.append(log.getDate()).append(PIPE_DELIMITER);
                line.append(log.getTime()).append(PIPE_DELIMITER);
                line.append(log.getEntry()).append(PIPE_DELIMITER);
                line.append(log.getScore()).append("\n");
                
                writer.write(line.toString());
            }
            
            writer.flush();
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }
}
