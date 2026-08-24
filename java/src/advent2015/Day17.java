package advent2015;

import aoc.common.*;

import java.util.Arrays;

public class Day17 extends Day {
  public Day17() {
    super(17);
  }

  int target = 150;

  @Override
  protected String part1() {
    var containers = Support.intStream(data).toArray();
    long total = 0;
    for (int i = 1; i < containers.length; i++) {
      total += Combinations.combinations(containers, i).filter(l -> Arrays.stream(l).sum() == target).count();
    }
    return String.valueOf(total);
  }

  @Override
  protected String part2() {
    var containers = Support.intStream(data).toArray();
    long total = 0;
    for (int i = 1; i < containers.length; i++) {
      total = Combinations.combinations(containers, i).filter(l -> Arrays.stream(l).sum() == target).count();
      if (total != 0) {
        break;
      }
    }
    return String.valueOf(total);
  }

  static void main() {
    Day17 day = new Day17() {
      @Override
      protected String getData() {
        return "20, 15, 10, 5, and 5";
      }
    };
    day.target = 25;
    day.run("4", "3");
  }
}
