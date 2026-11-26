package ua.lab.hierarchy;

/**
 * Фабрика співробітників (статичний фабричний метод).
 * Параметр extra залежить від типу: DEVELOPER — понаднормові години,
 * MANAGER — кількість підлеглих (ціле), INTERN — місяці стажування (ціле).
 */
public final class EmployeeFactory {

    private EmployeeFactory() {
    }

    public static Employee create(EmployeeType type, String name, double baseSalary, double extra) {
        if (type == null) {
            throw new IllegalArgumentException("Тип співробітника не вказано");
        }
        return switch (type) {
            case DEVELOPER -> new Developer(name, baseSalary, extra);
            case MANAGER -> new Manager(name, baseSalary, toInt(extra));
            case INTERN -> new Intern(name, baseSalary, toInt(extra));
        };
    }

    /** Створення з рядка формату «ТИП;ім'я;ставка;extra», напр. «developer;Олена;50000;10». */
    public static Employee createFromLine(String line) {
        if (line == null) {
            throw new IllegalArgumentException("Рядок не задано");
        }
        String[] parts = line.split(";", -1);
        if (parts.length != 4) {
            throw new IllegalArgumentException("Очікується 4 поля через «;», отримано " + parts.length + ": " + line);
        }
        try {
            return create(EmployeeType.parse(parts[0]), parts[1].trim(), parse(parts[2]), parse(parts[3]));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Некоректне число у рядку: " + line, e);
        }
    }

    private static double parse(String s) {
        return Double.parseDouble(s.trim().replace(',', '.'));
    }

    private static int toInt(double value) {
        if (value != Math.rint(value)) {
            throw new IllegalArgumentException("Очікується ціле число, отримано " + value);
        }
        return (int) value;
    }
}
