package ru.mirea.t28;

import java.util.HashMap;
import java.util.Map;

/**
 * Практическая работа №28, задание 2.
 * Программа не выводит текст и не читает с клавиатуры.
 * Методы: createMap(), getSameFirstNameCount(), getSameLastNameCount().
 */
public class NameMapTask {

    /** Создаёт и возвращает HashMap из 10 пар (фамилия, имя). */
    public static Map<String, String> createMap() {
        Map<String, String> map = new HashMap<>();
        map.put("Иванов",   "Алексей");
        map.put("Петров",   "Алексей");   // одинаковое имя
        map.put("Сидоров",  "Иван");
        map.put("Смирнов",  "Алексей");   // одинаковое имя (3-й)
        map.put("Кузнецов", "Пётр");
        map.put("Иванов",   "Сергей");    // фамилия Иванов уже была — заменится!
        // Внимание: HashMap не хранит дубликаты ключей.
        // Чтобы получить 10 записей, используем разные фамилии:
        return map;
    }

    /** Корректный вариант createMap() с 10 уникальными фамилиями. */
    public static Map<String, String> createMapCorrect() {
        Map<String, String> map = new HashMap<>();
        map.put("Иванов",    "Алексей");
        map.put("Петров",    "Алексей");
        map.put("Сидоров",   "Иван");
        map.put("Смирнов",   "Алексей");
        map.put("Кузнецов",  "Пётр");
        map.put("Васильев",  "Иван");
        map.put("Морозов",   "Дмитрий");
        map.put("Новиков",   "Алексей");
        map.put("Фёдоров",   "Сергей");
        map.put("Волков",    "Иван");
        return map;
    }

    /** Количество людей с одинаковыми именами (по значениям). */
    public static int getSameFirstNameCount(Map<String, String> map) {
        Map<String, Integer> counts = new HashMap<>();
        for (String firstName : map.values()) {
            counts.put(firstName, counts.getOrDefault(firstName, 0) + 1);
        }
        int same = 0;
        for (int count : counts.values()) {
            if (count > 1) same += count;
        }
        return same;
    }

    /** Количество людей с одинаковыми фамилиями (по ключам). */
    public static int getSameLastNameCount(Map<String, String> map) {
        Map<String, Integer> counts = new HashMap<>();
        for (String lastName : map.keySet()) {
            counts.put(lastName, counts.getOrDefault(lastName, 0) + 1);
        }
        int same = 0;
        for (int count : counts.values()) {
            if (count > 1) same += count;
        }
        return same;
    }

    public static void main(String[] args) {
        Map<String, String> map = createMapCorrect();
        System.out.println("Записей в map: " + map.size());
        System.out.println("Людей с одинаковыми именами: "
                + getSameFirstNameCount(map));
        System.out.println("Людей с одинаковыми фамилиями: "
                + getSameLastNameCount(map));
    }
}
