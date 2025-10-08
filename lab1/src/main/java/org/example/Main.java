package org.example;
import java.util.Random;

/**
 * Лабораторна робота №1 — Масиви, Виконав Святний Тимофій Андрійович, залікова книжка №3418
 * Варіант:
 * C5 = 3 → C = A XOR B
 * C7 = 2 → тип елементів short
 * C11 = 8 → середнє значення елементів кожного рядка матриці C
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("Лабораторна робота №1 — Масиви (варіант 3418)");
        System.out.println("Тип: short | Операція: C = A XOR B | Друга дія: середнє по рядках матриці C\n");

        try {

            //Параметри генерації можна змінити на будь-яке значення, тим самим змінив вигляд матриці
            int rows = 3;
            int cols = 3;
            int min = -50;
            int max = 50;

            //Генерація випадкових матриць
            short[][] A = generateRandomMatrix(rows, cols, min, max);
            short[][] B = generateRandomMatrix(rows, cols, min, max);

            System.out.println("Матриця A:");
            printMatrix(A);
            System.out.println("\nМатриця B:");
            printMatrix(B);

            // Дія — XOR
            short[][] C = xorMatrices(A, B);
            System.out.println("\nМатриця C = A XOR B:");
            printMatrix(C);

            //Обчислення середнього значення рядків
            double[] rowAverages = computeRowAverages(C);
            System.out.println("\nСереднє значення елементів кожного рядка матриці C:");
            for (int i = 0; i < rowAverages.length; i++) {
                System.out.printf("Рядок %d: %.3f%n", i + 1, rowAverages[i]);
            }

        } catch (Exception e) {
            System.out.println("Сталася помилка: " + e.getMessage());
        }
    }


    // Генерація випадкової матриці short у межах [min, max]
    private static short[][] generateRandomMatrix(int rows, int cols, int min, int max) {
        Random rand = new Random();
        short[][] matrix = new short[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int val = rand.nextInt(max - min + 1) + min;
                matrix[i][j] = (short) val;
            }
        }
        return matrix;
    }

    // Побітове XOR матриць
    private static short[][] xorMatrices(short[][] A, short[][] B) {
        int rows = A.length;
        int cols = A[0].length;
        short[][] C = new short[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                C[i][j] = (short) (A[i][j] ^ B[i][j]);
            }
        }
        return C;
    }


    // Обчислення середнього значення елементів рядків
    private static double[] computeRowAverages(short[][] M) {
        int rows = M.length;
        int cols = M[0].length;
        double[] averages = new double[rows];

        for (int i = 0; i < rows; i++) {
            long sum = 0;
            for (int j = 0; j < cols; j++) {
                sum += M[i][j];
            }
            averages[i] = (double) sum / cols;
        }
        return averages;
    }


    // Виведення матриці у консоль
    private static void printMatrix(short[][] M) {
        for (short[] row : M) {
            for (short val : row) {
                System.out.printf("%6d", val);
            }
            System.out.println();
        }
    }
}
