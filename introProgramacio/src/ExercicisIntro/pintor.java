package ExercicisIntro;

import java.util.Arrays;

public class pintor {

    public void main() {
        String casa [] = {"blanc", "blanc", "blanc"}; // crea array blanc
        System.out.println(Arrays.toString(casa));
        pintar(casa);
        System.out.println(Arrays.toString(casa));

    }

    public void pintar(String[] paret) {
        paret[1] = "verd";
    }

}
