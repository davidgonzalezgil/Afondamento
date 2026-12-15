package biblioteca;

import java.util.Scanner;

public class Cramer {

    public static double[][] fillFromKeyboard(int filas, int cols, Scanner sc) {
        double[][] m = new double[filas][cols];
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                m[i][j] = sc.nextDouble();
            }
        }
        return m;
    }

    public static double[] fillColumnVectorFromKeyboard(int filas, Scanner sc) {
        double[] v = new double[filas];
        for (int i = 0; i < filas; i++) {
            System.out.print("Elemento [" + i + "]: ");
            v[i] = sc.nextDouble();
        }
        return v;
    }

    public static void print2DArray(double[][] m) {
        for (double[] fila : m) {
            for (double val : fila) {
                System.out.printf("%8.2f", val);
            }
            System.out.println();
        }
    }

    public static void printColumnVector(double[] v) {
        if (v == null) {
            System.out.println("El sistema no tiene solución única (Delta = 0).");
            return;
        }
        for (double val : v) {
            System.out.printf("%8.2f\n", val);
        }
    }

    // Funciones de la Regla de Cramer

    public static double determinante3x3(double[][] m) {
        double diagPrincipal = (m[0][0] * m[1][1] * m[2][2])
                + (m[1][0] * m[2][1] * m[0][2])
                + (m[2][0] * m[0][1] * m[1][2]);

        double diagSecundaria = (m[0][2] * m[1][1] * m[2][0])
                + (m[1][2] * m[2][1] * m[0][0])
                + (m[2][2] * m[0][1] * m[1][0]);

        return diagPrincipal - diagSecundaria;
    }

    public static double[][] sustituirColumna(double[][] A, double[] b, int col) {
        double[][] copia = new double[3][3];
        for (int i = 0; i < 3; i++) {
            System.arraycopy(A[i], 0, copia[i], 0, 3);
            copia[i][col] = b[i];
        }
        return copia;
    }

    public static double[] solveCramer3x3(double[][] A, double[] b) {
        // Paso 1: Determinante del sistema
        double delta = determinante3x3(A);
        if (delta == 0) {
            return null;
        }

        // Determinantes para x, y, z
        double deltaX = determinante3x3(sustituirColumna(A, b, 0));
        double deltaY = determinante3x3(sustituirColumna(A, b, 1));
        double deltaZ = determinante3x3(sustituirColumna(A, b, 2));

        // Hallar incógnitas
        return new double[] {
                deltaX / delta,
                deltaY / delta,
                deltaZ / delta
        };
    }
}
