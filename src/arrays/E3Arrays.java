package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class E3Arrays {
    public static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("#1");
        int graella[][] = new int[3][3];
        graella = omplirGraella(graella);

        imprimirGraella(graella);


        System.out.println("#2");
        System.out.print("Introdueix una mida: ");
        int mida = sc.nextInt();

        int diagonal[][] = new int [mida][mida];
        diagonal = omplirDiagonal(diagonal);

        imprimirMatriuGeneral(diagonal);


        System.out.println("#3");
        int marc[][] = new int[5][5];
        marc = omplirMarc(marc);

        imprimirMatriuGeneral(marc);


        System.out.println("#4");
        int sumaTotal[][] = new int[4][4];
        sumaTotal = omplirRandom(sumaTotal, 11);
        imprimirMatriuGeneral(sumaTotal);

        System.out.println("La suma de tots aquest nombres és: " + calcularSuma(sumaTotal));


        System.out.println("#5");
        int matriu7[][] = new int[5][5];
        matriu7 = omplirRandom(matriu7, 10);

        imprimirMatriuGeneral(matriu7);

        trobarNombre(matriu7, 7);



        sc.close();
    }

    //#5
    static void trobarNombre (int a[][], int trobar) {
        int aparicionsNombre = 0;
        System.out.println("S'ha trobat un " + trobar + " a les següents caselles: ");
        for (int i = 0 ; i < a.length ; i++) {
            for (int j = 0 ; j < a[i].length ; j++) {
                if (a[i][j] == trobar) {
                    System.out.println("· " + (i+1) + "x" + (j+1)); // Posició on s'ha trobat
                    aparicionsNombre++;
                }
            }
        }
        System.out.println("El " + trobar + " ha aparegut un total de " + aparicionsNombre + " vegades");
    }

    //#4
    static int[][] omplirRandom(int a[][], int multiplicadorRandom) {
        for (int i = 0; i < a.length ; i++) {
            for (int j = 0 ; j < a[i].length ; j++) { // a[i] per ser específic amb la longitud de "columna"
                a[i][j] = (int) (Math.random() * multiplicadorRandom);
            }
        }
        return a;
    }

    static int calcularSuma (int a[][]) {
        int suma = 0;
        for (int i = 0; i < a.length ; i++) {
            for (int j = 0 ; j < a[i].length ; j++) {
                suma += a[i][j];
            }
        }
        return suma;
    }

    //#3
    static int[][] omplirMarc (int a[][]) {
        for (int i = 0 ; i < a.length ; i++) {
            if (i == 0 || i == a.length-1) { // Si és la primera o la darrera "fila", entra
                for (int j = 0 ; j < a.length ; j++) { // Recorre tota la fila
                    a[i][j] = 1; // Umple totes les caselles
                }
            } else { // Si no és la primera o la darrera "fila", entra
                a[i][0] = a[i][a.length-1] = 1; // Umple la primera i darrera casella de la fila
            }
        }
        return a;
    }

    //#2
    static int[][] omplirDiagonal (int a[][]) {
        for (int i = 0 ; i < a.length ; i++) {
            a[i][i] = 1;
        }
        return a;
    }

    static void imprimirMatriuGeneral(int a[][]) {
        for (int i = 0 ; i < a.length ; i++) {
            System.out.print(Arrays.toString(a[i]) + "\n");
        }
    }

    //#1
    static int[][] omplirGraella (int a[][]) {
        int sumaPerFila = 0;
        for (int i = 0 ; i < 3 ; i++) {
            for (int j = 0 ; j < 3 ; j++) {
                a[i][j] = j+1 + sumaPerFila;
            }
            sumaPerFila += 3;
        }

        return a;
    }

    static void imprimirGraella (int a[][]) {
        for (int i = 0 ; i < 3 ; i++) {
            System.out.print(Arrays.toString(a[i]) + "\n");
        }
    }


}
