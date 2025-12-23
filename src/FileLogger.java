import java.io.*;
import java.time.LocalDateTime;
import java.util.Scanner;

public class FileLogger {

    static String fileName = "log.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // TASK 1: Simple FileWriter Log
            System.out.println("Enter log message:");
            String userMessage = sc.nextLine();
            writeSimpleLog(userMessage);

            // TASK 2: BufferedWriter with Timestamp
            writeBufferedLog("Application Started", "INFO");
            writeBufferedLog("Invalid age input", "ERROR");

            // TASK 3: Generate 50 Logs
            generateBulkLogs();

            // TASK 4: Log Analyzer
            analyzeLogs();

        } catch (Exception e) {
            e.printStackTrace();
        }
        sc.close();
    }

    // Task 1
    static void writeSimpleLog(String message) throws IOException {
        FileWriter fw = new FileWriter(fileName, true);
        fw.write(message + "\n");
        fw.close();
    }

    // Task 2
    static void writeBufferedLog(String message, String level) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(fileName, true));
        bw.write(LocalDateTime.now() + " " + level + " " + message);
        bw.newLine();
        bw.close();
    }

    // Task 3
    static void generateBulkLogs() throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(fileName, true));

        for (int i = 1; i <= 25; i++) {
            bw.write(LocalDateTime.now() + " INFO Info log " + i);
            bw.newLine();
        }

        for (int i = 1; i <= 15; i++) {
            bw.write(LocalDateTime.now() + " WARN Warning log " + i);
            bw.newLine();
        }

        for (int i = 1; i <= 10; i++) {
            bw.write(LocalDateTime.now() + " ERROR Error log " + i);
            bw.newLine();
        }

        bw.close();
    }

    // Task 4
    static void analyzeLogs() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(fileName));

        String line;
        int total = 0, info = 0, warn = 0, error = 0;
        String longest = "";
        String firstTime = "", lastTime = "";

        while ((line = br.readLine()) != null) {
            total++;

            if (line.contains("INFO")) info++;
            if (line.contains("WARN")) warn++;
            if (line.contains("ERROR")) error++;

            if (line.length() > longest.length()) {
                longest = line;
            }

            if (total == 1) {
                firstTime = line.substring(0, 19);
            }
            lastTime = line.substring(0, 19);
        }

        br.close();

        System.out.println("\n---- LOG ANALYSIS ----");
        System.out.println("Total Lines: " + total);
        System.out.println("INFO Count: " + info);
        System.out.println("WARN Count: " + warn);
        System.out.println("ERROR Count: " + error);
        System.out.println("Longest Line: " + longest);
        System.out.println("First Timestamp: " + firstTime);
        System.out.println("Last Timestamp: " + lastTime);
    }
}
