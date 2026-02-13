import java.util.Scanner;

class questao_3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] matriz = new int[3][4];
        int numero;
        int contador = 0;
        boolean encontrado = false;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("Digite o valor para [" + i + "][" + j + "]: ");
                matriz[i][j] = scanner.nextInt();
            }
        }

        System.out.print("Digite o número a ser buscado: ");
        numero = scanner.nextInt();

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                if (matriz[i][j] == numero) {
                    System.out.println("Encontrado na posição: linha " + i + ", coluna " + j);
                    contador++;
                    encontrado = true;
                }
            }
        }

        if (!encontrado) {
            System.out.println("Elemento não encontrado");
        } else {
            System.out.println("Quantidade de vezes que aparece: " + contador);
        }
        scanner.close();
    }
}
