package ru.mirea.t29;


import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Практическая работа №29.
 * Алгоритм Флойда–Уоршелла: кратчайшие пути между каждой парой вершин.
 * Код приведён по PDF (метод solve()).
 */
public class FloydWarshall {

    // В качестве условной бесконечности
    private static final int INF = 1000 * 1000 * 1000;

    public static void main(String[] args) {
        FloydWarshall solution = new FloydWarshall();
        solution.solve();
    }

    private void solve() {
        Scanner scanner = new Scanner(System.in);
        PrintWriter printWriter = new PrintWriter(System.out);

        // Считываем число вершин графа
        int vertexCount = scanner.nextInt();

        // Граф будем хранить в матрице смежности
        int[][] g = new int[vertexCount][vertexCount];

        for (int i = 0; i < vertexCount; i++) {
            for (int j = 0; j < vertexCount; j++) {
                g[i][j] = scanner.nextInt();
                // Если 0 — дуги нет, расстояние бесконечно велико
                if (g[i][j] == 0) {
                    g[i][j] = INF;
                }
            }
        }

        // Согласно алгоритму обновляем ответ для каждой пары (i, j),
        // перебирая промежуточную вершину k
        for (int k = 0; k < vertexCount; k++) {
            for (int i = 0; i < vertexCount; i++) {
                for (int j = 0; j < vertexCount; j++) {
                    g[i][j] = Math.min(g[i][j], g[i][k] + g[k][j]);
                }
            }
        }

        // Выводим матрицу кратчайших путей (0 — если пути нет)
        for (int i = 0; i < vertexCount; i++) {
            for (int j = 0; j < vertexCount; j++) {
                if (g[i][j] == INF) {
                    printWriter.print(0 + " ");
                } else {
                    printWriter.print(g[i][j] + " ");
                }
            }
            printWriter.println();
        }

        scanner.close();
        printWriter.close();
    }
}
