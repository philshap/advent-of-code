package advent2017;

import aoc.common.Day;
import aoc.common.Support;

public class Day5 extends Day {
  Day5() {
    super(5);
  }

  @Override
  protected String part1() {
    int[] jumps = Support.intStream(data).toArray();
    int pc = 0;
    int steps = 0;
    while (0 <= pc && pc < jumps.length) {
      pc += jumps[pc]++;
      steps++;
    }
    return String.valueOf(steps);
  }

  @Override
  protected String part2() {
    int[] jumps = Support.intStream(data).toArray();
    int pc = 0;
    int steps = 0;
    while (0 <= pc && pc < jumps.length) {
      int offset = jumps[pc];
      if (offset > 2) {
        jumps[pc]--;
      } else {
        jumps[pc]++;
      }
      pc += offset;
      steps++;
    }
    return String.valueOf(steps);
  }

  static void main() {
    var day = new Day5() {
      @Override
      protected String getData() {
        return """
            0
            3
            0
            1
            -3""";
      }
    };
    day.run("5", "10");
  }
}
