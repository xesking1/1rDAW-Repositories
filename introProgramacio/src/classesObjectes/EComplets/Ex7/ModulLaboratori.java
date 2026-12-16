package classesObjectes.ExComplets.Ex7;

class ModulLaboratori extends ComponentEstacio implements SistemaIntelligent {
    public ModulLaboratori(String codi, double massa) {
        super(codi, massa, 100.0); // El mòdul consumeix oxigen per la pressió
    }

    @Override
    public void verificarIntegritat() {
        System.out.println("Mòdul " + codiSerie + ": Verificant pressió de l'aire.");
    }

    @Override
    public void executarAutodiagnostic() {
        System.out.println("Mòdul " + codiSerie + ": Executant escaneig de segellat hermètic.");
    }
}
