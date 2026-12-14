package ru.mirea.t28;
/**
 * Практическая работа №28, задание 3.
 * Хеш-таблица, ключи которой имеют вещественные значения.
 * Хеш-функция по Sedgewick2001, с. 575:
 * для double-ключа берём его битовое представление
 * (Double.doubleToLongBits) и сворачиваем в int.
 */
public class FloatHashTable {

    private static final int SIZE = 97; // простое число — меньше коллизий
    private static class Node {
        double key;
        String value;
        Node next;
        Node(double key, String value) {
            this.key = key;
            this.value = value;
        }
    }

    private Node[] buckets = new Node[SIZE];

    /** Хеш-функция для вещественного ключа (Sedgewick, с. 575). */
    public int hash(double key) {
        long bits = Double.doubleToLongBits(key);
        // сворачиваем 64 бита в 32: xor старшей и младшей частей
        int h = (int) (bits ^ (bits >>> 32));
        return Math.abs(h) % SIZE;
    }

    public void add(double key, String value) {
        int index = hash(key);
        Node cur = buckets[index];
        while (cur != null) {
            if (Double.compare(cur.key, key) == 0) {
                cur.value = value;
                return;
            }
            cur = cur.next;
        }
        Node node = new Node(key, value);
        node.next = buckets[index];
        buckets[index] = node;
    }

    public String lookup(double key) {
        int index = hash(key);
        Node cur = buckets[index];
        while (cur != null) {
            if (Double.compare(cur.key, key) == 0) return cur.value;
            cur = cur.next;
        }
        return null;
    }

    public String delete(double key) {
        int index = hash(key);
        Node cur = buckets[index], prev = null;
        while (cur != null) {
            if (Double.compare(cur.key, key) == 0) {
                if (prev == null) buckets[index] = cur.next;
                else prev.next = cur.next;
                return cur.value;
            }
            prev = cur;
            cur = cur.next;
        }
        return null;
    }

    public static void main(String[] args) {
        FloatHashTable t = new FloatHashTable();
        t.add(3.14,  "Пи");
        t.add(2.718, "e");
        t.add(1.618, "Золотое сечение");
        t.add(-0.5,  "Минус половина");
        t.add(100.25,"Сто с четвертью");

        System.out.println("3.14  -> " + t.lookup(3.14));
        System.out.println("2.718 -> " + t.lookup(2.718));
        System.out.println("Удалено 1.618 -> " + t.delete(1.618));
        System.out.println("1.618 после удаления -> " + t.lookup(1.618));
    }
}
