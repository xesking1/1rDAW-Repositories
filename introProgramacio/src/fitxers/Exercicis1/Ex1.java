package fitxers.Exercicis1;

import java.io.FileReader;
import java.io.IOException;

public class Ex1 {
    void main() {
        FileReader in = null;
        try {
            in = new FileReader("config.txt");
            int c;
            while ((c = in.read()) != -1) {
                char lletra = (char) c;
                System.out.print(lletra);
            }
        } catch (IOException ex) {
            System.err.println("Error en llegir el fitxer: " + ex.getMessage());
        } finally {
            try {
                if (in != null) {
                    in.close();
                }
            } catch (IOException ex) {
                System.err.println("Error en tancar el fitxer");
            }
        }
    }
}







