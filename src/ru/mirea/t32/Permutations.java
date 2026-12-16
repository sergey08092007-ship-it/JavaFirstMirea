package ru.mirea.t32;
/**
 * Практическая работа №32.
 * Генерация перестановок в лексикографическом порядке
 * (алгоритм «следующая перестановка» из PDF, перевод C++ → Java).
 * Поддерживаются перестановки без повторений и с повторениями.
 */
public class Permutations {

    private static void swap(int[] a, int i, int j) {
        int s = a[i];
        a[i] = a[j];
        a[j] = s;
    }

    /**
     * Переход к следующей перестановке в лексикографическом порядке.
     * Возвращает false, если перестановок больше нет.
     */
    public static boolean nextSet(int[] a, int n) {
        int j = n - 2;
        while (j != -1 && a[j] >= a[j + 1]) j--;
        if (j == -1) return false; // больше перестановок нет

        int k = n - 1;
        while (a[j] >= a[k]) k--;
        swap(a, j, k);

        // сортируем оставшуюся часть (она записана по убыванию — переворачиваем)
        int l = j + 1, r = n - 1;
        while (l < r) swap(a, l++, r--);
        return true;
    }

    private static int num = 1;

    public static void print(int[] a, int n) {
        System.out.printf("%3d: ", num++);
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    /** Перестановки без повторений для 1..N. */
    public static void generateNoRepetition(int n) {
        num = 1;
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = i + 1;

        print(a, n);
        while (nextSet(a, n)) {
            print(a, n);
        }
    }

    /** Перестановки с повторениями: элемент a[1] = 1 (как в PDF). */
    public static void generateWithRepetition(int n) {
        num = 1;
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = i + 1;
        a[1] = 1; // повторяющийся элемент

        print(a, n);
        while (nextSet(a, n)) {
            print(a, n);
        }
    }

    public static void main(String[] args) {
        System.out.println("N = 4, перестановки без повторений:");
        generateNoRepetition(4);

        System.out.println("\nN = 4, перестановки с повторениями (a[1]=1):");
        generateWithRepetition(4);
    }
}
