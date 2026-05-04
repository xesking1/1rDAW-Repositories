package classesObjectes.ExComplets.Ex5;

class AvioExhibicio extends VehicleCompeticio implements RadioComunicable, Rescatable {
    public AvioExhibicio(String codi, double velocitat, String equip) {
        super(codi, velocitat, equip);
    }

    @Override
    public void realitzarTelemetria() {
        System.out.println("Avió " + codiTranspondedor + ": Enviant altitud actual.");
    }

    @Override
    public void rebreOrdreRadio() {
        System.out.println("Avió " + codiTranspondedor + ": Rebent ordres de navegació aèria.");
    }

    @Override
    public void activarProtocolRescat() {
        System.out.println("AVAREIA AÈRIA: Coordinant rescat fora de pista per a l'avió.");
    }
}
