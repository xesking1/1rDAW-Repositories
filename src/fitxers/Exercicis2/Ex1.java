package fitxers.Exercicis2;

import java.io.*;

public class Ex1 {
    void main() {
        try (BufferedReader br = new BufferedReader(new FileReader("server.log"))) {

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

