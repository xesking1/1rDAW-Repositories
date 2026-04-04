package classesObjectes.ExInstitut.direccio;

import classesObjectes.ExInstitut.Institut;
import classesObjectes.ExInstitut.PlusSalari;
import classesObjectes.ExInstitut.Treballador;

import java.time.LocalDate;

public class CapEstudis extends Treballador implements PlusSalari {
    public CapEstudis(String nom, String dni, LocalDate dataNaixement, Institut institut, float salari, int salariPerHora, int horesSetmanals) {
        super(nom, dni, dataNaixement, institut, salari, salariPerHora, horesSetmanals);
    }

    @Override
    public float calcularSalari() {
        return super.calcularSalari() + PLUS_CAP_ESTUDIS;
    }
}
