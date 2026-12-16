package classesObjectes.ExComplets.Ex4;

class TauletaGuia extends Actiu implements Recarregable {
    public TauletaGuia(String titol, int any, double valor) {
        super(titol, any, valor);
    }

    @Override
    public void mostrarDetalls() {
        System.out.println("Tauleta de Guia portàtil: " + titol);
    }

    @Override
    public void connectarXarxaElectrica() {
        System.out.println("Tauleta " + titol + " carregant via USB.");
    }
}
