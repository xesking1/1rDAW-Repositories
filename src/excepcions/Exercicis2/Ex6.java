package excepcions.Exercicis2;

public class Ex6 {
    void main() {
        try {
            int[] array = {1, 2, 3};
            System.out.println(array[10]);
        } catch (RuntimeException e) {
            System.out.println("Text descriptiu: " + e.getMessage());

            System.out.println("Nom excepció: " + e.toString());
        }
    }
}
