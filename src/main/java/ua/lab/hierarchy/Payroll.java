package ua.lab.hierarchy;

import java.util.Collection;
import java.util.Comparator;
import java.util.Optional;

/** Обробка колекції базового типу: працює з будь-якими підкласами через поліморфізм. */
public final class Payroll {

    private Payroll() {
    }

    public static double totalMonthly(Collection<? extends Payable> items) {
        return items.stream().mapToDouble(Payable::monthlyPay).sum();
    }

    public static double totalAnnual(Collection<? extends Payable> items) {
        return items.stream().mapToDouble(Payable::annualPay).sum();
    }

    public static Optional<Employee> highestPaid(Collection<? extends Employee> employees) {
        return employees.stream().map(e -> (Employee) e).max(Comparator.comparingDouble(Employee::monthlyPay));
    }
}
