package ua.lab.hierarchy;

/** Менеджер: ставка + надбавка за кожного підлеглого. */
public class Manager extends Employee {

    private static final double BONUS_PER_SUBORDINATE = 500.0;

    private final int teamSize;

    public Manager(String name, double baseSalary, int teamSize) {
        super(name, baseSalary);
        if (teamSize < 0) {
            throw new IllegalArgumentException("Розмір команди не може бути від'ємним");
        }
        this.teamSize = teamSize;
    }

    @Override
    public String role() {
        return "Менеджер";
    }

    @Override
    public double monthlyPay() {
        return getBaseSalary() + teamSize * BONUS_PER_SUBORDINATE;
    }
}
