package repasExamen;

import java.util.Arrays;
import java.util.concurrent.LinkedBlockingDeque;

public class Repas {
    void main(){
        int cuaPrioritat[] = new int[50];
        Arrays.fill(cuaPrioritat, 0);
        int prova[] = {1,2,3,4,5};
        System.arraycopy(prova, 0, cuaPrioritat, 0, prova.length);

        System.out.println(Arrays.toString(cuaPrioritat));

        if (comprovarLlistaPlena(cuaPrioritat)) {
            System.out.printf("La cua està plena");
        } else {
            int nouPacient = 3;
            int index = trobarIndexAfegir(cuaPrioritat, nouPacient);

            System.out.println(index);

            afegirPacient(cuaPrioritat, index, nouPacient);
            System.out.println(Arrays.toString(cuaPrioritat));
        }

        if (trobarPacient(cuaPrioritat, 3)) {
            int indexPacientAlta = trobarIndexAlta(cuaPrioritat, 3);
            donarAltaPacient(cuaPrioritat, indexPacientAlta);
        } else {
            System.out.println("No s'ha trobat el pacient");
        }


        //#B---------------------------


    }

    private static void donarAltaPacient(int[] cuaPrioritat, int indexPacientAlta) {
        System.arraycopy(cuaPrioritat, indexPacientAlta + 1, cuaPrioritat, indexPacientAlta, cuaPrioritat.length - indexPacientAlta - 1);
        cuaPrioritat[cuaPrioritat.length - 1] = 0;
    }

    // #B

    // #A
    private static void afegirPacient(int[] cuaPrioritat, int index, int nouPacient) {
        System.arraycopy(cuaPrioritat, index, cuaPrioritat, index + 1, index);
        cuaPrioritat[index] = nouPacient;
    }

    private static int trobarIndexAfegir(int[] cuaPrioritat, int pacient) {
        int index = 0;
        for (int i = 0; i < cuaPrioritat.length ; i++) {
            if (pacient < cuaPrioritat[i]) {
                index = i;
                break;
            }
        }
        return index;
    }

    private static int trobarIndexAlta(int[] cuaPrioritat, int pacient) {
        int index = 0;
        for (int i = 0; i < cuaPrioritat.length ; i++) {
            if (pacient == cuaPrioritat[i]) {
                index = i;
                break;
            }
        }
        return index;
    }

    private boolean comprovarLlistaPlena(int cua[]) {
        for (int n : cua) {
            if (n == 0) {
                return false;
            }
        }
        return true;
    }

    private boolean trobarPacient(int cua[], int pacient) {
        for (int n : cua) {
            if (n == pacient) {
                return true;
            }
        }
        return false;
    }
}
