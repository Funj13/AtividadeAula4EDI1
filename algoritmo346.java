import java.util.Scanner;

public class algoritmo346 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String frase;

        System.out.print("Digite uma frase: ");
        frase = sc.nextLine();

        int opcao;
        do {
            System.out.println("\nMENU");
            System.out.println("1 - Imprime o comprimento da frase");
            System.out.println("2 - Imprime os dois primeiros e os dois últimos caracteres da frase");
            System.out.println("3 - Imprime a frase espelhada");
            System.out.println("4 - Termina o algoritmo");
            System.out.print("OPCAO: ");
            opcao = sc.nextInt();
            sc.nextLine(); // Limpa o buffer

            switch (opcao) {
                case 1:
                    System.out.println("Comprimento da frase: " + frase.length());
                    break;
                case 2:
                    if (frase.length() >= 2) {
                        String doisPrimeiros = frase.substring(0, 2);
                        String doisUltimos = frase.substring(frase.length() - 2);
                        System.out.println("Dois primeiros: " + doisPrimeiros);
                        System.out.println("Dois últimos: " + doisUltimos);
                    } else {
                        System.out.println("A frase deve ter pelo menos 2 caracteres.");
                    }
                    break;
                case 3:
                    StringBuilder espelhada = new StringBuilder(frase).reverse();
                    System.out.println("Frase espelhada: " + espelhada);
                    break;
                case 4:
                    System.out.println("Algoritmo encerrado.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 4);

        sc.close();
    }

}