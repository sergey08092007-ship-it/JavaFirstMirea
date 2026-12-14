package ru.mirea.t27;

/**
 * Практическая работа №27, задания 2 и 3.
 * Тестирование словаря на базе хеш-таблицы.
 */
public class HashtabTest {
    public static void main(String[] args) {
        hashtab table = new hashtab();
        table.hashtabInit();

        // Задание 2: словарь из 10 элементов с разными ключами
        table.hashtabAdd("John Smith",   "521-1234");
        table.hashtabAdd("Lisa Smith",   "521-8976");
        table.hashtabAdd("Sam Doe",      "521-5030");
        table.hashtabAdd("Sandra Dee",   "521-9655");
        table.hashtabAdd("Ted Baker",    "418-4165");
        table.hashtabAdd("Anna Ivanova", "111-2222");
        table.hashtabAdd("Petr Petrov",  "333-4444");
        table.hashtabAdd("Ivan Sidorov", "555-6666");
        table.hashtabAdd("Olga Smirnova","777-8888");
        table.hashtabAdd("Elena Kuznetsova", "999-0000");

        System.out.println("=== Содержимое хеш-таблицы ===");
        table.printTable();

        // Задание 3: поиск элемента по ключу
        System.out.println("\n=== Поиск по ключу ===");
        System.out.println("Lisa Smith -> " + table.hashtabLookup("Lisa Smith"));
        System.out.println("Sam Doe    -> " + table.hashtabLookup("Sam Doe"));
        System.out.println("Unknown    -> " + table.hashtabLookup("Unknown"));

        // Задание 3: удаление элемента
        System.out.println("\n=== Удаление ===");
        System.out.println("Удалён Ted Baker, значение: "
                + table.hashtabDelete("Ted Baker"));
        System.out.println("Повторный поиск Ted Baker: "
                + table.hashtabLookup("Ted Baker")); // null

        System.out.println("\n=== Таблица после удаления ===");
        table.printTable();
    }
}
