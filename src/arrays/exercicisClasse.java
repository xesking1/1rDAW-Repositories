package arrays;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class exercicisClasse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int a[] = {1, 2};
        int b[] = a;

        System.out.println(a);
        System.out.println(b);
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(b));

        b[0] = 2;
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(b));

    }
}
