import java.util.Scanner;

public class NumberRangeAnalyzer {
    

    public static void main(String[] args) {
        int sumAll = 0;
        int sumEven = 0;
        int sumOdd = 0;
        int countEven = 0;
        int countOdd = 0;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Escreva 10 números inteiros:");

        for(int i = 1; i<= 10; i++){
            System.out.print(i + "° número: ");
            int number = scanner.nextInt();
            sumAll += number;
            if(number % 2 == 0){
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
