package classesObjectes.ExInstitut.alumnat;

import classesObjectes.ExInstitut.professorat.Tutor;

public class Avaluacio {
    Alumne alumne;
    Tutor tutor;
    Examen[] examens;
    float notaMitja;

    public float calcularNotaMitja() {
        float notaMitja = 0;
        for (Examen e : examens) {
            notaMitja += e.getNotesAlumnes()[alumne.getNumAlumne()];
        }
        return notaMitja;
    }

    public Alumne getAlumne() {
        return alumne;
    }

    public void setAlumne(Alumne alumne) {
        this.alumne = alumne;
    }

    public Tutor getTutor() {
        return tutor;
    }

    public void setTutor(Tutor tutor) {
        this.tutor = tutor;
    }

    public Examen[] getExamens() {
        return examens;
    }

    public void setExamens(Examen[] examens) {
        this.examens = examens;
    }

    public float getNotaMitja() {
        return notaMitja;
    }
}
