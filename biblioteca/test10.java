package biblioteca;

import static biblioteca.Basicas.*;
import java.util.Scanner;

public class test10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("dame un array 2x2: A matriz de coeficientes");
        int[][] coeficientes = fillFromkeyboard(2, 2, sc);
        print2DArray(coeficientes);

        System.out.println("dame un array de constantes b: 2 filas y 1 columna");
        double[] constantes = fillColumnVectorFromKeyboard(2, sc);
        printColumnVector(constantes);

        System.out.println("y la matriz de incognitas x: 2 filas y 1 columna");
        double[] incognitas = solveLinearSystem(coeficientes, constantes);
        printColumnVector(incognitas);

        sc.close();
    }
}