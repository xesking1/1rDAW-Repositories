package classesObjectes.ExComplets.Ex5;

class MotoSeguretat extends VehicleSuport implements Recarregable, Rescatable {
    public MotoSeguretat(String codi, double velocitat, String equip) {
        super(codi, velocitat, equip);
    }

    @Override
    public void realitzarTelemetria() {
        System.out.println("Moto Seguretat " + codiTranspondedor + ": Enviant posició GPS.");
    }

    @Override
    public void recarregarBateries() {
        System.out.println("Moto elèctrica connectada al punt de càrrega.");
    }

    @Override
    public void activarProtocolRescat() {
        System.out.println("EMERGÈNCIA PISTA: Moto de seguretat activant protocol amb l'hospital.");
    }
}
