import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class myThirteenthapp {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        File inputFile = null;


        while (true) {
            System.out.print("Enter input file path: ");
            String inputPath = keyboard.nextLine();

            inputFile = new File(inputPath);

            if (inputFile.exists()) {
                break;
            } else {
                System.out.println("Error: File does not exist. Please try again.");
            }
        }

        System.out.print("Enter output file path: ");
        String outputPath = keyboard.nextLine();

        int lineCount = 0;
        HashMap<String, Integer> wordCounts = new HashMap<>();

        try {
            Scanner fileScanner = new Scanner(inputFile);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                lineCount++;


                String[] words = line.split("\\W+");

                for (String word : words) {
                    if (!word.isEmpty()) {
                        word = word.toLowerCase();

                        if (wordCounts.containsKey(word)) {
                            wordCounts.put(word, wordCounts.get(word) + 1);
                        } else {
                            wordCounts.put(word, 1);
                        }
                    }
                }
            }

            fileScanner.close();


            System.out.println("\n----- FILE ANALYSIS -----");
            System.out.println("Total Number of Lines: " + lineCount);
            System.out.println("\nWord Occurrences:");

            for (Map.Entry<String, Integer> entry : wordCounts.entrySet()) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }


            PrintWriter writer = new PrintWriter(outputPath);

            writer.println("----- FILE ANALYSIS -----");
            writer.println("Total Number of Lines: " + lineCount);
            writer.println();
            writer.println("Word Occurrences:");

            for (Map.Entry<String, Integer> entry : wordCounts.entrySet()) {
                writer.println(entry.getKey() + " : " + entry.getValue());
            }

            writer.close();

            System.out.println("\nResults successfully written to output file.");

        } catch (IOException e) {
            System.out.println("An error occurred while processing the file.");
            e.printStackTrace();
        }

        keyboard.close();
    }
}