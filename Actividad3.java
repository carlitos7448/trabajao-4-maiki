import java.util.Scanner;

public class Actividad3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingresa un número entero positivo: ");
        int num = scanner.nextInt();

        String binario = "";
        int copia = num;

        if (num == 0) {
            binario = "0";
        } else {
            while (copia > 0) {
                int resto = copia % 2;
                binario = resto + binario;
                copia = copia / 2;
            }
        }

        System.out.println("El número en binario es: " + binario);
        scanner.close();
    }
}
