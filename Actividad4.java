import java.util.Scanner;

public class Actividad4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] matriz = new int[3][3];

        System.out.println("Ingresa los 9 números de la matriz 3x3:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matriz[i][j] = scanner.nextInt();
            }
        }

        int sumaPrincipal = 0;
        int sumaSecundaria = 0;

        for (int i = 0; i < 3; i++) {
            sumaPrincipal += matriz[i][i];
            sumaSecundaria += matriz[i][2 - i];
        }

        System.out.println("se suma diagonal principal: " + sumaPrincipal);
        System.out.println("se suma diagonal secundaria: " + sumaSecundaria);
        scanner.close();
    }
}

