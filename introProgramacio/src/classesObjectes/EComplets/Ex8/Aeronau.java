package classesObjectes.ExComplets.Ex8;

abstract class Aeronau extends UnitatAeroportuaria implements ControlablePerTorre, Combustible {
    public Aeronau(String id, int prio, String ubi) {
        super(id, prio, ubi);
    }

    @Override
    public void rebreAutoritzacioTorre() {
        System.out.println(idRadio + ": Rebent coordenades de vol de la torre.");
    }
}
