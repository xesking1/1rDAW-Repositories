package classesObjectes.ExComplets.Ex5;

abstract class ActiuPista {
    protected String codiTranspondedor;
    protected double velocitatMaxima;
    protected String nomEquip;

    public ActiuPista(String codi, double velocitat, String equip) {
        this.codiTranspondedor = codi;
        this.velocitatMaxima = velocitat;
        this.nomEquip = equip;
    }

    public abstract void realitzarTelemetria();
}
