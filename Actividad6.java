import java.util.Scanner;

public class Actividad6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingresa un número entero positivo: ");
        int num = scanner.nextInt();

        int suma = 0;
        for (int i = 1; i < num; i++) {
            if (num % i == 0) {
                suma += i;
            }
        }

        if (suma == num) {
            System.out.println(num + " si es un número perfecto god");
        } else {
            System.out.println(num + " no es un número perfecto bad");
        }

        scanner.close();
    }
}

