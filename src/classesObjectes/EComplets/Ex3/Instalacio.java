package classesObjectes.ExComplets.Ex3;

abstract class Instalacio {
    protected String nomEspai;
    protected String codiManteniment;
    protected double superficie;

    public Instalacio(String nomEspai, String codiManteniment, double superficie) {
        this.nomEspai = nomEspai;
        this.codiManteniment = codiManteniment;
        this.superficie = superficie;
    }

    public abstract void generarInformeEstat();
}
