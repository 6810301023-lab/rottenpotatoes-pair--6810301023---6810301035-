package th.ac.cdti.rottenpotatoes.kata;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/** String Calculator kata, built one rule at a time with TDD. */
public final class StringCalculator {
    private StringCalculator() {
    }

    /**
     * Adds the numbers in a string.
     *
     * @param numbers integers separated by commas or newlines, or an empty string
     * @return the sum of the numbers, or 0 when {@code numbers} is empty
     * @throws IllegalArgumentException if any number is negative; the message lists every
     *     negative number in input order, as in {@code negatives not allowed: -2, -3}
     */
    public static int add(String numbers) {
        if (numbers.isEmpty()) {
            return 0;
        }
        int sum = 0;
        List<Integer> negatives = new ArrayList<>();
        for (String part : numbers.split("[,\n]")) {
            int value = Integer.parseInt(part);
            if (value < 0) {
                negatives.add(value);
            }
            sum += value;
        }
        if (!negatives.isEmpty()) {
            throw new IllegalArgumentException("negatives not allowed: "
                    + negatives.stream().map(String::valueOf).collect(Collectors.joining(", ")));
        }
        return sum;
    }
}