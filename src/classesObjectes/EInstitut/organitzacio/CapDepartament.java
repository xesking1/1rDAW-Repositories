package classesObjectes.EInstitut.organitzacio;

import classesObjectes.EInstitut.Institut;
import classesObjectes.EInstitut.PlusSalari;
import classesObjectes.EInstitut.Treballador;

import java.time.LocalDate;

public class CapDepartament extends Treballador implements PlusSalari {
    Departament departament;

    public CapDepartament(String nom, String dni, LocalDate dataNaixement, Institut institut, float salari, int salariPerHora, int horesSetmanals, Departament departament) {
        super(nom, dni, dataNaixement, institut, salari, salariPerHora, horesSetmanals);
        this.departament = departament;
    }

    @Override
    public float calcularSalari() {
        return super.calcularSalari() + PLUS_CAP_DEPARTAMENT;
    }
}
