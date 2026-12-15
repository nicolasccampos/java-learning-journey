import java.util.Scanner;
public class TextAnalyzer {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite um texto para análise: ");
        String inputText = input.nextLine();

        int characterCount =inputText.length();
        String upperCase = inputText.toUpperCase();
        String lowerCase = inputText.toLowerCase();
        System.out.println("Análise do texto:");

        if (inputText.isEmpty()) {
            System.out.println("O texto está vazio.");
        } else {
            char firstChar = inputText.charAt(0);

            System.out.println("Número de caracteres: " + characterCount);
            System.out.println("Caixa alta: " + upperCase);
            System.out.println("Caixa baixa: " + lowerCase);
            System.out.println("Primeiro caractere: " + firstChar);
        }
        input.close();
    }
}
