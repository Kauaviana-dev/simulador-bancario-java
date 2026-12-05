import java.util.Scanner;
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean executando = true;

        System.out.println("Bem-vindo ao simulador bancário!");

        BigDecimal saldo = BigDecimal.ZERO;

        System.out.printf("Saldo atual: R$ %.2f%n", saldo);

        while (executando) {
            System.out.println("\nEscolha uma opção do menu:");
            System.out.println("[1] Saldo");
            System.out.println("[2] Depositar");
            System.out.println("[3] Sacar");
            System.out.println("[4] Sair");
            System.out.print("Opção: ");

            String opcao = scanner.nextLine().trim();

            switch (opcao) {
                case "1" -> {
                    System.out.printf("Saldo atual: R$ %.2f%n", saldo);
                }
                case "2" -> {
                    System.out.print("Digite o valor do depósito: ");
                    String entrada = scanner.nextLine().trim().replace(",", ".");
                    try {
                        BigDecimal valorDeposito = new BigDecimal(entrada);
                        if (valorDeposito.compareTo(BigDecimal.ZERO) > 0) {
                            saldo = saldo.add(valorDeposito);
                            System.out.printf("Saldo atual: R$ %.2f%n", saldo);
                        } else {
                            System.out.println("Valor do depósito precisa ser maior que zero (0)");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Valor inválido");
                    }
                }
                case "3" -> {
                    System.out.print("Digite o valor do saque: ");
                    String entrada = scanner.nextLine().trim().replace(",", ".");
                    try {
                        BigDecimal valorSaque = new BigDecimal(entrada);
                        if (valorSaque.compareTo(BigDecimal.ZERO) <= 0) {
                            System.out.println("Valor de saque precisa ser maior que zero (0)");
                            System.out.printf("Saldo atual: R$ %.2f%n", saldo);
                        } else if (valorSaque.compareTo(saldo) > 0) {
                            System.out.println("Saldo insuficiente");
                            System.out.printf("Saldo atual: R$ %.2f%n", saldo);
                        } else {
                            saldo = saldo.subtract(valorSaque);
                            System.out.printf("Saldo atual: R$ %.2f%n", saldo);
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Valor inválido");
                    }
                }
                case "4" -> {
                    System.out.println("Saindo do simulador...");
                    executando = false;
                }
                default -> System.out.println("Opção inválida! Digite 1, 2, 3 ou 4.");
            }
        }
        scanner.close();
    }
}