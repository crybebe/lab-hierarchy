package ua.lab.hierarchy;

/** Інтерфейс ключової поведінки: те, за що можна нарахувати виплату. */
public interface Payable {

    /** Місячна виплата (абстрактний метод — реалізується в підкласах). */
    double monthlyPay();

    /** Метод за замовчуванням: річна виплата = 12 місячних. Підкласи можуть перевизначити. */
    default double annualPay() {
        return monthlyPay() * 12;
    }
}
