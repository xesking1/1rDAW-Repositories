package classesObjectes.E1Herencia.Ex1_2_3;

public class Telefon extends Dispositiu {
    String sistemaOperatiu;

    public Telefon(String marca, double preuBase, String sistemaOperatiu) {
        super(marca, preuBase);
        this.sistemaOperatiu = sistemaOperatiu;
    }

    public void mostrarTelefon() {
        // this.preuBase;
        /*
         No deixa accedir a l'atribut per ser privat.
         Això és degut a que encara que l'atribut s'hereti, es mantén ocult per
         mantenir la seguretat que proporciona aquesta opció de visibilitat, ja
         que si no fós així qualsevol podria botar-se la restricció del private
         simplement creant una nova subclasse.
         */
    }

    @Override
    public void mostrarDetalls() {
        System.out.println();
        super.mostrarDetalls();
        System.out.println(
                "Sistema operatiu: " + this.sistemaOperatiu
        );
    }
}
