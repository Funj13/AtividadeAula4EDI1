import java.util.Scanner;

public class algoritmo348 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] nomes = new String[5];
        double[] pr1 = new double[5];
        double[] pr2 = new double[5];
        double[] media = new double[5];

        // Trecho de entrada
        for (int L = 0; L < 5; L++) {
            System.out.print("\nDigite o " + (L + 1) + "º nome: ");
            nomes[L] = sc.nextLine();

            System.out.print("Digite 1ª nota: ");
            pr1[L] = sc.nextDouble();

            System.out.print("Digite 2ª nota: ");
            pr2[L] = sc.nextDouble();

            media[L] = (pr1[L] + pr2[L]) / 2;
            sc.nextLine(); // Limpa o buffer
        }

        // Trecho de saída
        System.out.println("\n\n\n\t\t\t\tRELACAO FINAL\n");
        for (int L = 0; L < 5; L++) {
            System.out.println((L + 1) + " - " + nomes[L]);
            System.out.println(pr1[L] + "\t" + pr2[L] + "\t" + media[L]);
        }
    }
}
