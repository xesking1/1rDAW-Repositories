package classesObjectes.ExComplets.Ex4;

import java.util.ArrayList;
import java.util.List;


class AdminMuseu {
    private List<Actiu> actius;

    public AdminMuseu() {
        this.actius = new ArrayList<>();
    }

    public void afegirActiu(Actiu a) {
        actius.add(a);
    }

    public void llistarActiusRiscTemperatura() {
        System.out.println("--- ACTIUS AMB CONTROL DE TEMPERATURA CRÍTIC ---");
        for (Actiu a : actius) {
            if (a instanceof Termoregulable) {
                System.out.println("Verificant: " + a.titol);
                ((Termoregulable) a).regularTermostat();
            }
        }
    }
}
