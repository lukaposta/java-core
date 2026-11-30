package money;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class BigDecimalDemo {
    public static void main(String[] args) {
        BigDecimal keyboardPrice = new BigDecimal("49.99");
        BigDecimal mousePrice = new BigDecimal("24.50");
        BigDecimal discount = new BigDecimal("10.00");

        BigDecimal keyboardTotal = keyboardPrice.multiply(BigDecimal.valueOf(2));
        BigDecimal subtotal = keyboardTotal.add(mousePrice);
        BigDecimal finalTotal = subtotal.subtract(discount);

        System.out.println("Tipkovnice: " + keyboardTotal + " EUR");
        System.out.println("Ukupno prije popusta: " + subtotal + " EUR");
        System.out.println("Popust: " + discount + " EUR");
        System.out.println("Za platiti: " + finalTotal + " EUR");

        BigDecimal bill = new BigDecimal("125.50");
        BigDecimal numberOfPeople = BigDecimal.valueOf(4);

        BigDecimal perPerson = bill.divide(numberOfPeople, 2, RoundingMode.HALF_UP);
        BigDecimal collectedTotal = perPerson.multiply(numberOfPeople);

        System.out.println("Svaka osoba plaća: " + perPerson + " EUR");
        System.out.println("Ukupno prikupljeno: " + collectedTotal + " EUR");

        BigDecimal balance = new BigDecimal("150.00");
        BigDecimal orderTotal = new BigDecimal("125.50");

        if (balance.compareTo(orderTotal) >= 0) {
            System.out.println("Plaćanje uspješno!");
            balance = balance.subtract(orderTotal);
            System.out.println("Preostalo stanje: " + balance + " EUR");
        } else {
            System.out.println("Nedovoljno sredstava!");
        }
    }
}
