public class myTenthApp {

    public static int[] countAndSumElements(int[] input) {


        if (input == null || input.length == 0) {
            return new int[]{};
        }

        int negativeCount = 0;
        int positiveSum = 0;


        for (int number : input) {

            if (number < 0) {
                negativeCount++;
            }

            if (number > 0) {
                positiveSum += number;
            }
        }


        return new int[]{negativeCount, positiveSum};
    }

    public static void main(String[] args) {

        int[] input = {1, 2, 3, 4, 5, -3, -2, -1};

        int[] result = countAndSumElements(input);

        System.out.println("Negative numbers count: " + result[0]);
        System.out.println("Sum of positive numbers: " + result[1]);
    }
}
