package util;

import emotion.EmotionLog;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Reader {
    private static final String FILE_NAME = "logs.csv";

    public static List<EmotionLog> readFromCSV() {
        List<EmotionLog> logs = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            try {
                file.createNewFile();
                return logs;
            } catch (IOException e) {
                System.err.println("Error creating file: " + e.getMessage());
                return logs;
            }
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            reader.readLine();
            
            while ((line = reader.readLine()) != null) {
                try {
                    String[] values = line.split("\\|");
                    
                    if (values.length == 4) {
                        String date = values[0].trim();
                        String time = values[1].trim();
                        String entry = values[2].trim();
                        String score = values[3].trim();
                        
                        EmotionLog log = new EmotionLog(date, time, entry, score);
                        logs.add(log);
                    }
                } catch (Exception e) {
                    System.err.println("Error parsing line: " + line);
                    e.printStackTrace();
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }

        return logs;
    }
}
