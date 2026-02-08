import java.lang.reflect.Array;
import java.util.Arrays;

public class einaStringJava {
    public static void main (String[] args) {
        int[] array = {1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(array));

        int[] vacio = new int[10];
        Arrays.fill(vacio, 3, 10, 2);
        System.out.println(Arrays.toString(vacio));

        int codis[] = {10, 20, 30, 40, 50};
        int sumatori = 0;
        for (int codi : codis) {
            sumatori += codi;
        }
        System.out.println(sumatori);


    }

    public static void extra() {
        int[] deuet = new int[10];
        Arrays.fill(deuet, 5);
        Arrays.fill(deuet, 0, 5, 9);
        System.out.println(Arrays.toString(deuet));
    }

}
