public class Actividad9 {
    public static void main(String[] args) {
        char[] opciones = {'a','b','c','d','e','f','g','h','i','j',
                           '0','1','2','3','4','5','6','7','8','9',
                           '!','@','#','$','%','&','*'};

        String password = "";

        for (int i = 0; i < 8; i++) {
            int pos = (int)(Math.random() * opciones.length);
            password = password + opciones[pos];
        }

        System.out.println("Contraseña generada: " + password);
    }
}

