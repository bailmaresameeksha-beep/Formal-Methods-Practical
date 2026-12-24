
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

class Main {

    static int factorial(int n) {
        int fact = 1;

        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        return fact;
    }

    public static void main(String[] args) {

        try {
            File file = new File("test.txt");
            Scanner sc = new Scanner(file);

            while (sc.hasNextInt()) {

                int input = sc.nextInt();
                int expected = sc.nextInt();

                int actual = factorial(input);

                try {
                    assert actual == expected :
                        "Expected: " + expected +
                        ", Actual: " + actual;

                    System.out.println(input + "! : Pass");

                } catch (AssertionError e) {
                    System.out.println(
                        input + "! : Error - " + e.getMessage()
                    );
                }
            }

            sc.close();

        } catch (FileNotFoundException e) {
            System.out.println("Test file not found!");
        }
    }
}
