package excepcions.Exercicis2;

public class Ex10 {
    void main() {
        try {
            validarContrasenya("1234");
        } catch (ExcepcioContrasenyaInvalida e) {
            System.out.println(e.toString());
        }
    }

    void validarContrasenya(String pass) throws ExcepcioContrasenyaInvalida {
        if (pass.length() < 8) {
            throw new ExcepcioContrasenyaInvalida();
        }
    }
}
