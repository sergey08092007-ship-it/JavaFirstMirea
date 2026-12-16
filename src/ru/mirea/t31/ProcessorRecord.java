package ru.mirea.t31;

/**
 * Практическая работа №31.
 * Запись таблицы микропроцессоров:
 * ключ, название, тактовая частота, кеш, частота шины, SPECint, SPECfp.
 */
public class ProcessorRecord {
    public int key;            // ключ записи (натуральное число)
    public String name;        // название процессора (до 30 символов, без запятых)
    public double clock;       // тактовая частота, ГГц
    public int cache;          // размер кеш-памяти, Кб
    public double bus;         // частота системной шины, ГГц
    public int specInt;        // результат теста SPECint
    public int specFp;         // результат теста SPECfp

    public ProcessorRecord(int key, String name, double clock,
                           int cache, double bus, int specInt, int specFp) {
        this.key = key;
        this.name = name;
        this.clock = clock;
        this.cache = cache;
        this.bus = bus;
        this.specInt = specInt;
        this.specFp = specFp;
    }

    /** Строка для файла PROCS.TXT (формат из PDF). */
    @Override
    public String toString() {
        return key + ", " + name + ", " + clock + ", " + cache
                + ", " + bus + ", " + specInt + ", " + specFp;
    }
}
