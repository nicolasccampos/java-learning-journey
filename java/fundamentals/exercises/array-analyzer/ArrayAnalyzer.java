import java.util.Scanner;


public class ArrayAnalyzer {

    public static int calculateSum(int[] numbers) {
        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        return sum;
    }
    public static int countEvenNumbers(int[] numbers) {
        int count = 0;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0) {
                count++;
            }
        }

        return count;
    }
    public static int findLargest(int[] numbers){
        int largest = numbers[0];
        for (int i = 1; i < numbers.length; i++){
            if (numbers[i] > largest){
                largest = numbers[i];
            }
        }
        return largest;
    }
    public static int findSmallest(int[] numbers) {
        int smallest = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < smallest) {
                smallest = numbers[i];
            }
        }
        return smallest;
    }

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        System.out.println("Digite o tamanho do array: ");

        while(!input.hasNextInt()) {
            System.out.println("Entrada inválida. Por favor, digite um número inteiro.");
            input.next(); 
        }
        int arraySize = input.nextInt();

        while (arraySize <= 0) {
            System.out.println("O tamanho do array deve ser um número inteiro positivo. Por favor, digite novamente: ");

            while (!input.hasNextInt()) {
                System.out.println("Entrada inválida. Por favor, digite um número inteiro.");
                input.next();
            }

            arraySize = input.nextInt();
        }

        int[] numbers = new int[arraySize];
        System.out.println("Digite os elementos do array: ");

        for (int i = 0; i < arraySize; i++){
            while(!input.hasNextInt()) {
                System.out.println("Entrada inválida. Por favor, digite um número inteiro.");
                input.next(); 
            }
            numbers[i] = input.nextInt();
        }

        int sum = calculateSum(numbers);
        int evenCount = countEvenNumbers(numbers);
        int largest = findLargest(numbers);
        int smallest = findSmallest(numbers);

        System.out.println("Sum: " + sum);
        System.out.println("Count of even numbers: " + evenCount);
        System.out.println("Largest number: " + largest);
        System.out.println("Smallest number: " + smallest);

        input.close();
    }
}