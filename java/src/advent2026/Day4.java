package advent2026;

import aoc.common.Day;
import java.util.ArrayList;
import java.util.List;

public class Day4 extends Day {
  protected Day4() {
    super(4);
  }

  boolean match(String barcode, List<Integer> instructions) {
    instructions = new ArrayList<>(instructions);
    for (int i = 0; i < barcode.length(); i++) {
      int inst = instructions.get(i % instructions.size());
      char ch = barcode.charAt(i);
      if (ch != inst && ch != '?') {
        if (inst != '?') {
          return false;
        }
        instructions.set(i % instructions.size(), (int) ch);
      }
    }
    return true;
  }

  int minInstructions(String barcode) {
    List<Integer> barcodeList = barcode.chars().boxed().toList();
    for (int i = 1; i < barcodeList.size(); i++) {
      if (match(barcode, barcodeList.subList(0, i))) {
        return i;
      }
    }
    return barcode.length();
  }

  @Override
  protected String part1() {
    int totalInstructions = input.stream().mapToInt(this::minInstructions).sum();
    return String.valueOf(totalInstructions);
  }

  @Override
  protected String part2() {
    int min = minInstructions(String.join("", input));
    return String.valueOf(min);
  }

  static void main() {
    Day day = new Day4() {
      @Override
      protected String getData() {
        return """
            rro??
            ?g
            ?g???
            ??r?????
            ??g?
            ??
            yy?v?o
            ???v
            b?g??
            ?y??v?or
            ????r?o
            ??
            ?????
            ?r??v?r""";
      }
    };
    day.run("31", "16");
  }
}
