package classesObjectes.ExComplets.Ex7;

abstract class Astronauta extends ComponentEstacio implements Mobil, DependentOxigen {
    public Astronauta(String codi, double massa) {
        super(codi, massa, 20.0);
    }

    @Override
    public void verificarIntegritat() {
        System.out.println("Astronauta " + codiSerie + ": Verificant pols i oxigen del vestit.");
    }

    @Override
    public void moureACapsulaEmergencia() {
        System.out.println("Astronauta " + codiSerie + ": Corrent cap a la càpsula.");
    }

    @Override
    public void notificarConsumCritic() {
        System.out.println("Astronauta " + codiSerie + ": ALERTA! Reserva d'oxigen sota el 10%.");
    }
}
