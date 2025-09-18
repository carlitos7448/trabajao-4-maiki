import java.util.Scanner;

public class Actividad8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Escribe una frase:");
        String frase = scanner.nextLine();

        int letras = 0;
        int espacios = 0;

        for (int i = 0; i < frase.length(); i++) {
            char c = frase.charAt(i);
            if (c == ' ') {
                espacios++;
            } else {
                letras++;
            }
        }

        int palabras = espacios + 1;

        System.out.println("Palabras: " + palabras);
        System.out.println("Letras: " + letras);
        System.out.println("Espacios: " + espacios);

         scanner.close();
    }
}

