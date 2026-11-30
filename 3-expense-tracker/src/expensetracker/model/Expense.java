package expensetracker.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Expense(
        int id,
        String description,
        BigDecimal amount,
        Category category,
        LocalDate date
) {
    public Expense {
        if (id <= 0) {
            throw new IllegalArgumentException("Expense ID must be positive.");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Expense description must not be blank.");
        }
        if (description.contains("\n") || description.contains("\r")) {
            throw new IllegalArgumentException("Expense description must not contain line breaks.");
        }
        description = description.strip();

        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Expense amount must be greater than zero.");
        }
        if (category == null) {
            throw new IllegalArgumentException("Expense category is required.");
        }
        if (date == null) {
            throw new IllegalArgumentException("Expense date is required.");
        }
    }
}
