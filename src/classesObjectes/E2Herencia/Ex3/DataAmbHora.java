package classesObjectes.E2Herencia.Ex3;

public class DataAmbHora extends DataBasa {
    protected int hora;

    public DataAmbHora(int dia, int mes, int hora) {
        super(dia, mes);
        this.hora = hora;
    }

    public void avancarHora() {
        if (hora >= 23) {
            hora = 0;
            super.avancarDia();
        }
    }

    @Override
    public String toString() {
        return "Dia: " + dia + " - Mes: " + mes + " - Hora: " + hora;
    }
}
