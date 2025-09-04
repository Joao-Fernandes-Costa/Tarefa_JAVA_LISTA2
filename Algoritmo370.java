import java.util.Scanner;

public class Algoritmo370 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numVoos = 0; // Reduzido para 2 voos
        

        System.out.print("Digite uma quantidade de voos: para cadastro:");
        numVoos = scanner.nextInt();
        scanner.nextLine();
        String[] vooNome = new String[numVoos];
        int[] vooLugares = new int[numVoos];
        System.out.println("--- Cadastro de Voos ---");
        for (int i = 0; i < numVoos; i++) {
            System.out.print("Digite a identificacao do " + (i + 1) + "º voo: ");
            vooNome[i] = scanner.nextLine();
            System.out.print("Digite a quantidade de lugares disponiveis: ");
            vooLugares[i] = scanner.nextInt();
            scanner.nextLine();
        }

        String idCliente;
        String vooDesejado;

        // Processamento de reservas
        System.out.println("\n--- Sistema de Reservas ---");
        do {
            System.out.print("Digite o numero da identidade do cliente (ou '0' para terminar): ");
            idCliente = scanner.nextLine();
            if (idCliente.equals("0")) {
                break;
            }

            System.out.print("Digite o numero do voo desejado: ");
            vooDesejado = scanner.nextLine();

            int indiceVoo = -1;
            for (int i = 0; i < numVoos; i++) {
                if (vooNome[i].equals(vooDesejado)) {
                    indiceVoo = i;
                    break;
                }
            }

            if (indiceVoo != -1) {
                if (vooLugares[indiceVoo] > 0) {
                    vooLugares[indiceVoo]--;
                    System.out.println("Reserva efetuada!");
                    System.out.println("Identidade: " + idCliente + ", Voo: " + vooDesejado);
                } else {
                    System.out.println("Nao existem mais lugares neste voo.");
                }
            } else {
                System.out.println("Nao existe este voo.");
            }
        } while (true);
        
        scanner.close();
    }
}