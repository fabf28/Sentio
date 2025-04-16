package util;

import emotion.EmotionLog;
import emotion.EmotionLogs;
import java.io.*;
import java.util.ArrayList;
/**
 * Class that handles loading a csv file
 *
 * @author Rumeza Fatima, Subomi Ibitowa, Favour Iheanyichukwu
 * @date 16/4/25
 * @tutorial T12
 */
public class Reader {
    /**
     * Load csv file and turns each entry into EmotionLog objects
     * @param file
     * @throws IOException
     */
    public static void readFromCSV(File file) throws IOException {
        ArrayList<EmotionLog> loadedLogs = new ArrayList<>();

        if (!file.exists()) {
            throw new IOException("File does not exist: " + file.getName());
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
        }
    }
}
