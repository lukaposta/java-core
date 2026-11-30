package expensetracker.storage;

import expensetracker.model.Category;
import expensetracker.model.Expense;
import expensetracker.service.ExpenseManager;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ExpenseFileStorageTest {
    @TempDir
    Path tempDir;

    @Test
    void shouldSaveExpensesToFile() throws IOException {
        ExpenseFileStorage storage = new ExpenseFileStorage();
        Path file = tempDir.resolve("expenses.txt");
        LocalDate date = LocalDate.of(2026, 11, 30);
        Expense coffee = new Expense(1, "Coffee", new BigDecimal("2.50"), Category.FOOD, date);
        Expense bus = new Expense(3, "Bus", new BigDecimal("3.20"), Category.TRANSPORT, date);

        storage.save(file, List.of(coffee, bus));

        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        assertEquals(List.of(
                "1|2026-11-30|FOOD|2.50|Coffee",
                "3|2026-11-30|TRANSPORT|3.20|Bus"
        ), lines);
    }

    @Test
    void shouldPreserveExpensesAfterSavingAndLoading() throws IOException {
        ExpenseFileStorage storage = new ExpenseFileStorage();
        Path file = tempDir.resolve("expenses.txt");
        LocalDate date = LocalDate.of(2026, 11, 30);
        Expense coffee = new Expense(1, "Coffee | Milk", new BigDecimal("4.50"), Category.FOOD, date);
        Expense bus = new Expense(3, "Bus", new BigDecimal("3.20"), Category.TRANSPORT, date);
        List<Expense> originalExpenses = List.of(coffee, bus);

        storage.save(file, originalExpenses);
        List<Expense> loadedExpenses = storage.load(file);

        assertEquals(originalExpenses, loadedExpenses);
    }

    @Test
    void shouldRejectExpenseRowWithMissingFields() throws IOException {
        ExpenseFileStorage storage = new ExpenseFileStorage();
        Path file = tempDir.resolve("expenses.txt");
        Files.writeString(file, "1|2026-11-30|FOOD|2.50", StandardCharsets.UTF_8);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> storage.load(file));

        assertTrue(exception.getMessage().contains("line 1"));
        assertTrue(exception.getMessage().contains("Expected 5 fields"));
    }

    @Test
    void shouldLoadExpensesIntoManagerAndPreserveIds() throws IOException {
        ExpenseFileStorage storage = new ExpenseFileStorage();
        ExpenseManager manager = new ExpenseManager();
        Path file = tempDir.resolve("expenses.txt");
        LocalDate date = LocalDate.of(2026, 11, 30);
        Expense coffee = new Expense(1, "Coffee", new BigDecimal("2.50"), Category.FOOD, date);
        Expense bus = new Expense(3, "Bus", new BigDecimal("3.20"), Category.TRANSPORT, date);
        List<Expense> originalExpenses = List.of(coffee, bus);

        storage.save(file, originalExpenses);
        List<Expense> loadedExpenses = storage.load(file);
        manager.replaceExpenses(loadedExpenses);

        assertEquals(originalExpenses, manager.getAllExpenses());

        Expense lunch = manager.addExpense("Lunch", new BigDecimal("12.00"), Category.FOOD, date);
        assertEquals(4, lunch.id());
    }

    @Test
    void shouldPreserveManagerStateWhenFileIsInvalid() throws IOException {
        ExpenseFileStorage storage = new ExpenseFileStorage();
        ExpenseManager manager = new ExpenseManager();
        LocalDate date = LocalDate.of(2026, 11, 30);
        Expense coffee = manager.addExpense("Coffee", new BigDecimal("2.50"), Category.FOOD, date);
        assertEquals(1, coffee.id());

        Path file = tempDir.resolve("expenses.txt");
        String content = """
                5|2026-11-30|FOOD|12.00|Lunch
                6|2026-11-30|TRANSPORT|3.20|Bus
                7|INVALID-DATE|FOOD|5.00|Dinner
                """;
        Files.writeString(file, content, StandardCharsets.UTF_8);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            List<Expense> loadedExpenses = storage.load(file);
            manager.replaceExpenses(loadedExpenses);
        });

        assertTrue(exception.getMessage().contains("line 3"));
        assertInstanceOf(DateTimeParseException.class, exception.getCause());
        assertEquals(List.of(coffee), manager.getAllExpenses());

        Expense tea = manager.addExpense("Tea", new BigDecimal("2.00"), Category.FOOD, date);
        assertEquals(2, tea.id());
    }
}
