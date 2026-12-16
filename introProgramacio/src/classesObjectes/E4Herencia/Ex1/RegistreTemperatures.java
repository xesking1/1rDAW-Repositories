package classesObjectes.E4Herencia.Ex1;

public class RegistreTemperatures implements AnalitzadorDades {
    double[] temperatures = {1, 2, 3};

    @Override
    public double minim() {
        return temperatures[0];
    }

    @Override
    public double maxim() {
        return temperatures[1];
    }

    @Override
    public double mitjana() {
        return temperatures[2];
    }
}
