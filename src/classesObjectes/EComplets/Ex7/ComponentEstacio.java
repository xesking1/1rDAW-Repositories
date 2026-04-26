package classesObjectes.ExComplets.Ex7;

abstract class ComponentEstacio {
    protected String codiSerie;
    protected double massa;
    protected double consumOxigen;

    public ComponentEstacio(String codi, double massa, double oxigen) {
        this.codiSerie = codi;
        this.massa = massa;
        this.consumOxigen = oxigen;
    }

    public abstract void verificarIntegritat();
}

