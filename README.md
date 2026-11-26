# Лабораторна робота: ієрархії типів, абстрактні класи, інтерфейси та фабрика

Java 17, Maven, JUnit 5.

## Структура
- `Payable` — інтерфейс (abstract `monthlyPay()`, default `annualPay()`)
- `Employee` — абстрактний базовий клас; підкласи `Developer`, `Manager`, `Intern` (`Intern` перевизначає `annualPay()`)
- `EmployeeType`, `EmployeeFactory` — фабрика (`create`, `createFromLine`)
- `Payroll` — поліморфна обробка колекції
- `Main` — демонстрація; `HierarchyTest` — 18 модульних тестів
- `docs/` — UML-діаграми (PNG і PlantUML-джерела)

## Запуск
```
mvn compile exec:java -Dexec.mainClass=ua.lab.hierarchy.Main
mvn test
```

## UML
![class](docs/uml-class-diagram.png)
![factory](docs/uml-sequence-factory.png)
![polymorphism](docs/uml-sequence-polymorphism.png)
