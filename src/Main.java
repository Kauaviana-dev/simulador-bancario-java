import java.util.Scanner;
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean executando = true;

        System.out.println("Bem-vindo ao simulador bancário!");

        ContaBancaria conta = null;

        while (conta == null) {

            System.out.print("Digite o nome do titular: ");
            String titular = scanner.nextLine();

            try {
                conta = new ContaBancaria(titular);
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
        System.out.println("Titular: " + conta.getTitular());
        System.out.printf("Saldo atual: R$ %.2f%n", conta.getSaldo());

        while (executando) {
            exibirMenu();

            String opcao = scanner.nextLine().trim();

            switch (opcao) {
                case "1" -> {
                    System.out.printf("Saldo atual: R$ %.2f%n", conta.getSaldo());
                }
                case "2" -> realizarDeposito(scanner, conta);

                case "3" -> realizarSaque(scanner, conta);

                case "4" -> {
                    System.out.println("Saindo do simulador...");
                    executando = false;
                }
                default -> System.out.println("Opção inválida! Digite 1, 2, 3 ou 4.");
            }
        }
        scanner.close();
    }

    private static void exibirMenu() {

        System.out.println("\nEscolha uma opção do menu:");
        System.out.println("[1] Saldo");
        System.out.println("[2] Depositar");
        System.out.println("[3] Sacar");
        System.out.println("[4] Sair");
        System.out.print("Opção: ");
    }

    private static BigDecimal lerValor(Scanner scanner, String mensagem) {

        System.out.print(mensagem);

        String entrada = scanner.nextLine().trim().replace(",", ".");

        try {
            return new BigDecimal(entrada);
        } catch (NumberFormatException e) {
            System.out.println("Valor inválido");
            return null;
        }
    }

    private static void realizarDeposito(Scanner scanner, ContaBancaria conta) {

        BigDecimal valorDeposito = lerValor(scanner, "Digite o valor do depósito: ");

        if (valorDeposito == null) {
            return;
        }
        try {
            conta.depositar(valorDeposito);
            System.out.printf("Saldo atual: R$ %.2f%n", conta.getSaldo());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void realizarSaque(Scanner scanner, ContaBancaria conta) {

        BigDecimal valorSaque = lerValor(scanner, "Digite o valor do saque: ");

        if (valorSaque == null) {
            return;
        }
        try {
            conta.sacar(valorSaque);
            System.out.printf("Saldo atual: R$ %.2f%n", conta.getSaldo());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}