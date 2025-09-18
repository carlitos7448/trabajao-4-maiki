import java.util.Scanner;

public class Actividad7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Presiona Enter para iniciar .imprime todas las horas.");
        scanner.nextLine(); 

        for (int h = 0; h < 24; h++) {
            for (int m = 0; m < 60; m++) {
                for (int s = 0; s < 60; s++) {
                    System.out.printf("%02d:%02d:%02d%n", h, m, s);
                }
            }
        }

        scanner.close();
    }
}
