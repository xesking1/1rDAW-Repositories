package classesObjectes.EComplets.Ex2;

class Espectacle extends classesObjectes.ExComplets.Ex2.Instalacio implements classesObjectes.EComplets.Ex2.Evacuable, classesObjectes.EComplets.Ex2.Visitable {
    public Espectacle(String nom, String gps, double cost) {
        super(nom, gps, cost);
    }

    @Override
    public void realitzarManteniment() {
        System.out.println("Revisant so i llums de l'espectacle " + nom);
    }

    @Override
    public void protocolEvacuacio() {
        System.out.println("Evacuant teatre de " + nom + " per les sortides d'emergència.");
    }

    @Override
    public void vendreEntrada() {
        System.out.println("Entrada venuda per a l'espectacle.");
    }
}
