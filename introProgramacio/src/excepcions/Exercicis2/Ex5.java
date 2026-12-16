package excepcions.Exercicis2;

import java.util.Scanner;

public class Ex5 {
    void main() {
        Scanner sc = new Scanner(System.in);
        double saldo = 50;

        System.out.println("Quant vols retirar? ");
        double retirar = sc.nextDouble();

        try {
            if (retirar > saldo) {
                throw new ExcepcioSaldoInsuficient();
            }

            saldo -= retirar;
            System.out.println("Operació realitzada amb èxit. Nou saldo: " + saldo + "€");

        } catch (ExcepcioSaldoInsuficient e) {
            System.out.println(e.toString());
        }
    }
}

