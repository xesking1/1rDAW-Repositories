package ExercicisIntro;

public class eArray {
    public static void main (String[] args) {
        /*double[] preus = new double[100];

        boolean flags[] = new boolean[3];
        System.out.println(flags[1]);

        int[] ola = {1, 2, 3, 4};
        System.out.println(ola[5]);

        int[] a = {1, 2, 3};
        int[] b = {1, 2, 3};
        System.out.println(a==b);*/

        int[] original = {10, 20, 30};
        int[] copia;
        copia = original;
        copia[0] = 500;
        System.out.println(original[0] + " lluis marikong " + copia[0]);
        System.out.println(original + " " + copia);
    }
}
