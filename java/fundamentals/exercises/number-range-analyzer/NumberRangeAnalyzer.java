import java.util.Scanner;

public class NumberRangeAnalyzer {

    public static boolean isOdd(int number) {
        return number % 2 != 0;
    }

    public static boolean isEven(int number) {
        return !isOdd(number);
    }

    public static void main(String[] args) {
        int sumAll = 0;
        int sumEven = 0;
        int sumOdd = 0;
        int countEven = 0;
        int countOdd = 0;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Escreva 10 números inteiros:");

        for (int i = 1; i <= 10; i++) {
            System.out.print(i + "º número: ");
            int number = scanner.nextInt();

            sumAll += number;

            if (isEven(number)) {
                sumEven += number;
                countEven++;
            } else {
                sumOdd += number;
                countOdd++;
            }
        }

        System.out.println("Sum of all numbers: " + sumAll);
        System.out.println("Sum of even numbers: " + sumEven);
        System.out.println("Sum of odd numbers: " + sumOdd);
        System.out.println("Count of even numbers: " + countEven);
        System.out.println("Count of odd numbers: " + countOdd);

        scanner.close();
    }
}
