package eu.happycoders.random.mathrandom;

/**
 * Shows that one value of {@link Math#random()} always determines the state of the generator.
 *
 * <p>{@link MathRandomPredictor} knows the upper 26 bits of the 48-bit state and tries all 2^22
 * values of the lower bits. Two candidates differ by some d from 1 to 2^22 - 1; their successors
 * differ by MULTIPLIER * d modulo 2^48. Both successors can only yield the same 27 upper bits if
 * that difference is smaller than 2^21. The program computes the smallest difference over all d.
 */
public class MathRandomStateUniqueness {

  private static final long MULTIPLIER = 0x5DEECE66DL;
  private static final long MODULUS = 1L << 48;

  public static void main(String[] args) {
    long smallestDistance = Long.MAX_VALUE;
    for (long d = 1; d < 1L << 22; d++) {
      long difference = (MULTIPLIER * d) & (MODULUS - 1);
      long distance = Math.min(difference, MODULUS - difference);
      smallestDistance = Math.min(smallestDistance, distance);
    }

    System.out.printf("Smallest distance of two successors: %d%n", smallestDistance);
    System.out.printf("Needed for an ambiguous state:       < %d%n", 1L << 21);
  }
}
