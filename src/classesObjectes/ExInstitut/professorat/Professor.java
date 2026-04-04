package classesObjectes.ExInstitut.professorat;

import classesObjectes.ExInstitut.Institut;
import classesObjectes.ExInstitut.Treballador;

import java.time.LocalDate;

public class Professor extends Treballador {
    public Professor(String nom, String dni, LocalDate dataNaixement, Institut institut, float salari, int salariPerHora, int horesSetmanals) {
        super(nom, dni, dataNaixement, institut, salari, salariPerHora, horesSetmanals);
    }
}
