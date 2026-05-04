package classesObjectes.ExComplets.Ex3;

class Spa extends EspaiDescans implements Desinfectable {
    public Spa(String nom, String codi, double sup) {
        super(nom, codi, sup);
    }

    @Override
    public void generarInformeEstat() {
        System.out.println("Informe Spa: Verificant temperatura de les saunes i estat de les tovalloles.");
    }

    @Override
    public void protocolDesinfeccio() {
        System.out.println("Desinfecció profunda de zones humides i vestidors.");
    }
}
