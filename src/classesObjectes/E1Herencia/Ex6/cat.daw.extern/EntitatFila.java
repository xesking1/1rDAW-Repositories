package classesObjectes.E1Herencia.Ex6.cat.daw.extern;

import classesObjectes.E1Herencia.Ex6.cat.daw.core.Entitat;

public class EntitatFila extends Entitat {
    public void metode() {
        this.nomEntitat = "Entitat 1";
        // this.codiSecret = 0123;
        /*
        No deixa accedir al codi secret encara que hereti d'Entitat
        ja que l'atribut és privat, i com es va explicar a un exercici
        anterior, el fet de poder accedir-hi des d'una subclasse a un
        atribut privat, es rompria el sentit del modificador private.
        En canvi, el modificador protected sí que dona llibertat d'accés
        a classes d'un mateix paquet o a subclasses, encara que estiguin
        a paquets diferents
        */
    }
}
