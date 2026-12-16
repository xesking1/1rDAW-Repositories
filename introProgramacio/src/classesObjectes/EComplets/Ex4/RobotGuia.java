package classesObjectes.ExComplets.Ex4;

class RobotGuia extends Actiu implements Interactiu, Recarregable, Vigilable {
    private int nivellBateria;

    public RobotGuia(String titol, int any, double valor, int bateria) {
        super(titol, any, valor);
        this.nivellBateria = bateria;
    }

    @Override
    public void mostrarDetalls() {
        System.out.println("Robot Guia: " + titol + " | Bateria: " + nivellBateria + "%");
    }

    @Override
    public void iniciarSessioUsuari() {
        System.out.println("Robot " + titol + " iniciant ruta guiada interactiva.");
    }

    @Override
    public void connectarXarxaElectrica() {
        System.out.println("Robot " + titol + " connectat a la base de càrrega.");
    }

    @Override
    public void llancarAlarmaSorda() {
        System.out.println("ALERTA SILENCIOSA: El robot " + titol + " ha estat desplaçat forçosament.");
    }
}
