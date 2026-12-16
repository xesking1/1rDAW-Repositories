package excepcions.Exercicis1;

public class Ex4 {
    void main() {
        int valor = testRecursos();
        System.out.println("Valor retornat pel mètode: " + valor);
    }

    int testRecursos() {
        try {
            System.out.println("Intentant llegir dades...");
            int resultado = 100 / 2;
            return resultado;
        }
        catch (Exception e) {
            System.out.println("Error detectat.");
            return -1;
        }
        finally {
            System.out.println("Tancant recursos...");
        }
    }
}
