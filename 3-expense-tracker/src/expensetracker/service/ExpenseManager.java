package expensetracker.service;

import expensetracker.model.Category;
import expensetracker.model.Expense;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ExpenseManager {
    private Map<Integer, Expense> expenses = new LinkedHashMap<>();
    private int lastExpenseId;

    public Expense addExpense(String description, BigDecimal amount, Category category, LocalDate date) {
        int id = Math.incrementExact(lastExpenseId);
        Expense expense = new Expense(id, description, amount, category, date);
        expenses.put(id, expense);
        lastExpenseId = id;
        return expense;
    }

    public List<Expense> getAllExpenses() {
        return List.copyOf(expenses.values());
    }

    public void replaceExpenses(List<Expense> loadedExpenses) {
        if (loadedExpenses == null) {
            throw new IllegalArgumentException("Loaded expenses are required.");
        }

        Map<Integer, Expense> replacement = new LinkedHashMap<>();
        int maxId = 0;
        for (Expense expense : loadedExpenses) {
            if (expense == null) {
                throw new IllegalArgumentException("Loaded expenses must not contain null entries.");
            }
            int id = expense.id();
            if (replacement.putIfAbsent(id, expense) != null) {
                throw new IllegalArgumentException("Duplicate expense ID: " + id);
            }
            maxId = Math.max(maxId, id);
        }

        expenses = replacement;
        lastExpenseId = maxId;
    }

    public boolean deleteExpense(int id) {
        return expenses.remove(id) != null;
    }

    public BigDecimal getTotalAmount() {
        return expenses.values().stream()
                .map(Expense::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<Category, BigDecimal> getTotalsByCategory() {
        return expenses.values().stream()
                .collect(Collectors.groupingBy(
                        Expense::category,
                        Collectors.reducing(BigDecimal.ZERO, Expense::amount, BigDecimal::add)
                ));
    }
}
