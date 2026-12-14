package ru.mirea.t27;

/**
 * Практическая работа №27.
 * Реализация словаря на базе хеш-таблицы (метод цепочек).
 * Функции: hashtabHash(), hashtabInit(), hashtabAdd(),
 *          hashtabLookup(), hashtabDelete().
 */
public class hashtab {

    // Размер таблицы (количество корзин/buckets)
    private static final int SIZE = 256;

    // Узел цепочки: ключ, значение, ссылка на следующий узел
    private static class Node {
        String key;
        String value;
        Node next;

        Node(String key, String value) {
            this.key = key;
            this.value = value;
        }
    }

    // Массив корзин (bucket'ов)
    private Node[] buckets;

    /** Инициализация таблицы — все корзины пустые. */
    public void hashtabInit() {
        buckets = new Node[SIZE];
    }

    /**
     * Хеш-функция: преобразует ключ в индекс корзины.
     * Полиномиальный хеш: h = h * 31 + код_символа,
     * затем берём остаток от деления на SIZE.
     */
    public int hashtabHash(String key) {
        int h = 0;
        for (int i = 0; i < key.length(); i++) {
            h = h * 31 + key.charAt(i);
        }
        // защита от отрицательного значения
        return Math.abs(h) % SIZE;
    }

    /** Добавление пары (ключ, значение). При совпадении ключа — замена. */
    public void hashtabAdd(String key, String value) {
        int index = hashtabHash(key);
        Node current = buckets[index];

        // ищем уже существующий ключ
        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value; // замена значения
                return;
            }
            current = current.next;
        }

        // ключа нет — вставляем новый узел в начало цепочки
        Node newNode = new Node(key, value);
        newNode.next = buckets[index];
        buckets[index] = newNode;
    }

    /** Поиск значения по ключу. Возвращает null, если ключ не найден. */
    public String hashtabLookup(String key) {
        int index = hashtabHash(key);
        Node current = buckets[index];

        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    /** Удаление элемента по ключу. Возвращает удалённое значение или null. */
    public String hashtabDelete(String key) {
        int index = hashtabHash(key);
        Node current = buckets[index];
        Node prev = null;

        while (current != null) {
            if (current.key.equals(key)) {
                if (prev == null) {
                    buckets[index] = current.next; // удаляем первый узел цепочки
                } else {
                    prev.next = current.next;       // удаляем из середины/конца
                }
                return current.value;
            }
            prev = current;
            current = current.next;
        }
        return null;
    }

    /** Вспомогательный метод: вывод всей таблицы (для демонстрации). */
    public void printTable() {
        for (int i = 0; i < SIZE; i++) {
            Node current = buckets[i];
            while (current != null) {
                System.out.println("bucket[" + i + "] -> "
                        + current.key + " = " + current.value);
                current = current.next;
            }
        }
    }
}
