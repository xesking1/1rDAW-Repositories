package fitxers.Exercicis1;

import java.io.FileWriter;
import java.io.IOException;

public class Ex3 {
    void main() throws IOException {
        // El segon paràmetre amb true indica a Java que no sobreescrigui al fitxer, instanciant l'escriptor físic en mode "append"
        FileWriter escriptorFisic = new FileWriter("registre.txt", true);
    }
}
