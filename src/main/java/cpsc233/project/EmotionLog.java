package cpsc233.project;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.io.*;


import ai.djl.ModelException;
import ai.djl.translate.TranslateException;



// class that extends HashMap to handle our designated log object functionality
public class EmotionLog extends HashMap<String, String>{
    private LocalDate date;
    private LocalTime time;
    private String entry;
    private double sentimentScore;


    // overload constructors depending on whether sentiment score is provided or not (for loading logs from a file vs. not loading form a file)
    public EmotionLog(String date, String time, String entry, String sentimentScore) throws ModelException, TranslateException, IOException {
        this.date = LocalDate.parse(date, DateTimeFormatter.ISO_LOCAL_DATE); // Assuming "yyyy-MM-dd" format
        this.time = LocalTime.parse(time, DateTimeFormatter.ISO_LOCAL_TIME);
        this.entry = entry;
        this.sentimentScore = Double.parseDouble(sentimentScore);

        this.put("logDate", date);
        this.put("logTime", time);
        this.put("log", entry);
        this.put("sentimentScore", String.valueOf(this.sentimentScore));
    }

    public EmotionLog(String date, String time, String entry) throws ModelException, TranslateException, IOException {
        // Initialize the HashMap with key-value pairs
        this.date = LocalDate.parse(date, DateTimeFormatter.ISO_LOCAL_DATE); // Assuming "yyyy-MM-dd" format
        this.time = LocalTime.parse(time, DateTimeFormatter.ISO_LOCAL_TIME);
        this.entry = entry;
        this.sentimentScore = Sentiment.getSentiment(entry);


        this.put("logDate", date);
        this.put("logTime", time);
        this.put("log", entry);
        this.put("sentimentScore", String.valueOf(Sentiment.getSentiment(entry)));
    }


    //getters for values
    public LocalDate getDate() {
        return this.date;
    }

    public LocalTime getTime() {
        return this.time;
    }

    public String getEntry() {
        return this.entry;
    }

    public double getScore() {
        return this.sentimentScore;
    }

    @Override
    public String toString() {
        return "Date: " + this.date + "\nTime: " + this.time + "\nSentiment Score: " + this.sentimentScore + "\nEntry: " + this.entry;
    }

    // equals() Method: Compare based on date, time, and entry (feelings)
    @Override
    public boolean equals(Object log) {
        if (this == log) return true;
        if (this == null || getClass() != this.getClass()) return false;
        EmotionLog other = (EmotionLog) log;
        return Objects.equals(this.date, other.date) &&
                Objects.equals(this.time, other.time) &&
                Objects.equals(this.entry, other.entry);
    }

    @Override
    public int hashCode() {
        return Objects.hash(date, time, entry);
    }

    // Comparator to compare logs by date
    public static class EmotionLogComparator implements Comparator<EmotionLog> {
        @Override
        public int compare(EmotionLog log1, EmotionLog log2) {
            // Compare by date first, then time if dates are equal
            int dateComparison = log1.date.compareTo(log2.date);
            if (dateComparison != 0) {
                return dateComparison;
            }
            return log1.time.compareTo(log2.time); // Compare by time if dates are the same
        }
    }
}
