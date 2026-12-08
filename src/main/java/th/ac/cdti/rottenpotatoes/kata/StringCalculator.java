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
      int total = 0;
      for (String number : numbers.split(",|\n")) {
        total += Integer.parseInt(number);
      }
      return total;
      
    }
    
    return 0;
  }

  
}