package excepcions.Exercicis1;

public class Ex2 {
    void main() {
        int[] array = {1, 2, 3, 4, 5};
        int divisor = 0;

        try {
            int valor = array[10];

            int divisio = valor / divisor;

        } catch (ArrayIndexOutOfBoundsException | ArithmeticException e) {
            System.out.println("S'ha capturat un error específic: " + e.getClass().getSimpleName());
            System.out.println("Missatge de l'error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("S'ha produït un error genèric no controlat: " + e.getMessage());
        }


    }
}

