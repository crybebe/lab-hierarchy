package ua.lab.hierarchy;

import java.util.List;
import java.util.function.Supplier;

public class Main {

    public static void main(String[] args) {
        List<Employee> staff = createStaff();
        demoPolymorphism(staff);
        demoDefaultMethod(staff);
        demoFactoryFromLines();
        demoErrors();
    }

    // ---------- Завдання 4: фабрика ----------
    static List<Employee> createStaff() {
        System.out.println("=== Створення через фабрику EmployeeFactory.create(...) ===");
        List<Employee> staff = List.of(
                EmployeeFactory.create(EmployeeType.DEVELOPER, "Олена", 50000, 10),
                EmployeeFactory.create(EmployeeType.DEVELOPER, "Максим", 42000, 0),
                EmployeeFactory.create(EmployeeType.MANAGER, "Марія", 60000, 5),
                EmployeeFactory.create(EmployeeType.MANAGER, "Дмитро", 55000, 0),
                EmployeeFactory.create(EmployeeType.INTERN, "Софія", 12000, 6),
                EmployeeFactory.create(EmployeeType.INTERN, "Тарас", 10000, 3));
        staff.forEach(e -> System.out.println("створено: " + e.getClass().getSimpleName() + " -> " + e));
        System.out.println();
        return staff;
    }

    // ---------- Завдання 2: поліморфізм ----------
    static void demoPolymorphism(List<Employee> staff) {
        System.out.println("=== Поліморфізм: обробка List<Employee> ===");
        for (Employee e : staff) {
            System.out.println(e.payslip());
        }
        System.out.printf("Разом на місяць: %.2f%n", Payroll.totalMonthly(staff));
        System.out.printf("Разом на рік:    %.2f%n", Payroll.totalAnnual(staff));
        Payroll.highestPaid(staff).ifPresent(e -> System.out.println("Найбільша виплата: " + e));
        System.out.println();
    }

    // ---------- Завдання 3: default-метод і його перевизначення ----------
    static void demoDefaultMethod(List<Employee> staff) {
        System.out.println("=== Метод за замовчуванням annualPay() та його перевизначення ===");
        for (Employee e : staff) {
            double byDefault = e.monthlyPay() * 12;
            double actual = e.annualPay();
            String mark = byDefault == actual ? "default" : "ПЕРЕВИЗНАЧЕНО";
            System.out.printf("%-10s %-8s monthly*12 = %10.2f | annualPay() = %10.2f | %s%n",
                    e.role(), e.getName(), byDefault, actual, mark);
        }
        System.out.println();
    }

    // ---------- Завдання 4: створення з рядків ----------
    static void demoFactoryFromLines() {
        System.out.println("=== Фабрика за параметрами: createFromLine(\"ТИП;ім'я;ставка;extra\") ===");
        for (String line : List.of("developer;Ірина;48000;8", "MANAGER;Петро;58000;3", "intern;Іван;9000;4")) {
            Employee e = EmployeeFactory.createFromLine(line);
            System.out.printf("\"%s\" -> %s (%s)%n", line, e, e.getClass().getSimpleName());
        }
        System.out.println();
    }

    // ---------- Граничні та помилкові випадки ----------
    static void demoErrors() {
        System.out.println("=== Некоректні параметри (очікувані помилки) ===");
        attempt("порожній тип", () -> EmployeeFactory.create(null, "А", 1000, 0));
        attempt("від'ємна ставка", () -> EmployeeFactory.create(EmployeeType.DEVELOPER, "А", -1, 0));
        attempt("порожнє ім'я", () -> EmployeeFactory.create(EmployeeType.MANAGER, " ", 1000, 1));
        attempt("дробова команда", () -> EmployeeFactory.create(EmployeeType.MANAGER, "А", 1000, 2.5));
        attempt("стажування 13 міс.", () -> EmployeeFactory.create(EmployeeType.INTERN, "А", 1000, 13));
        attempt("невідомий тип", () -> EmployeeFactory.createFromLine("boss;А;1000;1"));
        attempt("хибний формат рядка", () -> EmployeeFactory.createFromLine("developer;А;1000"));
    }

    private static void attempt(String label, Supplier<Employee> action) {
        try {
            System.out.println(label + ": створено " + action.get());
        } catch (IllegalArgumentException e) {
            System.out.println(label + " -> IllegalArgumentException: " + e.getMessage());
        }
    }
}
