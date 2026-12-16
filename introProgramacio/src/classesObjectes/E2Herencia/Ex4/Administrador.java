package classesObjectes.E2Herencia.Ex4;

public class Administrador extends Usuari {
    private int nivellPrivilegi;

    public Administrador(String userame, String email, int nivellPrivilegi) {
        super(userame, email);
        this.nivellPrivilegi = nivellPrivilegi;
    }
}
