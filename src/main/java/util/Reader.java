package util;

import emotion.EmotionLog;
import emotion.EmotionLogs;
import java.io.*;
import java.util.ArrayList;

public class Reader {
    private static final String FILE_NAME = "logs.csv";

    public static void readFromCSV() {
        ArrayList<EmotionLog> loadedLogs = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.err.println("\nNo logs to load! Try creating some.");
            try {
                file.createNewFile();
            } catch (IOException e) {
                System.err.println("Error creating file: " + e.getMessage());
            }
            return;  // don't clear existing logs if file doesn't exist (whoops)
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            reader.readLine(); // skip header
            
            while ((line = reader.readLine()) != null) {
                try {
                    String[] values = line.split("\\|");
                    
                    if (values.length == 4) {
                        String date = values[0].trim();
                        String time = values[1].trim();
                        String entry = values[2].trim();
                        String score = values[3].trim();
                        
                        EmotionLog log = new EmotionLog(date, time, entry, score);
                        loadedLogs.add(log);
                    }
                } catch (Exception e) {
                    System.err.println("Error parsing line: " + line);
                    e.printStackTrace();
                }
            }
            
            // only update logs if we successfully loaded some
            if (!loadedLogs.isEmpty()) {
                EmotionLogs.logs.clear();
                EmotionLogs.logs.addAll(loadedLogs);
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}
