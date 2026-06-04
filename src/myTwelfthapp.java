import java.io.*;
import java.util.*;

public class myTwelfthapp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean continueProgram = true;

        while (continueProgram) {

            System.out.print("Enter input file path: ");
            String inputFile = scanner.nextLine();

            System.out.print("Enter output file path: ");
            String outputFile = scanner.nextLine();

            List<String> lines = new ArrayList<>();

            try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))) {

                String line;

                while ((line = reader.readLine()) != null) {
                    lines.add(line);
                }

                Collections.sort(lines);

                int numberOfLines = lines.size();

                System.out.println("Number of lines: " + numberOfLines);

                try (PrintWriter writer = new PrintWriter(new FileWriter(outputFile))) {

                    writer.println("Sorted Content:");
                    writer.println("----------------");

                    for (String str : lines) {
                        writer.println(str);
                    }

                    writer.println();
                    writer.println("Number of lines: " + numberOfLines);
                }

                System.out.println("File processed successfully.");

            } catch (FileNotFoundException e) {
                System.out.println("Error: Input file does not exist.");
            } catch (IOException e) {
                System.out.println("An error occurred while processing the file.");
            }

            System.out.print("Do you want to process another file? (yes/no): ");
            String answer = scanner.nextLine();

            if (!answer.equalsIgnoreCase("yes")) {
                continueProgram = false;
            }
        }

        System.out.println("Program terminated.");
        scanner.close();
    }
}