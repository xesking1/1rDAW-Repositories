package classesObjectes.ExComplets.Ex4;

abstract class Actiu {
    protected String titol;
    protected int anyRegistre;
    protected double valorAssegurat;

    public Actiu(String titol, int any, double valor) {
        this.titol = titol;
        this.anyRegistre = any;
        this.valorAssegurat = valor;
    }

    public abstract void mostrarDetalls();
}
