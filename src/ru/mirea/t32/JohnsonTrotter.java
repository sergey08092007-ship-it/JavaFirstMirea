package ru.mirea.t32;

import java.util.ArrayList;
import java.util.List;

/**
 * Практическая работа №32, задание 1.
 * Алгоритм генерации перестановок Джонсона–Троттера (Steinhaus–Johnson–Trotter).
 *
 * Идея: каждый элемент имеет направление (влево/вправо).
 * «Подвижный» элемент — тот, который смотрит на соседа с меньшим значением.
 * На каждом шаге выбирается наибольший подвижный элемент, меняется местами
 * с соседом в своём направлении, а все элементы больше него меняют направление.
 */
public class JohnsonTrotter {

    // Направление: -1 — влево, +1 — вправо
    private static int[] dir;

    private static boolean isMobile(int[] a, int i) {
        int next = i + dir[i];
        if (next < 0 || next >= a.length) return false;
        return a[i] > a[next];
    }

    private static int findLargestMobile(int[] a) {
        int best = -1;
        for (int i = 0; i < a.length; i++) {
            if (isMobile(a, i)) {
                if (best == -1 || a[i] > a[best]) {
                    best = i;
                }
            }
        }
        return best;
    }

    private static void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
        // направления тоже меняются местами вместе с элементами
        int d = dir[i];
        dir[i] = dir[j];
        dir[j] = d;
    }

    /** Возвращает список всех перестановок в порядке Джонсона–Троттера. */
    public static List<int[]> generate(int n) {
        List<int[]> result = new ArrayList<>();
        int[] a = new int[n];
        dir = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = i + 1;
            dir[i] = -1; // все смотрят влево
        }
        result.add(a.clone());

        while (true) {
            int mobile = findLargestMobile(a);
            if (mobile == -1) break; // подвижных элементов нет — конец

            int next = mobile + dir[mobile];
            int mobileValue = a[mobile];
            swap(a, mobile, next);

            // все элементы больше mobileValue меняют направление
            for (int i = 0; i < n; i++) {
                if (a[i] > mobileValue) {
                    dir[i] = -dir[i];
                }
            }
            result.add(a.clone());
        }
        return result;
    }

    public static void main(String[] args) {
        int n = 4;
        List<int[]> perms = generate(n);
        System.out.println("Алгоритм Джонсона–Троттера, N = " + n
                + ", всего перестановок: " + perms.size());
        int num = 1;
        for (int[] p : perms) {
            System.out.printf("%2d: ", num++);
            for (int v : p) System.out.print(v + " ");
            System.out.println();
        }
    }
}
