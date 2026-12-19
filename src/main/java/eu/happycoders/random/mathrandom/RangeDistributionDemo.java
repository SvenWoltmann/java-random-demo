package eu.happycoders.random.mathrandom;

import java.util.Locale;
import java.util.function.IntSupplier;

/**
 * Counts how often each number comes up when a random number from 1 to 10 is drawn ten million
 * times - with the correct formula and with two common mistakes.
 */
public class RangeDistributionDemo {

  private static final int NUMBER_OF_NUMBERS = 10_000_000;

  public static void main(String[] args) {
    count("(int) (Math.random() * 10) + 1", () -> (int) (Math.random() * 10) + 1);
    count("(int) Math.round(Math.random() * 9) + 1", () -> (int) Math.round(Math.random() * 9) + 1);
    count("(int) Math.random() * 10 + 1", () -> (int) Math.random() * 10 + 1);
  }

  private static void count(String expression, IntSupplier supplier) {
    int[] counts = new int[11];
    for (int i = 0; i < NUMBER_OF_NUMBERS; i++) {
      counts[supplier.getAsInt()]++;
    }

    System.out.println(expression);
    for (int number = 1; number <= 10; number++) {
      System.out.printf(Locale.US, "%2d: %,10d%n", number, counts[number]);
    }
    System.out.println();
  }
}
