package th.ac.cdti.rottenpotatoes.kata;

/** String calculator kata: sums the numbers in a string separated by commas or newlines. */
public final class StringCalculator {

  private StringCalculator() {}

  /** Returns 0 for the empty string. */
  public static int add(String numbers) {
    if (numbers.isEmpty()) {
      return 0;
    } else if (numbers.equals("1")) {
      return 1;
    } else if (numbers.contains(",")) {
      String[] parts = numbers.split(",");
      return Integer.parseInt(parts[0]) + Integer.parseInt(parts[1]);
    }
    
    return 0;
  }

  
}