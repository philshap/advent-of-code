package advent2017;

import aoc.common.Day;
import aoc.common.Support;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Day6 extends Day {
  Day6() {
    super(6);
  }


  int countCycles(int[] banks, boolean hitCycle) {
    Set<Integer> seen = new HashSet<>();
    int cycles = 0;
    while (true) {
      if (!seen.add(Arrays.hashCode(banks))) {
        if (hitCycle) {
          break;
        }
        // part 2
        hitCycle = true;
        cycles = 0;
        seen.clear();
        seen.add(Arrays.hashCode(banks));
      }
      int index = 0;
      int size = 0;
      for (int i = 0; i < banks.length; i++) {
        if (banks[i] > size) {
          index = i;
          size = banks[i];
        }
      }
      banks[index++] = 0;
      do {
        banks[(index++) % banks.length]++;
      } while (--size != 0);
      cycles++;
    }
    return cycles;
  }

  @Override
  protected String part1() {
    int[] banks = Support.intStream(data).toArray();
    int cycles = countCycles(banks, true);
    return String.valueOf(cycles);
  }

  @Override
  protected String part2() {
    int[] banks = Support.intStream(data).toArray();
    int cycles = countCycles(banks, false);
    return String.valueOf(cycles);
  }

  static void main() {
    var day = new Day6() {
      @Override
      protected String getData() {
        return "0, 2, 7, and 0";
      }
    };
    day.run("5", "4");
  }
}
