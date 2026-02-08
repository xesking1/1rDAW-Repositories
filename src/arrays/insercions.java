package arrays;

import java.util.Arrays;
import java.util.Enumeration;

public class insercions {
    public static void main(String[] args) {
//        int array[] = {1,2,3,4,6,7};
        int array[] = {6,7,8,9,10,};
        int afegir = 5;
        System.out.println(Arrays.toString(array));


        int index = 0;
        while (index < array.length && afegir > array[index]) {
            index++;
        }

        int nuevo[] = Arrays.copyOf(array, array.length + 1);

        System.arraycopy(array, 0, nuevo, 0, index);

        nuevo[index] = afegir;

        System.arraycopy(array, index, nuevo, index+1, nuevo.length - 1 - index); // s'ha de posar la llargaria al final, no el "destí"
        System.out.println(Arrays.toString(nuevo));
    }


}
