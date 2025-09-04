import java.util.Scanner;

public class Algoritmo356 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] nomes = new String[15];
        double[] pr1 = new double[15];
        double[] pr2 = new double[15];
        double[] media = new double[15];
        String[] situacao = new String[15];

        // Trecho de entrada de 15 alunos
        System.out.println("--- Cadastro de 15 alunos ---");
        for (int i = 0; i < 15; i++) {
            System.out.println("\nAluno " + (i + 1) + ":");
            System.out.print("Digite o nome: ");
            nomes[i] = scanner.nextLine();
            System.out.print("Digite a 1a nota: ");
            pr1[i] = scanner.nextDouble();
            System.out.print("Digite a 2a nota: ");
            pr2[i] = scanner.nextDouble();
            scanner.nextLine(); // Consome a quebra de linha

            // Calcula a media e determina a situação
            media[i] = (pr1[i] + pr2[i]) / 2;
            if (media[i] >= 5.0) {
                situacao[i] = "AP";
            } else {
                situacao[i] = "RP";
            }
        }

        // Trecho de saída
        System.out.println("\n--- RELACAO FINAL ---");
        System.out.println("NOME\t\tNOTA1\tNOTA2\tMEDIA\tSITUACAO");
        for (int i = 0; i < 15; i++) {
            System.out.printf("%s\t\t%.2f\t%.2f\t%.2f\t%s\n", nomes[i], pr1[i], pr2[i], media[i], situacao[i]);
        }
        
        scanner.close();
    }
}