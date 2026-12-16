package excepcions.Exercicis1;

public class Ex3 {
    void main() {
        try {
            operacioPerillosa();
        }
        catch (ArithmeticException e) {
            System.out.println("El mètode main ha gestionat l'error de l'altre mètode.");
        }
    }

    void operacioPerillosa() throws ArithmeticException {
        System.out.println("Executant operació perillosa...");
        int error = 10 / 0;
    }
}
