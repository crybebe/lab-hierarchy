package ua.lab.hierarchy;

/** Абстрактний базовий клас ієрархії співробітників. */
public abstract class Employee implements Payable {

    private final String name;
    private final double baseSalary;

    protected Employee(String name, double baseSalary) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Ім'я не може бути порожнім");
        }
        if (baseSalary < 0 || Double.isNaN(baseSalary)) {
            throw new IllegalArgumentException("Базова ставка не може бути від'ємною: " + baseSalary);
        }
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public String getName() {
        return name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    /** Абстрактний метод: назва посади залежить від підкласу. */
    public abstract String role();

    /** Шаблонний метод: використовує абстрактні/перевизначені методи підкласів (поліморфізм). */
    public final String payslip() {
        return String.format("%-10s | %-8s | на місяць: %10.2f | на рік: %11.2f",
                role(), name, monthlyPay(), annualPay());
    }

    @Override
    public String toString() {
        return role() + " " + name;
    }
}
