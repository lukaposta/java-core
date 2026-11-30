package expensetracker.storage;

import expensetracker.model.Category;
import expensetracker.model.Expense;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class ExpenseFileStorage {
    public void save(Path path, List<Expense> expenses) throws IOException {
        List<String> lines = new ArrayList<>(expenses.size());
        for (Expense expense : expenses) {
            String line = String.join("|",
                    Integer.toString(expense.id()),
                    expense.date().toString(),
                    expense.category().name(),
                    expense.amount().toPlainString(),
                    expense.description());
            lines.add(line);
        }
        Files.write(path, lines, StandardCharsets.UTF_8);
    }

    public List<Expense> load(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        List<Expense> expenses = new ArrayList<>(lines.size());
        for (int i = 0; i < lines.size(); i++) {
            try {
                String[] fields = lines.get(i).split("\\|", 5);
                if (fields.length != 5) {
                    throw new IllegalArgumentException(
                            "Expected 5 fields in an expense row, found " + fields.length + ".");
                }

                int id = Integer.parseInt(fields[0]);
                LocalDate date = LocalDate.parse(fields[1]);
                Category category = Category.valueOf(fields[2]);
                BigDecimal amount = new BigDecimal(fields[3]);
                String description = fields[4];
                expenses.add(new Expense(id, description, amount, category, date));
            } catch (IllegalArgumentException | DateTimeParseException e) {
                throw new IllegalArgumentException(
                        "Invalid expense data at line " + (i + 1) + ": " + e.getMessage(), e);
            }
        }
        return expenses;
    }
}
