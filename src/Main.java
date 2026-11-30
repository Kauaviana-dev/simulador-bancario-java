import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);
        System.out.println();

        System.out.println("Bem vindo ao simulador bancário!");

        switch (scanner.nextLine().trim()){

            case "1" -> System.out.println();
            case "2" -> System.out.println();
            case "3" -> System.out.println();
            case "4" -> System.out.println();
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