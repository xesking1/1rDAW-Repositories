package classesObjectes.E2Herencia.Ex3;

public class DataBasa {
    protected int dia;
    protected int mes;

    public DataBasa(int dia, int mes) {
        this.dia = dia;
        this.mes = mes;
    }

    public void avancarDia() {
        if (dia >= 30) {
            dia = 1;
            mes++;
        } else {
            dia++;
        }
    }
}
