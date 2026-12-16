package metodes;
import java.util.Scanner;

public class calculadoraHumana {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introdueix un nombre: ");
        int a = sc.nextInt();
        System.out.println("Introdueix un altre: ");
        int b = sc.nextInt();
        imprimirSuma(a, b);
    }

    static void imprimirSuma(int a, int b) {
        int suma = a + b;
        System.out.println("La suma de " + a + " i " + b + " és " + suma);
    }
}
