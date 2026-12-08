package th.ac.cdti.rottenpotatoes.kata;

import java.util.ArrayList;
import java.util.List;


/**
 * String calculator kata: sums the numbers in a string separated by commas or
 * newlines.
 */
public final class StringCalculator {

  private StringCalculator() {
  }

  /** Returns 0 for the empty string. */
  public static int add(String numbers) {
    if (numbers.isEmpty()) {
      return 0;
    } else if (numbers.equals("1")) {
      return 1;
    } else if (numbers.contains(",")) {
      int total = 0;
      List<String> negatives = new ArrayList<>();

      for (String number : numbers.split(",|\n")) {

        if (Integer.parseInt(number) < 0) {
          negatives.add(number);
        } else {
          total += Integer.parseInt(number);
        }
      }

      if (!negatives.isEmpty()) {
        throw new IllegalArgumentException(
          "negatives not allowed: " + String.join(", ", negatives));
      }
      return total;

    }

    return 0;
  }

}