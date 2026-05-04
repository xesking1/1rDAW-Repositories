package excepcions.Exercicis2;

class ExcepcioContrasenyaInvalida extends Exception {
    @Override
    public String toString() {
        return "La contrasenya ha de tenir almenys 8 caràcters!";
    }
}
