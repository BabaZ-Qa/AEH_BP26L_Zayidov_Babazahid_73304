import java.util.Scanner;

public class mySixthApp {

    // Recursive factorial
    public static long recursiveFactorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * recursiveFactorial(n - 1);
    }

    // Iterative factorial
    public static long iterativeFactorial(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = scanner.nextInt();


        long startRecursive = System.nanoTime();
        long recursiveResult = recursiveFactorial(n);
        long endRecursive = System.nanoTime();
        long timeRecursive = endRecursive - startRecursive;


        long startIterative = System.nanoTime();
        long iterativeResult = iterativeFactorial(n);
        long endIterative = System.nanoTime();
        long timeIterative = endIterative - startIterative;


        System.out.println("\nRecursive Result: " + recursiveResult);
        System.out.println("Recursive Sure (ns): " + timeRecursive);

        System.out.println("\nIterative Result: " + iterativeResult);
        System.out.println("Iterative Sure (ns): " + timeIterative);

        scanner.close();
    }
}