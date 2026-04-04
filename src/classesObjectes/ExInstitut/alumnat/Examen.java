package classesObjectes.ExInstitut.alumnat;

import classesObjectes.ExInstitut.alumnat.estructura.Grup;
import classesObjectes.ExInstitut.professorat.Professor;

import java.time.LocalDate;

public class Examen {
    float[] notesAlumnes;
    int numExamen;
    LocalDate data;
    Professor professor;
    Grup grup;

    public float[] getNotesAlumnes() {
        return notesAlumnes;
    }

    public void setNotesAlumnes(float[] notesAlumnes) {
        this.notesAlumnes = notesAlumnes;
    }

    public int getNumExamen() {
        return numExamen;
    }

    public void setNumExamen(int numExamen) {
        this.numExamen = numExamen;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public Grup getGrup() {
        return grup;
    }

    public void setGrup(Grup grup) {
        this.grup = grup;
    }
}
