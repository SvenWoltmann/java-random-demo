package eu.happycoders.random.mathrandom;

import java.util.Locale;

/**
 * Predicts all following values of {@link Math#random()} from a single value.
 *
 * <p>{@code Math.random()} calls {@code nextDouble()} on a shared {@link java.util.Random}, which
 * takes 26 bits from one state and 27 bits from the next. The 26 bits are the upper bits of the
 * 48-bit state, so only its lower 22 bits are unknown: the program tries all 4,194,304 candidates
 * and keeps the one whose successor yields the other 27 bits.
 */
public class MathRandomPredictor {

  private static final long MULTIPLIER = 0x5DEECE66DL;
  private static final long ADDEND = 0xBL;
  private static final long MASK = (1L << 48) - 1;
  private static final double DOUBLE_UNIT = 0x1.0p-53;

  private long state;

  public MathRandomPredictor(double givenValue) {
    long bits = (long) (givenValue / DOUBLE_UNIT);
    long upperBits = bits >>> 27;
    long lowerBits = bits & ((1L << 27) - 1);

    for (long unknown = 0; unknown < 1L << 22; unknown++) {
      long firstState = upperBits << 22 | unknown;
      long secondState = nextState(firstState);
      if (secondState >>> 21 == lowerBits) {
        state = secondState;
        return;
      }
    }
    throw new IllegalArgumentException("Not a value of Math.random(): " + givenValue);
  }

  public double predictNext() {
    long firstState = nextState(state);
    long secondState = nextState(firstState);
    state = secondState;
    return ((firstState >>> 22 << 27) + (secondState >>> 21)) * DOUBLE_UNIT;
  }

  private static long nextState(long state) {
    return (state * MULTIPLIER + ADDEND) & MASK;
  }

  public static void main(String[] args) {
    double givenValue = Math.random();
    System.out.printf(Locale.US, "Given value:    %.17f%n%n", givenValue);

    MathRandomPredictor predictor = new MathRandomPredictor(givenValue);
    for (int i = 0; i < 5; i++) {
      double predicted = predictor.predictNext();
      double actual = Math.random();
      System.out.printf(Locale.US, "Predicted:      %.17f%n", predicted);
      System.out.printf(Locale.US, "Math.random():  %.17f%n%n", actual);
    }
  }
}
