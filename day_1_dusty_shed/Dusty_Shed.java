package day_1_dusty_shed;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Dusty_Shed {

  private static String filename = "input1.txt";

  void main() {
    System.out.println(mostCommonMultiplied(filename));
    System.out.println(leastCommonMultiplied(filename));

  }

  static int mostCommonMultiplied(String filename) {
    Map<Integer, Integer> map = new HashMap<>();

    try (Scanner scanner = new Scanner(new File(filename))) {
      while (scanner.hasNextInt()) {
        int value = scanner.nextInt();
        map.put(value, map.getOrDefault(value, 0) + 1);
      }
    } catch (FileNotFoundException e) {
      e.printStackTrace();
    }

    List<Map.Entry<Integer, Integer>> entries = new ArrayList<>(map.entrySet());
    entries.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));

    int result = 1;
    for (int i = 0; i < 3; i++) {
      result *= entries.get(i).getKey();
    }

    return result;

  }

  static int leastCommonMultiplied(String filename) {
    Map<Integer, Integer> map = new HashMap<>();

    try (Scanner scanner = new Scanner(new File(filename))) {
      while (scanner.hasNextInt()) {
        int value = scanner.nextInt();
        map.put(value, map.getOrDefault(value, 0) + 1);
      }
    } catch (FileNotFoundException e) {
      e.printStackTrace();
    }

    List<Map.Entry<Integer, Integer>> entries = new ArrayList<>(map.entrySet());
    entries.sort((a, b) -> Integer.compare(a.getValue(), b.getValue()));

    int result = 1;
    for (int i = 0; i < 3; i++) {
      result *= entries.get(i).getKey();
    }

    return result;

  }

}