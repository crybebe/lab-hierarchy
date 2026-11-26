package ua.lab.hierarchy;

/** Тип співробітника для фабрики. */
public enum EmployeeType {
    DEVELOPER, MANAGER, INTERN;

    /** Розбір типу з рядка без урахування регістру. */
    public static EmployeeType parse(String text) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Тип співробітника не вказано");
        }
        try {
            return valueOf(text.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Невідомий тип співробітника: " + text);
        }
    }
}
