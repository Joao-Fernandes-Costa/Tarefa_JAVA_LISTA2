import java.util.Scanner;

public class Algoritmo362 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] vet1 = new int[10];
        int[] vet2 = new int[20];
        int[] vetComuns = new int[10]; // Vetor para armazenar os elementos comuns
        int k = 0; // Contador de elementos comuns

        // Leitura do primeiro vetor
        System.out.println("--- Entrada de dados do vetor 1 (10 elementos) ---");
        for (int i = 0; i < 10; i++) {
            System.out.print("Entre com o " + (i + 1) + "º elemento: ");
            vet1[i] = scanner.nextInt();
        }

        // Leitura do segundo vetor
        System.out.println("\n--- Entrada de dados do vetor 2 (20 elementos) ---");
        for (int i = 0; i < 20; i++) {
            System.out.print("Entre com o " + (i + 1) + "º elemento: ");
            vet2[i] = scanner.nextInt();
        }

        // Procura por elementos comuns
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 20; j++) {
                if (vet1[i] == vet2[j]) {
                    // Verifica se o elemento já está no vetor de comuns
                    boolean jaExiste = false;
                    for (int l = 0; l < k; l++) {
                        if (vetComuns[l] == vet1[i]) {
                            jaExiste = true;
                            break;
                        }
                    }
                    // Adiciona o elemento se não for repetido
                    if (!jaExiste) {
                        vetComuns[k] = vet1[i];
                        k++;
                    }
                    break; // Sai do laço interno após encontrar a primeira ocorrência
                }
            }
        }
        
        // Impressão dos elementos comuns
        System.out.println("\n--- Elementos comuns ---");
        if (k > 0) {
            for (int i = 0; i < k; i++) {
                System.out.println(vetComuns[i]);
            }
        } else {
            System.out.println("Nao existem elementos comuns");
        }
        
        scanner.close();
    }
}