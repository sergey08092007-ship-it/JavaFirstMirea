package ru.mirea.t29;



import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Практическая работа №29, задача 1.
 * Подсчёт количества дорог по матрице смежности.
 *
 * Матрица симметрична: если (i,j)=1, то и (j,i)=1.
 * Поэтому каждое ребро учитывается дважды (i→j и j→i),
 * а итоговое количество дорог = сумма всех единиц / 2.
 * Диагональ (i,i) по условию не учитываем (петли не дороги).
 */
public class RoadsCount {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        int n = scanner.nextInt();
        int count = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int v = scanner.nextInt();
                // учитываем только верхний треугольник (i < j),
                // чтобы не считать каждое ребро дважды
                if (i < j && v == 1) {
                    count++;
                }
            }
        }

        out.println(count);
        out.flush();
        scanner.close();
        out.close();
    }
}
