import java.util.Scanner;

public class Algoritmo354 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] num = new int[15];

        // Trecho de entrada de 15 elementos
        System.out.println("--- Digite 15 numeros inteiros ---");
        for (int i = 0; i < 15; i++) {
            System.out.print("Digite o " + (i + 1) + "º numero: ");
            num[i] = scanner.nextInt();
        }

        // Trecho de saída
        System.out.println("\n--- RELACAO DOS NUMEROS ---");
        for (int i = 0; i < 15; i++) {
            System.out.print((i + 1) + "º - " + num[i]);
            if (num[i] % 2 == 0) {
                System.out.println(" e' PAR");
            } else {
                System.out.println(" e' IMPAR");
            }
        }
        
        scanner.close();
    }
}