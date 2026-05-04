package classesObjectes.ExComplets.Ex5;

class CotxeF1 extends VehicleCompeticio implements Recarregable, RadioComunicable {
    public CotxeF1(String codi, double velocitat, String equip) {
        super(codi, velocitat, equip);
    }

    @Override
    public void realitzarTelemetria() {
        System.out.println("Cotxe F1 " + codiTranspondedor + ": Enviant pressió de pneumàtics.");
    }

    @Override
    public void recarregarBateries() {
        System.out.println("Recarregant sistema híbrid ERS del F1.");
    }

    @Override
    public void rebreOrdreRadio() {
        System.out.println("F1 " + codiTranspondedor + ": Rebent instrucció de boxs.");
    }
}
