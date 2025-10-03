import java.util.Scanner;
public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a, b;
        System.out.print("Ingrese un numero: ");
        a = scanner.nextInt();
        System.out.print("Ingrese un segundo numero: ");
        b = scanner.nextInt();
        System.out.println("¿Los datos son iguales?");
        System.out.println(a == b ? "SI" : "NO");
    }
}

// system.out.println(a.equals(b)); FUNCIONA SOLO PARA STRING
// para enteros se utiliza ==