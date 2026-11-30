package debugging;

public class DebugDemo {

    public static void main(String[] args) {
        double total = calculateTotal(20.0, 3);

        System.out.println("Ukupno: " + total);
    }

    private static double calculateTotal(double price, int quantity) {
        double subtotal = price * quantity;

        if (quantity >= 3) {
            return subtotal * 0.90;
        }

        return subtotal;
    }
}