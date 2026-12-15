package biblioteca;

import static biblioteca.Cramer.*;
import java.util.Scanner;

public class Test11 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("dame un array 3x3: A matriz de coeficientes");
        double[][] coeficientes = fillFromKeyboard(3, 3, sc);
        print2DArray(coeficientes);

        System.out.println("dame un array de constantes b: 3 filas y 1 columna");
        double[] constantes = fillColumnVectorFromKeyboard(3, sc);
        printColumnVector(constantes);

        System.out.println("y la matriz de incognitas (x, y, z): 3 filas y 1 columna");
        double[] incognitas = solveCramer3x3(coeficientes, constantes);
        printColumnVector(incognitas);

        sc.close();
    }
}
