import java.util.*;
import java.io.*;





public class MainMenu {
    static Scanner sc = new Scanner(System.in);// sets scanner for user input for the menu


    public static void main(String[] args) {

        while(true) {
            System.out.println("\n--- Emotional Wellness Tracker ---");
            System.out.println("1. Log Feelings");
            System.out.println("2. View Logs");
            System.out.println("3. View Emotional Wellness");
            System.out.println("4. Exit");
            System.out.print("Please Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if(choice == 1) {
                logFeelings(sc);
            }
            else if(choice == 2) {
                viewLogs(sc);
            }
            else if(choice == 3) {
                viewEmotionalWellness(sc);
            }
            else if(choice == 4) {
                saveLogsToFile();
            }
        }
    }

    //function to Log Feelings from user
    public static void logFeelings(Scanner sc) {

    }

    public static void viewLogs(Scanner sc) {

    }

    public static void viewEmotionalWellness(Scanner sc) {

    }

    public static void viewEmotionalWellness() {}
}
