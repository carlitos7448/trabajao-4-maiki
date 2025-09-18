import java.util.Scanner;

public class Actividad2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingresa un número: ");
        int num = scanner.nextInt();

        int contador = 0;
        int copia = num;

        if (num == 0) {
            contador = 1; 
        } else {
            while (copia != 0) {
                copia = copia / 10;
                contador++;
            }
        }

        System.out.println("El número tiene " + contador + " dígitos.");
        scanner.close();
    }
}
