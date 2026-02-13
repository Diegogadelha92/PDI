import java.util.Scanner;

class questao_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] matriz = new int[5][5];
        int somaPrincipal = 0;
        int somaSecundaria = 0;

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("Digite o valor para [" + i + "][" + j + "]: ");
                matriz[i][j] = scanner.nextInt();
            }
        }

        for (int i = 0; i < 5; i++) {
            somaPrincipal += matriz[i][i];
            somaSecundaria += matriz[i][4 - i];
        }

        System.out.print("Diagonal principal: ");
        for (int i = 0; i < 5; i++) {
            System.out.print(matriz[i][i] + " ");
        }
        System.out.println("\nSoma da diagonal principal: " + somaPrincipal);

        System.out.print("Diagonal secundária: ");
        for (int i = 0; i < 5; i++) {
            System.out.print(matriz[i][4 - i] + " ");
        }
        System.out.println("\nSoma da diagonal secundária: " + somaSecundaria);

        if (somaPrincipal > somaSecundaria) {
            System.out.println("A diagonal principal tem maior soma.");
        } else if (somaSecundaria > somaPrincipal) {
            System.out.println("A diagonal secundária tem maior soma.");
        } else {
            System.out.println("As duas diagonais têm a mesma soma.");
        }

        scanner.close();
    }
}
