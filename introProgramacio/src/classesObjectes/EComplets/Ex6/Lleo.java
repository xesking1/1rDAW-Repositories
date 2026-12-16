package classesObjectes.ExComplets.Ex6;

class Lleo extends Animal implements Recarregable {
    public Lleo(String id, double x, double y, int edat, double pes) {
        super(id, x, y, edat, pes, "Carnívor");
    }

    @Override
    public void emetreSenyal() {
        System.out.println("Rugit: ROAARRR");
    }

    @Override
    public void alimentar() {
        System.out.println("El lleó està menjant preses per recuperar energia.");
    }
}
