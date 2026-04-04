package classesObjectes.ExInstitut.professorat;

import classesObjectes.ExInstitut.Institut;
import classesObjectes.ExInstitut.PlusSalari;

import java.time.LocalDate;

public class Tutor extends Professor implements PlusSalari {
    public Tutor(String nom, String dni, LocalDate dataNaixement, Institut institut, float salari, int salariPerHora, int horesSetmanals) {
        super(nom, dni, dataNaixement, institut, salari, salariPerHora, horesSetmanals);
    }

    @Override
    public float calcularSalari() {
        return super.calcularSalari() + PLUS_TUTORIA;
    }
}
