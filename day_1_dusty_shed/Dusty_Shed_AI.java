import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Dusty_Shed_AI {

  private static final String FILENAME = "input1.txt";
  private static final int TOP_N = 3;

  void main() {
    System.out.println(mostCommonMultiplied(FILENAME));
    System.out.println(leastCommonMultiplied(FILENAME));
  }

  static int mostCommonMultiplied(String filename) {
    return multiplyTopEntries(filename,
        Comparator.comparingInt(Map.Entry<Integer, Integer>::getValue)
            .reversed());
  }

  static int leastCommonMultiplied(String filename) {
    return multiplyTopEntries(filename,
        Comparator.comparingInt(Map.Entry<Integer, Integer>::getValue));
  }

  private static int multiplyTopEntries(
      String filename,
      Comparator<Map.Entry<Integer, Integer>> comparator) {

    Map<Integer, Integer> frequencies = new HashMap<>();

    try (Scanner scanner = new Scanner(new File(filename))) {
      while (scanner.hasNextInt()) {
        int value = scanner.nextInt();
        frequencies.merge(value, 1, Integer::sum);
      }
    } catch (FileNotFoundException e) {
      throw new RuntimeException("Input file not found: " + filename, e);
    }

    return frequencies.entrySet().stream()
        .sorted(comparator)
        .limit(TOP_N)
        .mapToInt(Map.Entry::getKey)
        .reduce(1, Math::multiplyExact);
  }
}
