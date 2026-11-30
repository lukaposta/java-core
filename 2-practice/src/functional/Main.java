package functional;

import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {

        Calculator addition = (a, b) -> a + b;
        Calculator subtraction = (a, b) -> a - b;
        Calculator multiplication = (a, b) -> a * b;

        System.out.println(addition.calculate(10, 5));
        System.out.println(subtraction.calculate(10, 5));
        System.out.println(multiplication.calculate(10, 5));

        // PREDICATE

        Predicate<Integer> isEven = number -> number % 2 == 0;
        Predicate<String> isLong = text -> text.length() > 5;
        Predicate<Integer> isAdult = age -> age >= 18;

        System.out.println(isEven.test(10));
        System.out.println(isEven.test(7));

        System.out.println(isLong.test("Java"));
        System.out.println(isLong.test("Programming"));

        System.out.println(isAdult.test(20));
        System.out.println(isAdult.test(16));

        // FUNCTION

        Function<Integer, Integer> square = number -> number * number;
        Function<String, String> toUpperCase = text -> text.toUpperCase();
        Function<String, Integer> countCharacters = text -> text.length();

        System.out.println(square.apply(5));
        System.out.println(toUpperCase.apply("java"));
        System.out.println(countCharacters.apply("Backend"));

        // CONSUMER

        Consumer<String> printUppercase = text -> System.out.println(text.toUpperCase());
        Consumer<Integer> printSquare = number -> System.out.println(number*number);

        printUppercase.accept("java backend");
        printSquare.accept(7);

        // SUPPLIER

        Random random = new Random();
        Supplier<Integer> rollDice = () -> random.nextInt(6) + 1;

        System.out.println(rollDice.get());
        System.out.println(rollDice.get());
        System.out.println(rollDice.get());

        // EXAM SIMULATOR

        Supplier<Integer> generatePoints = () -> random.nextInt(101);
        Predicate<Integer> hasPassed = points -> points >= 50;
        Function<Integer, String> formatPoints = points -> "Ostvareno bodova: " + points;
        Consumer<String> printResult = text -> System.out.println(text);

        int points = generatePoints.get();

        printResult.accept(formatPoints.apply(points));
        printResult.accept("Rezultat: " + (hasPassed.test(points) ? "POLOŽIO" : "NIJE POLOŽIO"));

    }
}
