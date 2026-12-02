import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class FulminatingFarmland {
  static String colors = "roygbv";
  static String filename = "input.txt";
  static Map<Character, Integer> map = new HashMap<>();

  void main() {
    try (Scanner scanner = new Scanner(new File(filename))) {
      while (scanner.hasNext()) {
        String s = scanner.next();
        System.out.println(calcDistance(s));
        System.out.println(calcMaxDistance(s));
      }
    } catch (FileNotFoundException e) {
      e.printStackTrace();
    }

  }

  static void count(String s) {
    for (int i = 0; i < s.length(); i++) {
      map.merge(s.charAt(i), 1, Integer::sum);
    }

  }

  static int calcMaxDistance(String steps) {
    count(steps);

    int distance = 0;
    int currentIndex = 0;

    while (!map.isEmpty()) {
      int maxDistance = -1;
      char bestColor = ' ';

      for (char color : colors.toCharArray()) {
        if (map.getOrDefault(color, 0) > 0) {
          int nextIndex = colors.indexOf(color);
          int currentDistance = distWalk(currentIndex, nextIndex);

          if (currentDistance > maxDistance) {
            maxDistance = currentDistance;
            bestColor = color;
          }
        }
      }

      distance += maxDistance + (map.get(bestColor) - 1) * colors.length();
      currentIndex = colors.indexOf(bestColor);
      map.remove(bestColor);
    }

    return distance;
  }

  static int distWalk(int start, int next) {
    int steps = (next - start + colors.length()) % colors.length();
    if (steps == 0)
      return colors.length();
    return steps;
  }

  static int calcDistance(String steps) {
    int i = 0;
    int length = steps.length();
    int distance = 0;
    int colorIndex;
    int startIndex = 0;

    while (i < length) {
      char c = steps.charAt(i);
      colorIndex = colors.indexOf(c);
      distance += distWalk(startIndex, colorIndex);
      startIndex = colorIndex;
      i++;
    }

    return distance;
  }
}