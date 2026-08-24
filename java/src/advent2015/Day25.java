package advent2015;

import aoc.common.*;

import java.util.stream.IntStream;

public class Day25 extends Day {
  public Day25() {
    super(25);
  }

  int toIndex(int row, int col) {
    return ((row + col - 1) * (row + col - 2)) / 2 + col - 1;
  }

  @Override
  protected String part1() {
    int[] rowCol = Support.intStream(data).toArray();
    var code = IntStream.iterate(20151125, i -> (int) ((i * 252533L) % 33554393))
        .skip(toIndex(rowCol[0], rowCol[1]))
        .findFirst().orElseThrow();
    return String.valueOf(code);
  }

  @Override
  protected String part2() {
    return "";
  }

  static void main() {
    var day  = new Day25() {
      @Override
      protected String getData() {
        return "To continue, please consult the code grid in the manual.  Enter the code at row 10, column 10.";
      }
    };
    day.run("5208622", "");
  }
}
