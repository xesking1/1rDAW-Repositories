package classesObjectes.EInstitut.professorat;

import classesObjectes.EInstitut.Institut;
import classesObjectes.EInstitut.Treballador;

import java.time.LocalDate;

public class Professor extends Treballador {
    public Professor(String nom, String dni, LocalDate dataNaixement, Institut institut, float salari, int salariPerHora, int horesSetmanals) {
        super(nom, dni, dataNaixement, institut, salari, salariPerHora, horesSetmanals);
    }
}
