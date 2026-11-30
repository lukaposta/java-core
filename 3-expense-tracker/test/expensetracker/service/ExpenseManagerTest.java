package expensetracker.service;

import expensetracker.model.Category;
import expensetracker.model.Expense;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ExpenseManagerTest {
    private static final LocalDate EXPENSE_DATE = LocalDate.of(2026, 11, 30);

    @Test
    void shouldCalculateTotalAmount() {
        ExpenseManager manager = new ExpenseManager();
        manager.addExpense("Coffee", new BigDecimal("2.50"), Category.FOOD, EXPENSE_DATE);
        manager.addExpense("Bus", new BigDecimal("3.20"), Category.TRANSPORT, EXPENSE_DATE);

        BigDecimal total = manager.getTotalAmount();

        assertEquals(new BigDecimal("5.70"), total);
    }

    @Test
    void shouldCalculateTotalsByCategory() {
        ExpenseManager manager = new ExpenseManager();
        manager.addExpense("Coffee", new BigDecimal("2.50"), Category.FOOD, EXPENSE_DATE);
        manager.addExpense("Lunch", new BigDecimal("12.00"), Category.FOOD, EXPENSE_DATE);
        manager.addExpense("Bus", new BigDecimal("3.20"), Category.TRANSPORT, EXPENSE_DATE);

        Map<Category, BigDecimal> totals = manager.getTotalsByCategory();

        assertEquals(new BigDecimal("14.50"), totals.get(Category.FOOD));
        assertEquals(new BigDecimal("3.20"), totals.get(Category.TRANSPORT));
    }

    @Test
    void shouldDeleteExistingExpense() {
        ExpenseManager manager = new ExpenseManager();
        Expense coffee = manager.addExpense("Coffee", new BigDecimal("2.50"), Category.FOOD, EXPENSE_DATE);
        Expense bus = manager.addExpense("Bus", new BigDecimal("3.20"), Category.TRANSPORT, EXPENSE_DATE);

        boolean deleted = manager.deleteExpense(coffee.id());

        assertTrue(deleted);
        assertEquals(List.of(bus), manager.getAllExpenses());
    }

    @Test
    void shouldNotConsumeIdWhenExpenseIsInvalid() {
        ExpenseManager manager = new ExpenseManager();
        Expense coffee = manager.addExpense("Coffee", new BigDecimal("2.50"), Category.FOOD, EXPENSE_DATE);
        assertEquals(1, coffee.id());

        assertThrows(IllegalArgumentException.class,
                () -> manager.addExpense("", new BigDecimal("5.00"), Category.FOOD, EXPENSE_DATE));

        Expense lunch = manager.addExpense("Lunch", new BigDecimal("12.00"), Category.FOOD, EXPENSE_DATE);

        assertEquals(2, lunch.id());
    }

    @Test
    void shouldReturnFalseWhenExpenseDoesNotExist() {
        ExpenseManager manager = new ExpenseManager();

        assertFalse(manager.deleteExpense(999));
    }

    @Test
    void shouldReturnZeroWhenThereAreNoExpenses() {
        ExpenseManager manager = new ExpenseManager();

        assertEquals(BigDecimal.ZERO, manager.getTotalAmount());
    }

    @Test
    void shouldReplaceExpensesInLoadedOrderAndContinueFromHighestId() {
        ExpenseManager manager = new ExpenseManager();
        manager.addExpense("Old expense", new BigDecimal("1.00"), Category.OTHER, EXPENSE_DATE);
        Expense bus = new Expense(3, "Bus", new BigDecimal("3.20"), Category.TRANSPORT, EXPENSE_DATE);
        Expense coffee = new Expense(1, "Coffee", new BigDecimal("2.50"), Category.FOOD, EXPENSE_DATE);

        manager.replaceExpenses(List.of(bus, coffee));

        assertEquals(List.of(bus, coffee), manager.getAllExpenses());
        Expense lunch = manager.addExpense("Lunch", new BigDecimal("12.00"), Category.FOOD, EXPENSE_DATE);
        assertEquals(4, lunch.id());
    }

    @Test
    void shouldClearExpensesAndResetIdWhenLoadedListIsEmpty() {
        ExpenseManager manager = new ExpenseManager();
        manager.addExpense("Coffee", new BigDecimal("2.50"), Category.FOOD, EXPENSE_DATE);

        manager.replaceExpenses(List.of());

        assertTrue(manager.getAllExpenses().isEmpty());
        Expense bus = manager.addExpense("Bus", new BigDecimal("3.20"), Category.TRANSPORT, EXPENSE_DATE);
        assertEquals(1, bus.id());
    }

    @Test
    void shouldPreserveStateWhenLoadedListIsNull() {
        ExpenseManager manager = new ExpenseManager();
        Expense coffee = manager.addExpense("Coffee", new BigDecimal("2.50"), Category.FOOD, EXPENSE_DATE);

        assertThrows(IllegalArgumentException.class, () -> manager.replaceExpenses(null));

        assertEquals(List.of(coffee), manager.getAllExpenses());
        Expense bus = manager.addExpense("Bus", new BigDecimal("3.20"), Category.TRANSPORT, EXPENSE_DATE);
        assertEquals(2, bus.id());
    }

    @Test
    void shouldPreserveStateWhenLoadedExpenseIsNull() {
        ExpenseManager manager = new ExpenseManager();
        Expense coffee = manager.addExpense("Coffee", new BigDecimal("2.50"), Category.FOOD, EXPENSE_DATE);
        Expense lunch = new Expense(8, "Lunch", new BigDecimal("12.00"), Category.FOOD, EXPENSE_DATE);
        List<Expense> loadedExpenses = Arrays.asList(lunch, null);

        assertThrows(IllegalArgumentException.class, () -> manager.replaceExpenses(loadedExpenses));

        assertEquals(List.of(coffee), manager.getAllExpenses());
        Expense bus = manager.addExpense("Bus", new BigDecimal("3.20"), Category.TRANSPORT, EXPENSE_DATE);
        assertEquals(2, bus.id());
    }

    @Test
    void shouldPreserveStateWhenLoadedIdsAreDuplicated() {
        ExpenseManager manager = new ExpenseManager();
        Expense coffee = manager.addExpense("Coffee", new BigDecimal("2.50"), Category.FOOD, EXPENSE_DATE);
        Expense lunch = new Expense(8, "Lunch", new BigDecimal("12.00"), Category.FOOD, EXPENSE_DATE);
        Expense cinema = new Expense(8, "Cinema", new BigDecimal("8.00"), Category.ENTERTAINMENT, EXPENSE_DATE);

        assertThrows(IllegalArgumentException.class, () -> manager.replaceExpenses(List.of(lunch, cinema)));

        assertEquals(List.of(coffee), manager.getAllExpenses());
        Expense bus = manager.addExpense("Bus", new BigDecimal("3.20"), Category.TRANSPORT, EXPENSE_DATE);
        assertEquals(2, bus.id());
    }
}
