import java.util.Scanner;

public class Actividad10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingresa un número:");
        int num = scanner.nextInt();
        int original = num;
        int invertido = 0;

        while (num > 0) {
            int digito = num % 10;
            invertido = invertido * 10 + digito;
            num = num / 10;
        }

        if (original == invertido) {
            System.out.println("El número SI es capicúa");
        } else {
            System.out.println("El número NO es capicúa");
        }

         scanner.close();
    }
}
