package classesObjectes.ExComplets.Ex8;

class CotxeBombers extends UnitatAeroportuaria implements Combustible {
    public CotxeBombers(String id, int prio, String ubi) {
        super(id, prio, ubi);
    }

    @Override
    public void actualitzarEstat() {
        System.out.println("Bombers " + idRadio + ": En espera a la caserna.");
    }

    @Override
    public void sollicitarRepostatgeUrgent() {
        System.out.println("Bombers " + idRadio + ": Repostant gasoil urgentment per emergència.");
    }

    @Override
    public int getPercentatgeArmor() {
        return 85;
    } // No és combustible crític en l'exemple

    @Override
    public int getPercentatgeCombustible() {
        return 85;
    }
}
