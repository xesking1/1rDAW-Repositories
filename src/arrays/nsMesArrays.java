package arrays;

import java.lang.reflect.Array;
import java.util.Arrays;

public class nsMesArrays {
    public static void main(String[] args) {
        int ordenat[] = {12,27,33,38,40};
        int cercam = 33;

        int index = Arrays.binarySearch(ordenat, cercam);
        System.out.println(index);

        for (int i = index ; i < ordenat.length-1 ; i++) {
            ordenat[i] = ordenat[i+1];
        }

        System.out.println(Arrays.toString(ordenat));

        int copiat[] = Arrays.copyOf(ordenat, ordenat.length-1);
        System.out.println(Arrays.toString(copiat));

        int desordenat[] = {40,33,27,12,38};

        index = 0;
        boolean trobat = false;
        while (index < desordenat.length && !trobat) {
            if (desordenat[index] == cercam) {
                trobat = true;
            } else {
                index++;
            }
        }
    }
}
