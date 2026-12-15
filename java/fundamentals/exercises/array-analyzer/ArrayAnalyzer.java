import java.util.Scanner;


public class ArrayAnalyzer {

    public static int calculateSum(int[] n) {
        int sum = 0;

        for (int i = 0; i < n.length; i++) {
            sum += n[i];
        }

        return sum;
    }
    public static int countEvenNumbers(int[] n) {
        int count = 0;

        for (int i = 0; i < n.length; i++) {
            if (n[i] % 2 == 0) {
                count++;
            }
        }

        return count;
    }
    public static int findLargest(int[] n){
        int largest = n[0];
        for (int i = 1; i < n.length; i++){
            if (n[i] > largest){
                largest = n[i];
            }
        }
        return largest;
    }
    public static int findSmallest(int[] n) {
        int smallest = n[0];
        for (int i = 1; i < n.length; i++) {
            if (n[i] < smallest) {
                smallest = n[i];
            }
        }
        return smallest;
    }

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        System.out.println("Digite o tamanho do array: ");

        int n = input.nextInt();
        int[] numbers = new int[n];

        System.out.println("Digite os elementos do array: ");
        for (int i = 0; i < n; i++){
            numbers[i] = input.nextInt();
        }

        int sum = calculateSum(numbers);
        int evenCount = countEvenNumbers(numbers);
        int largest = findLargest(numbers);
        int smallest = findSmallest(numbers);

        sum = calculateSum(numbers);
        evenCount = countEvenNumbers(numbers);
        largest = findLargest(numbers);
        smallest = findSmallest(numbers);

        System.out.println("Sum: " + sum);
        System.out.println("Count of even numbers: " + evenCount);
        System.out.println("Largest number: " + largest);
        System.out.println("Smallest number: " + smallest);

        input.close();
    }
}