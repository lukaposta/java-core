package expensetracker;

import expensetracker.model.Category;
import expensetracker.model.Expense;
import expensetracker.service.ExpenseManager;
import expensetracker.storage.ExpenseFileStorage;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.TreeMap;

public class ExpenseTrackerApp {
    public static void main(String[] args) {
        ExpenseManager manager = new ExpenseManager();
        ExpenseFileStorage storage = new ExpenseFileStorage();
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                printMenu();
                if (!scanner.hasNextLine()) {
                    return;
                }

                String choice = scanner.nextLine().strip();
                switch (choice) {
                    case "0" -> {
                        System.out.println("Goodbye!");
                        return;
                    }
                    case "1" -> handleAddExpense(scanner, manager);
                    case "2" -> printExpenses(manager.getAllExpenses());
                    case "3" -> handleDeleteExpense(scanner, manager);
                    case "4" -> handleSpendingSummary(manager);
                    case "5" -> handleSaveExpenses(manager, storage);
                    case "6" -> handleLoadExpenses(manager, storage);
                    default -> System.out.println("Invalid option.");
                }
                System.out.println();
            }
        }
    }

    private static void printMenu() {
        System.out.print("""
                ========== EXPENSE TRACKER ==========

                1. Add expense
                2. View all expenses
                3. Delete expense
                4. View spending summary
                5. Save expenses to file
                6. Load expenses from file
                0. Exit

                """);
        System.out.print("Choose an option: ");
    }

    private static void handleAddExpense(Scanner scanner, ExpenseManager manager) {
        try {
            System.out.print("Description: ");
            String description = scanner.nextLine();

            System.out.print("Amount: ");
            BigDecimal amount = new BigDecimal(scanner.nextLine().strip());

            System.out.print("Category (FOOD, TRANSPORT, HOUSING, ENTERTAINMENT, HEALTH, OTHER): ");
            String categoryInput = scanner.nextLine().strip().toUpperCase(Locale.ROOT);
            Category category;
            try {
                category = Category.valueOf(categoryInput);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid category. Choose one of the listed categories.");
                return;
            }

            System.out.print("Date (yyyy-MM-dd): ");
            LocalDate date = LocalDate.parse(scanner.nextLine().strip());

            Expense expense = manager.addExpense(description, amount, category, date);
            System.out.println("Expense added successfully! ID: " + expense.id());
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount. Enter a number such as 2.50.");
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Enter a valid date in yyyy-MM-dd format.");
        } catch (IllegalArgumentException e) {
            System.out.println("Could not add expense: " + e.getMessage());
        } catch (NoSuchElementException e) {
            System.out.println("Input ended before the expense was added.");
        }
    }

    private static void handleDeleteExpense(Scanner scanner, ExpenseManager manager) {
        System.out.print("Expense ID: ");
        if (!scanner.hasNextLine()) {
            return;
        }

        try {
            int id = Integer.parseInt(scanner.nextLine().strip());
            boolean deleted = manager.deleteExpense(id);
            System.out.println(deleted ? "Expense deleted successfully." : "Expense not found.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid expense ID. Enter a whole number.");
        }
    }

    private static void handleSpendingSummary(ExpenseManager manager) {
        BigDecimal total = manager.getTotalAmount();
        System.out.println();
        System.out.println("========== SPENDING SUMMARY ==========");
        System.out.println();
        System.out.println("Total spending: " + total.toPlainString());
        System.out.println();

        Map<Category, BigDecimal> totals = new TreeMap<>(manager.getTotalsByCategory());
        if (totals.isEmpty()) {
            System.out.println("No expenses to summarize.");
            return;
        }

        System.out.println("Spending by category:");
        for (Map.Entry<Category, BigDecimal> entry : totals.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue().toPlainString());
        }
    }

    private static void handleSaveExpenses(ExpenseManager manager, ExpenseFileStorage storage) {
        Path path = Path.of("expenses.txt");
        try {
            storage.save(path, manager.getAllExpenses());
            System.out.println("Expenses saved successfully.");
        } catch (IOException e) {
            System.out.println("Could not save expenses: " + e.getMessage());
        }
    }

    private static void handleLoadExpenses(ExpenseManager manager, ExpenseFileStorage storage) {
        Path path = Path.of("expenses.txt");
        try {
            List<Expense> loadedExpenses = storage.load(path);
            manager.replaceExpenses(loadedExpenses);
            System.out.println("Expenses loaded successfully.");
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Could not load expenses: " + e.getMessage());
        }
    }

    private static void printExpenses(List<Expense> expenses) {
        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }

        for (Expense expense : expenses) {
            System.out.printf("#%d | %s | %s | %s | %s%n",
                    expense.id(), expense.date(), expense.category(),
                    expense.amount().toPlainString(), expense.description());
        }
    }
}
