package classesObjectes.EInstitut;

import java.time.LocalDate;

public abstract class Treballador extends Persona {
    protected float salari;

    public Treballador(String nom, String dni, LocalDate dataNaixement, float salari) {
        super(nom, dni, dataNaixement);
        this.salari = salari;
    }

    public abstract void calcularSalari();
}
