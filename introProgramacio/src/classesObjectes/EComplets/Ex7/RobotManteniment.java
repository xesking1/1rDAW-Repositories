package classesObjectes.ExComplets.Ex7;

class RobotManteniment extends ComponentEstacio implements SistemaIntelligent, Reparador, Mobil {
    public RobotManteniment(String codi, double massa) {
        super(codi, massa, 0.0); // El robot no respira
    }

    @Override
    public void verificarIntegritat() {
        System.out.println("Robot " + codiSerie + ": Verificant circuits i bateria.");
    }

    @Override
    public void executarAutodiagnostic() {
        System.out.println("Robot " + codiSerie + ": Calibrant braços articulats.");
    }

    @Override
    public void repararAvaria() {
        System.out.println("Robot " + codiSerie + ": Reparant mitjançant soldadura làser.");
    }

    @Override
    public void moureACapsulaEmergencia() {
        System.out.println("Robot " + codiSerie + ": Rodant cap a la badia d'escapament.");
    }
}
