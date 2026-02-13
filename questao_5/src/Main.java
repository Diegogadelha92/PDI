import java.util.Scanner;

class questao_5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] matriz = new int[4][4];
        int[] P = new int[16];
        int[] I = new int[16];
        int contador_par = 0;
        int contador_impar = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("Digite o valor para [" + i + "][" + j + "]: ");
                matriz[i][j] = scanner.nextInt();

                if (matriz[i][j] % 2 == 0) {
                    P[contador_par] = matriz[i][j];
                    contador_par++;
                } else {
                    I[contador_impar] = matriz[i][j];
                    contador_impar++;
                }
            }
        }

        System.out.println("\nElementos pares:");
        for (int k = 0; k < contador_par; k++) {
            System.out.print(P[k] + " ");
        }
        System.out.println("\nQuantidade de pares: " + contador_par);

        System.out.println("\nElementos ímpares:");
        for (int k = 0; k < contador_impar; k++) {
            System.out.print(I[k] + " ");
        }
        System.out.println("\nQuantidade de ímpares: " + contador_impar);

        scanner.close();
    }
}
