package advent2015;

import aoc.common.*;

import java.util.Arrays;
import java.util.List;

public class Day24 extends Day {

  protected Day24() {
    super(24);
  }

  record Group(int[] weights, int total, long entangle) {
    Group(int[] weights) {
      this(weights,
          Arrays.stream(weights).sum(),
          Arrays.stream(weights).mapToLong(i -> i).reduce(1, (i, j) -> i * j));
    }
  }

  long findIdeal(int[] ints, int target) {
    // improve performance by finding the best possible N to start looking at.
    // Add the N largest values until sum > target, use that as starting N.
    Arrays.sort(ints);
    int start = 1;
    int total = 0;
    while (total < target) {
      total += ints[ints.length - start++];
    }
    start--;


    List<Group> found = List.of();
    for (int n = start; n < ints.length && found.isEmpty(); n++) {
      found =
          Combinations.combinations(ints, n)
              .map(Group::new)
              .filter(g -> g.total == target)
              .toList();
    }
    return found.stream().mapToLong(Group::entangle).sorted().findFirst().orElseThrow();
  }

  @Override
  protected String part1() {
    int[] ints = Support.intStream(data).toArray();
    int target = Arrays.stream(ints).sum() / 3;
    return String.valueOf(findIdeal(ints, target));
  }

  @Override
  protected String part2() {
    int[] ints = Support.intStream(data).toArray();
    int target = Arrays.stream(ints).sum() / 4;
    return String.valueOf(findIdeal(ints, target));
  }

  static void main() {
    Day day = new Day24() {
      @Override
      protected String getData() {
        return """
            1
            2
            3
            4
            5
            7
            8
            9
            10
            11
            """;
      }
    };
    day.run("99", "44");
  }
}
