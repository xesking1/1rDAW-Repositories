package classesObjectes.EInstitut.alumnat;

import classesObjectes.EInstitut.Institut;
import classesObjectes.EInstitut.Persona;
import classesObjectes.EInstitut.alumnat.estructura.Curs;
import classesObjectes.EInstitut.alumnat.estructura.Grup;
import classesObjectes.EInstitut.organitzacio.Assignatura;
import classesObjectes.ExInstitut.alumnat.Avaluacio;
import classesObjectes.ExInstitut.alumnat.Examen;

import java.time.LocalDate;

public class Alumne extends Persona {
    int numAlumne;
    Curs curs;
    Grup grup;
    Assignatura assignatures;
    Examen examens;
    Avaluacio avaluacions;

    public Alumne(String nom, String dni, LocalDate dataNaixement, Institut institut, int numAlumne, Curs curs, Grup grup, Assignatura assignatures, Examen examens, Avaluacio avaluacions) {
        super(nom, dni, dataNaixement, institut);
        this.numAlumne = numAlumne;
        this.curs = curs;
        this.grup = grup;
        this.assignatures = assignatures;
        this.examens = examens;
        this.avaluacions = avaluacions;
    }

    public int getNumAlumne() {
        return numAlumne;
    }

    public void setNumAlumne(int numAlumne) {
        this.numAlumne = numAlumne;
    }

    public Curs getCurs() {
        return curs;
    }

    public void setCurs(Curs curs) {
        this.curs = curs;
    }

    public Grup getGrup() {
        return grup;
    }

    public void setGrup(Grup grup) {
        this.grup = grup;
    }

    public Assignatura getAssignatures() {
        return assignatures;
    }

    public void setAssignatures(Assignatura assignatures) {
        this.assignatures = assignatures;
    }

    public Examen getExamens() {
        return examens;
    }

    public void setExamens(Examen examens) {
        this.examens = examens;
    }

    public Avaluacio getAvaluacions() {
        return avaluacions;
    }

    public void setAvaluacions(Avaluacio avaluacions) {
        this.avaluacions = avaluacions;
    }
}
