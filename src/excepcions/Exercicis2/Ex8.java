package excepcions.Exercicis2;

public class Ex8 {
    void main() {
        System.out.println("Resultat del mètode: " + provaReturn());
    }

    // Primer s'executa el finally, com es dona a entendre a l'enunciat

    int provaReturn() {
        try {
            int resultat = 10 / 0;
            return 1;
        } catch (ArithmeticException e) {
            return 2;
        } finally {
            System.out.println("Executant el bloc finally...");
        }
    }
}
