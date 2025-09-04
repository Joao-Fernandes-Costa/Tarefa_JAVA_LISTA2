import java.util.Scanner;

public class Algoritmo346 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int op;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Imprime o comprimento da frase");
            System.out.println("2 - Imprime os dois primeiros e os dois ultimos caracteres");
            System.out.println("3 - Imprime a frase espelhada");
            System.out.println("4 - Termina o algoritmo");
            System.out.print("OPCAO: ");
            op = scanner.nextInt();
            scanner.nextLine(); // Consome a quebra de linha

            switch (op) {
                case 1:
                    imprimirComprimento(scanner);
                    break;
                case 2:
                    imprimirCaracteres(scanner);
                    break;
                case 3:
                    imprimirFraseEspelhada(scanner);
                    break;
                case 4:
                    System.out.println("Fim do algoritmo");
                    break;
                default:
                    System.out.println("Opcao nao disponivel");
            }
        } while (op != 4);

        scanner.close();
    }

    public static void imprimirComprimento(Scanner scanner) {
        System.out.print("Digite uma frase: ");
        String frase = scanner.nextLine();
        System.out.println("Numero de caracteres da frase: " + frase.length());
    }

    public static void imprimirCaracteres(Scanner scanner) {
        System.out.print("Digite uma frase: ");
        String frase = scanner.nextLine();
        if (frase.length() >= 4) {
            String primeiros = frase.substring(0, 2);
            String ultimos = frase.substring(frase.length() - 2);
            System.out.println("Os dois primeiros caracteres: " + primeiros);
            System.out.println("Os dois ultimos caracteres: " + ultimos);
        } else {
            System.out.println("Frase muito curta para esta opcao.");
        }
    }

    public static void imprimirFraseEspelhada(Scanner scanner) {
        System.out.print("Digite uma frase: ");
        String frase = scanner.nextLine();
        for (int i = frase.length() - 1; i >= 0; i--) {
            System.out.print(frase.charAt(i));
        }
        System.out.println();
    }
}