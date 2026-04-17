package classesObjectes.ExComplets.Ex1;

import classesObjectes.ExComplets.Ex1.Interficies.ConductorVehicle;
import classesObjectes.ExComplets.Ex1.Interficies.PrimersAuxilis;

import java.util.ArrayList;
import java.util.List;

public class CentralEmergencies {
    private List<Efectiu> llistaEfectius = new ArrayList<>();

    public void afegirEfectiu(Efectiu e) {
        llistaEfectius.add(e);
    }

    public List<PrimersAuxilis> filtrarEfectiusRCP() {
        List<PrimersAuxilis> aptes = new ArrayList<>();
        for (Efectiu e : llistaEfectius) {
            if (e instanceof PrimersAuxilis) {
                aptes.add((PrimersAuxilis) e);
            }
        }
        return aptes;
    }

    public void gestionarSimulacre() {
        for (Efectiu e : llistaEfectius) {
            e.respondreAvis();
            if (e instanceof ConductorVehicle) {
                ((ConductorVehicle) e).activarSirena();
            }
        }
    }
}