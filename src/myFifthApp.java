public class myFifthApp {
    public static void main(String[] args) {


        printPattern('*', 6, 3);
        printPattern('#', 8, 2);
    }


    private static void printPattern(char character, int count, int lines) {
        for (int i = 0; i < lines; i++) {
            for (int j = 0; j < count; j++) {
                System.out.print(character);
            }
            System.out.println();
        }
    }
}