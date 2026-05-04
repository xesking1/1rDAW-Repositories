package classesObjectes.ExComplets.Ex2;

abstract class Atraccio extends Instalacio implements classesObjectes.EComplets.Ex2.Evacuable, classesObjectes.EComplets.Ex2.Visitable {
    public Atraccio(String nom, String gps, double cost) {
        super(nom, gps, cost);
    }

    @Override
    public void protocolEvacuacio() {
        System.out.println("Aturant atraccio " + nom + " i baixant passatgers.");
    }

    @Override
    public void vendreEntrada() {
        System.out.println("Tiquet d'atraccio venut.");
    }
}
