package classesObjectes.ExComplets.Ex8;

// --- BRANCA VEHICLES DE TERRA ---
class Remolcador extends UnitatAeroportuaria implements ControlablePerTorre, CarregaPesada {
    public Remolcador(String id, int prio, String ubi) {
        super(id, prio, ubi);
    }

    @Override
    public void actualitzarEstat() {
        System.out.println("Remolcador " + idRadio + ": Operant en zona de maniobres.");
    }

    @Override
    public void rebreAutoritzacioTorre() {
        System.out.println(idRadio + ": Torre, el remolcador demana permís per creuar pista.");
    }

    @Override
    public void calcularEsforçMotor() {
        System.out.println("Remolcador " + idRadio + ": Calculant torque per arrossegar l'aeronau.");
    }
}
