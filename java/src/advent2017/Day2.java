package advent2017;

import aoc.common.Combinations;
import aoc.common.Day;
import aoc.common.Support;
import java.util.List;
import java.util.Objects;

public class Day2 extends Day {
  protected Day2() {
    super(2);
  }

  int diff(List<Integer> l) {
    return Math.abs(l.getFirst() - l.getLast());
  }

  int findMaxDiff(String line) {
    return Combinations.combinations(Support.integers(line), 2).mapToInt(this::diff).max().orElseThrow();
  }

  @Override
  protected String part1() {
    var checksum = input.stream().mapToInt(this::findMaxDiff).sum();
    return String.valueOf(checksum);
  }

  Integer divides(List<Integer> l) {
    if (l.get(0) % l.get(1) == 0) {
      return l.get(0) / l.get(1);
    }
    if (l.get(1) % l.get(0) == 0) {
      return l.get(1) / l.get(0);
    }
    return null;
  }

  int findDivisor(String line) {
    return Combinations.combinations(Support.integers(line), 2).map(this::divides).filter(Objects::nonNull).findFirst().orElseThrow();
  }

  @Override
  protected String part2() {
    var result = input.stream().mapToInt(this::findDivisor).sum();
    return String.valueOf(result);
  }

  static void main() {
    Day day = new Day2() {
      @Override
      protected String getData() {
        return """
            5 9 2 8
            9 4 7 3
            3 8 6 5""";
      }
    };
    day.run("18", "9");
  }
}
