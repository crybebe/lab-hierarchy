package ua.lab.hierarchy;

/**
 * Стажист: фіксована стипендія, працює обмежений термін (1-12 місяців).
 * Перевизначає метод за замовчуванням annualPay(): стажист отримує виплати
 * лише за місяці стажування, а не за 12 місяців.
 */
public class Intern extends Employee {

    private final int internshipMonths;

    public Intern(String name, double stipend, int internshipMonths) {
        super(name, stipend);
        if (internshipMonths < 1 || internshipMonths > 12) {
            throw new IllegalArgumentException("Тривалість стажування має бути від 1 до 12 місяців: " + internshipMonths);
        }
        this.internshipMonths = internshipMonths;
    }

    @Override
    public String role() {
        return "Стажист";
    }

    @Override
    public double monthlyPay() {
        return getBaseSalary();
    }

    /** Перевизначення default-методу інтерфейсу Payable. */
    @Override
    public double annualPay() {
        return monthlyPay() * internshipMonths;
    }
}
