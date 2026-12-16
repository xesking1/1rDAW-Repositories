package classesObjectes.ExComplets.Ex8;

abstract class UnitatAeroportuaria {
    protected String idRadio;
    protected int prioritat;
    protected String ubicacio;

    public UnitatAeroportuaria(String id, int prioritat, String ubicacio) {
        this.idRadio = id;
        this.prioritat = prioritat;
        this.ubicacio = ubicacio;
    }

    public abstract void actualitzarEstat();
}

