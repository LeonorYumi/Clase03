import java.util.Scanner;

public class Ejercicio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String usuario = "Juan";
        String contraseña = "1234";
        String user, pass;

        while (true) {
            System.out.printf("Ingrese usuario: ");
            user = scanner.nextLine();
            System.out.printf("Ingrese contraseña: ");
            pass = scanner.nextLine();

            if (usuario.equals(user) && contraseña.equals(pass)) {
                System.out.println("Ingreso exitoso.");
                break;
            } else {
                System.out.println("Usuario o contraseña incorrectos.");
            }
        }
    }
}
