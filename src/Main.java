import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean executando = true;

        System.out.println("Bem-vindo ao simulador bancário!");

        while (executando) {
            System.out.println("\nEscolha uma opção do menu:");
            System.out.println("[1] Saldo");
            System.out.println("[2] Depositar");
            System.out.println("[3] Sacar");
            System.out.println("[4] Sair");
            System.out.print("Opção: ");

        String opcao = scanner.nextLine().trim();

        switch (opcao) {
            case "1" -> System.out.println("Consultar Saldo");
            case "2" -> System.out.println("Depósito");
            case "3" -> System.out.println("Saque");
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




































// iniciar o leitor do teclad0

// entrar no simulador e dentro do somulador terá um menu

// nesse menu, terá 4 opções:

// consultar saldo, depositar, sacar e sair

// Caso clique em consultar saldo, verificareá o saldo disponível e sairá

// Caso escolha depositar, adicione o valor do depósito e verifique no consultar saldo para ver se funcionou,
// após isso sairá

// Por fim, caso escolha o sacar, só será sacado o valor disponível na margem máxima do saldo, se passar,
// não sai dinheiro, para isso, precisa consultar o saldo antes de sacar

// o batão de sair é para caso erre numeros ou caracteres ou sair por escolha.