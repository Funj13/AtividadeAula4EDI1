import java.util.Scanner;

public class algoritmo351 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] nomes = {"ANITA", "GUTO", "JOAO", "PEDRO", "FILIPE"};

        System.out.print("Digite o numero da pessoa (1 a 5): ");
        int numero = sc.nextInt();

        if (numero >= 1 && numero <= 5) {
            System.out.println(nomes[numero - 1]);
        } else {
            System.out.println("Número inválido.");
        }

        sc.close();
    }
}