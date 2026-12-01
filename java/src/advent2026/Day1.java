package advent2026;

import aoc.common.Day;
import aoc.common.Support;
import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day1 extends Day {
  protected Day1() {
    super(1);
  }

  int findCommon(Comparator<Map.Entry<Integer, Long>> comparator) {
    var frequencies = Support.integers(data).stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    return frequencies.entrySet().stream()
        .sorted(comparator)
        .limit(3)
        .mapToInt(Map.Entry::getKey)
        .reduce(1, (i, j) -> i * j);
  }

  @Override
  protected String part1() {
    int common = findCommon(Comparator.comparingInt((Map.Entry<Integer, Long> e) -> e.getValue().intValue()).reversed());
    return String.valueOf(common);
  }

  @Override
  protected String part2() {
    int common = findCommon(Comparator.comparingInt((Map.Entry<Integer, Long> e) -> e.getValue().intValue()));
    return String.valueOf(common);
  }

  static void main() {
    Day day = new Day1() {
      @Override
      protected String getData() {
        return """
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76""";
      }
    };
    day.run("186276", "193050");
  }
}
