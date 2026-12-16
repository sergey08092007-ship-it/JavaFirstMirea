package ru.mirea.t32;


import java.util.ArrayList;
import java.util.List;

/**
 * Практическая работа №32 (дополнительно).
 * Генерация сочетаний из n по k.
 */
public class Combinations {

    public static List<List<Integer>> generate(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        combine(1, n, k, new ArrayList<>(), result);
        return result;
    }

    private static void combine(int start, int n, int k,
                                List<Integer> current,
                                List<List<Integer>> result) {
        if (current.size() == k) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = start; i <= n - (k - current.size()) + 1; i++) {
            current.add(i);
            combine(i + 1, n, k, current, result);
            current.remove(current.size() - 1);
        }
    }

    public static void main(String[] args) {
        List<List<Integer>> combs = generate(5, 3);
        System.out.println("Сочетания C(5,3), всего: " + combs.size());
        for (List<Integer> c : combs) {
            System.out.println(c);
        }
    }
}
