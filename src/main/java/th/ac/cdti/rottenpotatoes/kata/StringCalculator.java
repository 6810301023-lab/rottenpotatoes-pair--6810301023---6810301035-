package th.ac.cdti.rottenpotatoes.kata;

public final class StringCalculator {
    private StringCalculator() {
    }

    public static int add(String numbers) {
        if (numbers.isEmpty()) {
            return 0;
        }
        if (numbers.contains(",")) {
            String[] parts = numbers.split(",");
            return Integer.parseInt(parts[0]) + Integer.parseInt(parts[1]);
        }
                return Integer.parseInt(numbers);
    }
 }