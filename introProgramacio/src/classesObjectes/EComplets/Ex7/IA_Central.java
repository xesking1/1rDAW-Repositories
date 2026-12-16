package classesObjectes.ExComplets.Ex7;

import java.util.ArrayList;
import java.util.List;

class IA_Central {
    private List<ComponentEstacio> inventari;

    public IA_Central() {
        this.inventari = new ArrayList<>();
    }

    public void registrarComponent(ComponentEstacio c) {
        inventari.add(c);
    }

    public void gestionarAvariaMecanica() {
        System.out.println("=== PROTOCOL D'AVARIA DETECTAT: BUSCANT REPARADORS ===");
        for (ComponentEstacio c : inventari) {
            if (c instanceof Reparador) {
                System.out.println("Enviat avís a ID: " + c.codiSerie);
                ((Reparador) c).repararAvaria();
            }
        }
    }

    public void protocolDescompressio() {
        System.out.println("\n=== DESCOMPRESSIÓ! MOVIMENT D'ELEMENTS MÒBILS ===");
        for (ComponentEstacio c : inventari) {
            if (c instanceof Mobil) {
                ((Mobil) c).moureACapsulaEmergencia();
            }
        }
    }
}
