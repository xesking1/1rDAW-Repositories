package classesObjectes.ExComplets.Ex5;

class ControlCursa {
    private List<ActiuPista> actius;

    public ControlCursa() {
        this.actius = new ArrayList<>();
    }

    public void registrarActiu(ActiuPista a) {
        actius.add(a);
    }

    public void botoEmergencia() {
        System.out.println("--- ACTIVANT BOTÓ D'EMERGÈNCIA DEL CIRCUIT ---");
        for (ActiuPista a : actius) {
            if (a instanceof Rescatable) {
                ((Rescatable) a).activarProtocolRescat();
            }
        }
    }
}
