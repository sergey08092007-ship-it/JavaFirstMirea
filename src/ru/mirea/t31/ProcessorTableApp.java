package ru.mirea.t31;

import java.io.*;
import java.util.*;

/**
 * Практическая работа №31.
 * Чтение PROCS.TXT, построение 2-3 дерева, обработка команд:
 *   L — печать дерева (вариант задан в TwoThreeTree.VARIANT)
 *   D n — удалить запись с ключом n
 *   A n — добавить запись с ключом n (поля запрашиваются у пользователя)
 *   S — записать все записи в PROCS.TXT
 *   E — выход
 */
public class ProcessorTableApp {

    private static final String FILE_NAME = "PROCS.TXT";

    public static void main(String[] args) {
        TwoThreeTree tree = new TwoThreeTree();

        // 1. Читаем файл и строим дерево
        loadFromFile(tree, FILE_NAME);

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("\nКоманда (L/D/A/S/E): ");
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) continue;
            char cmd = Character.toUpperCase(line.charAt(0));

            switch (cmd) {
                case 'L':
                    tree.print();
                    break;
                case 'D': {
                    int key = parseKey(line);
                    if (key < 0) { System.out.println("Неверный ключ"); break; }
                    if (tree.delete(key)) {
                        System.out.println("Запись с ключом " + key + " удалена.");
                    } else {
                        System.out.println("Записи с ключом " + key + " нет.");
                    }
                    break;
                }
                case 'A': {
                    int key = parseKey(line);
                    if (key < 0) { System.out.println("Неверный ключ"); break; }
                    if (tree.search(key) != null) {
                        System.out.println("Запись с ключом " + key + " уже есть.");
                        break;
                    }
                    ProcessorRecord rec = readRecordFromUser(scanner, key);
                    tree.insert(rec);
                    System.out.println("Запись добавлена.");
                    break;
                }
                case 'S':
                    saveToFile(tree, FILE_NAME);
                    System.out.println("Сохранено в " + FILE_NAME);
                    break;
                case 'E':
                    System.out.println("Выход.");
                    return;
                default:
                    System.out.println("Неизвестная команда.");
            }
        }
    }

    /** Извлечение ключа из строки "D 5" / "A 10". */
    private static int parseKey(String line) {
        String[] parts = line.split("\\s+");
        if (parts.length < 2) return -1;
        try {
            return Integer.parseInt(parts[1]);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /** Запрос полей записи у пользователя. */
    private static ProcessorRecord readRecordFromUser(Scanner sc, int key) {
        System.out.print("Название процессора: ");
        String name = sc.nextLine().trim();
        System.out.print("Тактовая частота (ГГц): ");
        double clock = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Размер кеш-памяти (Кб): ");
        int cache = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Частота системной шины (ГГц): ");
        double bus = Double.parseDouble(sc.nextLine().trim());
        System.out.print("SPECint: ");
        int si = Integer.parseInt(sc.nextLine().trim());
        System.out.print("SPECfp: ");
        int sf = Integer.parseInt(sc.nextLine().trim());
        return new ProcessorRecord(key, name, clock, cache, bus, si, sf);
    }

    /** Чтение файла PROCS.TXT и построение дерева. */
    private static void loadFromFile(TwoThreeTree tree, String fileName) {
        File f = new File(fileName);
        if (!f.exists()) {
            System.out.println("Файл " + fileName + " не найден — дерево пустое.");
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] p = line.split(",");
                if (p.length < 7) continue;
                int key = Integer.parseInt(p[0].trim());
                String name = p[1].trim();
                double clock = Double.parseDouble(p[2].trim());
                int cache = Integer.parseInt(p[3].trim());
                double bus = Double.parseDouble(p[4].trim());
                int si = Integer.parseInt(p[5].trim());
                int sf = Integer.parseInt(p[6].trim());
                tree.insert(new ProcessorRecord(key, name, clock, cache, bus, si, sf));
            }
        } catch (IOException e) {
            System.out.println("Ошибка чтения: " + e.getMessage());
        }
    }

    /** Запись всех записей дерева в файл. */
    private static void saveToFile(TwoThreeTree tree, String fileName) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            for (ProcessorRecord r : tree.allRecords()) {
                pw.println(r.toString());
            }
        } catch (IOException e) {
            System.out.println("Ошибка записи: " + e.getMessage());
        }
    }
}
