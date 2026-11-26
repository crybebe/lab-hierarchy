package ua.lab.hierarchy;

/** Розробник: ставка + оплата понаднормових годин (коефіцієнт 1.5). */
public class Developer extends Employee {

    private static final double WORK_HOURS_PER_MONTH = 160.0;
    private static final double OVERTIME_COEFFICIENT = 1.5;

    private final double overtimeHours;

    public Developer(String name, double baseSalary, double overtimeHours) {
        super(name, baseSalary);
        if (overtimeHours < 0) {
            throw new IllegalArgumentException("Понаднормові години не можуть бути від'ємними");
        }
        this.overtimeHours = overtimeHours;
    }

    @Override
    public String role() {
        return "Розробник";
    }

    @Override
    public double monthlyPay() {
        double hourly = getBaseSalary() / WORK_HOURS_PER_MONTH;
        return getBaseSalary() + overtimeHours * hourly * OVERTIME_COEFFICIENT;
    }
}
