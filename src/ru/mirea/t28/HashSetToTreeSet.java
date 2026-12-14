package ru.mirea.t28;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

/**
 * Практическая работа №28, задание 1.
 * Преобразование HashSet в TreeSet.
 */
public class HashSetToTreeSet {
    public static void main(String[] args) {
        // создаём HashSet
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("geeks");
        hashSet.add("practice");
        hashSet.add("contribute");
        hashSet.add("ide");

        System.out.println("Исходный HashSet: " + hashSet);

        // преобразуем в TreeSet (автоматическая сортировка)
        Set<String> treeSet = new TreeSet<>(hashSet);
        System.out.println("TreeSet (отсортирован): " + treeSet);

        // альтернатива из PDF: через List + Collections.sort
        // List<String> list = new ArrayList<>(hashSet);
        // Collections.sort(list);
    }
}
