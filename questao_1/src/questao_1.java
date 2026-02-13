import java.util.Scanner;

public class questao_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] matriz = new int[4][4];
        int[] somaLinha = new int[4];
        int[] somaColuna = new int[4];
        int somaTotal = 0;

        for (int i = 0; i < 4; i++) {
            somaLinha[i] = 0;

            for (int j = 0; j < 4; j++) {
                System.out.print("Digite o valor para [" + i + "][" + j + "]: ");
                matriz[i][j] = scanner.nextInt();

                somaLinha[i] += matriz[i][j];
                somaColuna[j] += matriz[i][j];
                somaTotal += matriz[i][j];
            }
        }

        for (int i = 0; i < 4; i++) {
            System.out.println("Soma da linha " + i + ": " + somaLinha[i]);
        }

        for (int j = 0; j < 4; j++) {
            System.out.println("Soma da coluna " + j + ": " + somaColuna[j]);
        }

        System.out.println("Soma total dos elementos: " + somaTotal);

        scanner.close();
    }
}
