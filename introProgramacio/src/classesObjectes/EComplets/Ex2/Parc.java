package classesObjectes.ExComplets.Ex2;

import java.util.ArrayList;
import java.util.List;

class Parc {
    private List<Instalacio> instalacions;

    public Parc() {
        this.instalacions = new ArrayList<>();
    }

    public void afegirInstalacio(Instalacio i) {
        instalacions.add(i);
    }

    public void llistarEvacuablesPerTempesta() {
        System.out.println("--- ACTIVANT PROTOCOL D'EVACUACIÓ PER TEMPESTA ---");
        for (Instalacio i : instalacions) {
            // Comprovem si la instal·lació implementa la interfície Evacuable
            if (i instanceof Evacuable) {
                System.out.print("ALERTA: " + i.nom + " -> ");
                ((Evacuable) i).protocolEvacuacio();
            }
        }
    }
}