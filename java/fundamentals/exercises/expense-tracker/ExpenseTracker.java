
import java.util.Scanner;

public class ExpenseTracker {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] descriptions = new String[10];
        double[] amounts = new double[10];

        int expenseCount = 0;
        int option = 0;

        while (option != 4) {
            System.out.println("\n===== EXPENSE TRACKER =====");
            System.out.println("1. Registrar despesa");
            System.out.println("2. Listar despesas");
            System.out.println("3. Exibir resumo");
            System.out.println("4. Sair");
            System.out.println("Escolha uma opção:");

            if (input.hasNextInt()) {
                option = input.nextInt();
                input.nextLine();
            } else {
                input.nextLine();
                option = 0;
            }

            switch (option) {
                case 1:
                    expenseCount = registerExpense(
                        input, descriptions, amounts, expenseCount
                    );
                    break;

                case 2:
                    listExpenses(descriptions, amounts, expenseCount);
                    break;

                case 3:
                    displaySummary(amounts, expenseCount);
                    break;

                case 4:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        }

        input.close();
    }

    public static int registerExpense(
        Scanner input,
        String[] descriptions,
        double[] amounts,
        int expenseCount
    ) {
        if (expenseCount >= descriptions.length) {
            System.out.println("Limite de despesas atingido!");
            return expenseCount;
        }

        String description;

        do {
            System.out.println("Digite a descrição da despesa:");
            description = input.nextLine().trim();

            if (description.isEmpty()) {
                System.out.println("A descrição não pode ficar vazia.");
            }

        } while (description.isEmpty());

        double amount = 0;
        boolean validAmount = false;

        while (!validAmount) {
            System.out.println("Digite o valor da despesa:");

            String amountInput = input.nextLine()
                .trim()
                .replace(",", ".");

            try {
                amount = Double.parseDouble(amountInput);

                if (amount > 0) {
                    validAmount = true;
                } else {
                    System.out.println("O valor deve ser maior que zero.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Digite um número.");
            }
        }

        descriptions[expenseCount] = description;
        amounts[expenseCount] = amount;
        expenseCount++;

        System.out.println("Despesa registrada com sucesso!");

        return expenseCount;
    }

    public static void listExpenses(
        String[] descriptions,
        double[] amounts,
        int expenseCount
    ) {
        if (expenseCount == 0) {
            System.out.println("Nenhuma despesa cadastrada.");
        } else {
            for (int i = 0; i < expenseCount; i++) {
                System.out.printf(
                    "Despesa: %s, Valor: R$ %.2f%n",
                    descriptions[i],
                    amounts[i]
                );
            }
        }
    }

    public static void displaySummary(
        double[] amounts,
        int expenseCount
    ) {
        if (expenseCount == 0) {
            System.out.println("Nenhuma despesa cadastrada.");
        } else {
            double total = 0;
            double largestExpense = amounts[0];

            for (int i = 0; i < expenseCount; i++) {
                total += amounts[i];

                if (amounts[i] > largestExpense) {
                    largestExpense = amounts[i];
                }
            }

            double average = total / expenseCount;

            System.out.println("\n===== RESUMO FINANCEIRO =====");
            System.out.println("Quantidade de despesas: " + expenseCount);
            System.out.printf("Total gasto: R$ %.2f%n", total);
            System.out.printf("Média das despesas: R$ %.2f%n", average);
            System.out.printf("Maior despesa: R$ %.2f%n", largestExpense);
        }
    }
}
