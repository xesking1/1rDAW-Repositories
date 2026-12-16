package classesObjectes.ExComplets.Ex6;

import java.util.ArrayList;
import java.util.List;

class SistemaSeguiment {
    private List<EnsMonitoritzat> elements;

    public SistemaSeguiment() {
        this.elements = new ArrayList<>();
    }

    public void registrarEns(EnsMonitoritzat e) {
        elements.add(e);
    }

    public void llistarElementsVolant() {
        System.out.println("--- Elements en vol ---");
        for (EnsMonitoritzat e : elements) {
            if (e instanceof Volador) {
                Volador v = (Volador) e;
                System.out.println("ID: " + e.idXip + " | Alçada: " + v.getAltitud() + " metres");
            }
        }
    }
}
