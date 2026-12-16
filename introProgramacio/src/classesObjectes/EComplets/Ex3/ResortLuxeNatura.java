package classesObjectes.ExComplets.Ex3;

import java.util.ArrayList;
import java.util.List;

class ResortLuxeNatura {
    private List<Instalacio> totesLesInstalacions;

    public ResortLuxeNatura() {
        this.totesLesInstalacions = new ArrayList<>();
    }

    public void afegirInstalacio(Instalacio i) {
        totesLesInstalacions.add(i);
    }

    public void executarMantenimentMatinal() {
        System.out.println("=== INICIANT JORNADA A LUXENATURA ===");
        for (Instalacio i : totesLesInstalacions) {
            i.generarInformeEstat();

            if (i instanceof Desinfectable) {
                ((Desinfectable) i).protocolDesinfeccio();
            }

            if (i instanceof EcoFriendly) {
                ((EcoFriendly) i).optimitzarConsum();
            }
            System.out.println("-----------------------------------");
        }
    }

    public void simulacreEmergencia() {
        System.out.println("\n!!! SIMULACRE DE SEGURETAT !!!");
        for (Instalacio i : totesLesInstalacions) {
            if (i instanceof SeguretatExtrema) {
                ((SeguretatExtrema) i).activarParadaEmergencia();
            }
        }
    }
}
