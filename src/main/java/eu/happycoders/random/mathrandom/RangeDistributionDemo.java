package eu.happycoders.random.mathrandom;

import java.util.function.IntSupplier;

/**
 * Counts how often each number comes up when a random number from a range is drawn ten million
 * times - with the correct formula and with four common mistakes.
 */
public class RangeDistributionDemo {

  private static final int NUMBER_OF_NUMBERS = 10_000_000;

  public static void main(String[] args) {
    count("(int) (Math.random() * 10) + 1", 1, 10, () -> (int) (Math.random() * 10) + 1);
    count("(int) Math.random() * 10 + 1", 1, 10, () -> (int) Math.random() * 10 + 1);
    count(
        "(int) Math.round(Math.random() * 9) + 1",
        1,
        10,
        () -> (int) Math.round(Math.random() * 9) + 1);
    count("(int) (Math.random() * 9) + 1", 1, 10, () -> (int) (Math.random() * 9) + 1);
    count("(int) (Math.random() * 11) - 5", -5, 5, () -> (int) (Math.random() * 11) - 5);
    count("(int) (Math.random() * 11 - 5)", -5, 5, () -> (int) (Math.random() * 11 - 5));
  }

  static void count(String expression, int min, int max, IntSupplier supplier) {
    int[] counts = new int[max - min + 1];
    for (int i = 0; i < NUMBER_OF_NUMBERS; i++) {
      counts[supplier.getAsInt() - min]++;
    }

    System.out.println(expression);
    for (int number = min; number <= max; number++) {
      System.out.printf("%3d: %8d%n", number, counts[number - min]);
    }
    System.out.println();
  }
}
