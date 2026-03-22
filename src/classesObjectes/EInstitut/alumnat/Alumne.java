package classesObjectes.EInstitut.alumnat;

import classesObjectes.EInstitut.Persona;
import classesObjectes.EInstitut.alumnat.estructura.Curs;
import classesObjectes.EInstitut.alumnat.estructura.Grup;

public class Alumne extends Persona {
    Curs curs;
    Grup grup;
    float[] notesAvaluacio;

    public Alumne(Curs curs, Grup grup, float[] notesAvaluacio) {
        this.curs = curs;
        this.grup = grup;
        this.notesAvaluacio = notesAvaluacio;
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

    public float[] getNotesAvaluacio() {
        return notesAvaluacio;
    }

    public void setNotesAvaluacio(float[] notesAvaluacio) {
        this.notesAvaluacio = notesAvaluacio;
    }
}
