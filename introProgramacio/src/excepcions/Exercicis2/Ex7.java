package excepcions.Exercicis2;

public class Ex7 {
    void main() {
        try {
            llegirArxiuConfiguracio();
        } catch (Exception e) {
            System.out.println("Error capturat: " + e.getMessage());
        }
    }

    void llegirArxiuConfiguracio() throws Exception {
        throw new Exception("Error a l'hora de llegir l'arxiu.");
    }
}
