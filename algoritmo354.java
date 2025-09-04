import java.util.Scanner;

public class algoritmo354 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] num = new int[15];

        // Trecho de entrada
        for (int L = 0; L < 15; L++) {
            System.out.print("\nDigite o " + (L + 1) + "º número: ");
            num[L] = sc.nextInt();
        }

        // Trecho de saída
        System.out.println("\nRELACAO DOS NUMEROS\n");
        for (int L = 0; L < 15; L++) {
            System.out.print((L + 1) + " - " + num[L]);
            if (num[L] % 2 == 0) {
                System.out.println(" é PAR");
            } else {
                System.out.println(" é IMPAR");
            }
        }

        sc.close();
    }
}