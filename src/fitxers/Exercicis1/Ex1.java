package fitxers.Exercicis1;

import java.io.FileReader;
import java.io.IOException;

public class Ex1 {
    void main() {
        FileReader in = null;

        try {
            in = new FileReader("config.txt");
            int c = in.read();
        } catch (IOException ex) {

        }
    }
}
