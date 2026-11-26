package ua.lab.hierarchy;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class HierarchyTest {

    private static final double DELTA = 1e-9;

    // ---- фабрика ----
    @Test
    void factoryCreatesCorrectSubclassForEachType() {
        assertInstanceOf(Developer.class, EmployeeFactory.create(EmployeeType.DEVELOPER, "A", 1000, 0));
        assertInstanceOf(Manager.class, EmployeeFactory.create(EmployeeType.MANAGER, "A", 1000, 2));
        assertInstanceOf(Intern.class, EmployeeFactory.create(EmployeeType.INTERN, "A", 1000, 3));
    }

    @Test
    void factoryRejectsNullType() {
        assertThrows(IllegalArgumentException.class, () -> EmployeeFactory.create(null, "A", 1000, 0));
    }

    @Test
    void factoryRejectsNegativeSalaryAndBlankName() {
        assertThrows(IllegalArgumentException.class, () -> EmployeeFactory.create(EmployeeType.DEVELOPER, "A", -1, 0));
        assertThrows(IllegalArgumentException.class, () -> EmployeeFactory.create(EmployeeType.DEVELOPER, "  ", 1000, 0));
    }

    @Test
    void factoryRejectsFractionalIntegerParameter() {
        assertThrows(IllegalArgumentException.class, () -> EmployeeFactory.create(EmployeeType.MANAGER, "A", 1000, 2.5));
    }

    @Test
    void createFromLineParsesAllFieldsCaseInsensitively() {
        Employee e = EmployeeFactory.createFromLine("Manager; Марія ;30000;4");
        assertInstanceOf(Manager.class, e);
        assertEquals("Марія", e.getName());
        assertEquals(32000.0, e.monthlyPay(), DELTA);
    }

    @Test
    void createFromLineAcceptsCommaDecimalSeparator() {
        Employee e = EmployeeFactory.createFromLine("developer;Олена;16000,50;0");
        assertEquals(16000.5, e.monthlyPay(), DELTA);
    }

    @Test
    void createFromLineRejectsMalformedInput() {
        assertThrows(IllegalArgumentException.class, () -> EmployeeFactory.createFromLine(null));
        assertThrows(IllegalArgumentException.class, () -> EmployeeFactory.createFromLine("developer;A;1000"));
        assertThrows(IllegalArgumentException.class, () -> EmployeeFactory.createFromLine("boss;A;1000;1"));
        assertThrows(IllegalArgumentException.class, () -> EmployeeFactory.createFromLine("developer;A;abc;1"));
    }

    // ---- поліморфна поведінка ----
    @Test
    void developerPayIncludesOvertime() {
        // 16000 / 160 = 100 за годину; 10 год * 100 * 1.5 = 1500
        assertEquals(17500.0, new Developer("A", 16000, 10).monthlyPay(), DELTA);
    }

    @Test
    void managerPayIncludesTeamBonus() {
        assertEquals(32000.0, new Manager("A", 30000, 4).monthlyPay(), DELTA);
    }

    @Test
    void polymorphicTotalOverBaseTypeCollection() {
        List<Employee> staff = List.of(
                new Developer("A", 16000, 10),   // 17500
                new Manager("B", 30000, 4),      // 32000
                new Intern("C", 8000, 6));       // 8000
        assertEquals(57500.0, Payroll.totalMonthly(staff), DELTA);
    }

    @Test
    void roleAndPayslipAreResolvedPolymorphically() {
        List<Employee> staff = List.of(new Developer("A", 1000, 0), new Manager("B", 1000, 0), new Intern("C", 1000, 1));
        assertEquals(List.of("Розробник", "Менеджер", "Стажист"), staff.stream().map(Employee::role).toList());
        assertTrue(staff.get(2).payslip().contains("Стажист"));
    }

    // ---- default-метод та перевизначення ----
    @Test
    void defaultAnnualPayIsTwelveMonthlyPayments() {
        assertEquals(240000.0, new Developer("A", 20000, 0).annualPay(), DELTA);
        assertEquals(12 * 32000.0, new Manager("B", 30000, 4).annualPay(), DELTA);
    }

    @Test
    void internOverridesAnnualPay() {
        Intern intern = new Intern("A", 8000, 6);
        assertEquals(48000.0, intern.annualPay(), DELTA);
        assertNotEquals(intern.monthlyPay() * 12, intern.annualPay());
    }

    // ---- граничні випадки ----
    @Test
    void zeroSalaryIsAllowed() {
        assertEquals(0.0, new Developer("A", 0, 0).monthlyPay(), DELTA);
    }

    @Test
    void internMonthsBoundaries() {
        assertEquals(1000.0, new Intern("A", 1000, 1).annualPay(), DELTA);
        assertEquals(12000.0, new Intern("A", 1000, 12).annualPay(), DELTA);
        assertThrows(IllegalArgumentException.class, () -> new Intern("A", 1000, 0));
        assertThrows(IllegalArgumentException.class, () -> new Intern("A", 1000, 13));
    }

    @Test
    void emptyCollectionGivesZeroTotalAndNoHighestPaid() {
        assertEquals(0.0, Payroll.totalMonthly(List.<Employee>of()), DELTA);
        assertTrue(Payroll.highestPaid(List.<Employee>of()).isEmpty());
    }

    @Test
    void highestPaidReturnsEmployeeWithMaxMonthlyPay() {
        Employee best = Payroll.highestPaid(List.of(new Intern("A", 5000, 3), new Manager("B", 30000, 0))).orElseThrow();
        assertEquals("B", best.getName());
    }

    @Test
    void employeeTypeParseHandlesCaseAndUnknown() {
        assertEquals(EmployeeType.INTERN, EmployeeType.parse(" intern "));
        assertThrows(IllegalArgumentException.class, () -> EmployeeType.parse("boss"));
        assertThrows(IllegalArgumentException.class, () -> EmployeeType.parse(null));
    }
}
