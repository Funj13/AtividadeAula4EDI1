import java.util.Scanner;

public class algoritmo356 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] nomes = new String[15];
        double[] pr1 = new double[15];
        double[] pr2 = new double[15];
        int[] media = new int[15];
        String[] sit = new String[15];

        // Trecho de entrada
        for (int L = 0; L < 15; L++) {
            // Leitura do nome com até 30 caracteres
            while (true) {
                System.out.print("\n\nDigite " + (L + 1) + "º nome: ");
                nomes[L] = sc.nextLine();
                if (nomes[L].length() <= 30) {
                    break;
                } else {
                    System.out.println("\nNomes com até 30 caracteres!");
                }
            }
            // Completa o nome com espaços até 30 caracteres para tabulação
            while (nomes[L].length() < 30) {
                nomes[L] += " ";
            }

            System.out.print("Digite 1ª nota: ");
            pr1[L] = sc.nextDouble();

            System.out.print("Digite 2ª nota: ");
            pr2[L] = sc.nextDouble();

            // Calcula média arredondada
            media[L] = (int) Math.round((pr1[L] + pr2[L]) / 2.0);

            // Situação
            if (media[L] >= 5) {
                sit[L] = "AP";
            } else {
                sit[L] = "RP";
            }
            sc.nextLine(); // Limpa o buffer
        }

        // Trecho de saída
        System.out.println("\n\n\n\t\t\t\tRELACAO FINAL\n");
        System.out.println("NOME\t\t\t\tPR1\tPR2\tMEDIA\tSIT");
        for (int L = 0; L < 15; L++) {
            System.out.printf("%2d- %s\t%.1f\t%.1f\t%d\t%s\n", (L + 1), nomes[L], pr1[L], pr2[L], media[L], sit[L]);
        }
    }
}