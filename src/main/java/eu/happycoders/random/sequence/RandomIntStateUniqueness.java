package eu.happycoders.random.sequence;

/**
 * Shows that two consecutive values of {@link java.util.Random#nextInt()} always determine the
 * state of the generator.
 *
 * <p>The first value reveals the upper 32 bits of the 48-bit state. Two candidates for the state
 * differ by some d from 1 to 2^16 - 1; their successors differ by MULTIPLIER * d modulo 2^48. Both
 * successors can only yield the same second value if that difference is smaller than 2^16. The
 * program computes the smallest difference over all d.
 */
public class RandomIntStateUniqueness {

  private static final long MULTIPLIER = 0x5DEECE66DL;
  private static final long MODULUS = 1L << 48;

  public static void main(String[] args) {
    long smallestDistance = Long.MAX_VALUE;
    for (long d = 1; d < 1L << 16; d++) {
      long difference = (MULTIPLIER * d) & (MODULUS - 1);
      long distance = Math.min(difference, MODULUS - difference);
      smallestDistance = Math.min(smallestDistance, distance);
    }

    System.out.printf("Smallest distance of two successors: %d%n", smallestDistance);
    System.out.printf("Needed for an ambiguous state:       < %d%n", 1L << 16);
  }
}
