import java.util.Scanner;

public class Tabuada {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int fator = scanner.nextInt();

        while (fator < 1) {
            System.out.println("Número inválido. Digite outro número maior que zero: ");
            fator = scanner.nextInt();
        }

        System.out.println("\nTabuada do " + fator);

        int i = 1;
        while (i <= 10) {
            System.out.println(fator + " x " + i + " = " + (fator * i));
            i++;
        }

        int opcao;

        do {
            System.out.println("\nVocê deseja: ");
            System.out.println("1 - Continuar");
            System.out.println("2 - Sair");
            System.out.println("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.println("Escreva uma palavra ou frase: ");
                String frase = scanner.nextLine();

                System.out.println("Você digitou: " + frase);
            } else if (opcao == 2) {
                System.out.println("Obrigada por utilizar nosso sistema, espero que tenha gostado!");
            } else {
                System.out.println("Opção inválida.");
            }
        } while (opcao != 2);

        scanner.close();
    }
}
