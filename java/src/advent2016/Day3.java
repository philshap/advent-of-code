package advent2016;

import aoc.common.Day;
import aoc.common.Support;
import java.util.Arrays;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class Day3 extends Day {
  protected Day3() {
    super(3);
  }

  record Triangle(int[] sides) {
    Triangle(String line) {
      this(Arrays.stream(line.split(" "))
          .filter(Predicate.not(String::isEmpty))
          .mapToInt(Integer::parseInt)
          .toArray());
    }

    boolean isPossible() {
      int allSides = Arrays.stream(sides).sum();
      int longSide = Arrays.stream(sides).max().orElseThrow();
      return (allSides - longSide) > longSide;
    }
  }

  protected String part1() {
    var possible = input.stream().map(Triangle::new).filter(Triangle::isPossible).count();
    return String.valueOf(possible);
  }

  protected String part2() {
    var triangles = input.stream().map(Triangle::new).toList();
    var possible =
        Support.partition(triangles, 3)
            .flatMap(t -> Stream.of(new int[]{t.get(0).sides[0], t.get(1).sides[0], t.get(2).sides[0]},
                new int[]{t.get(0).sides[1], t.get(1).sides[1], t.get(2).sides[1]},
                new int[]{t.get(0).sides[2], t.get(1).sides[2], t.get(2).sides[2]}))
            .map(Triangle::new)
            .filter(Triangle::isPossible)
            .count();
    return String.valueOf(possible);
  }

  static void main() {
    Day day =
        new Day3() {
          @Override
          protected String getData() {
            return """
                101 301 501
                102 302 502
                103 303 503
                201 401 601
                202 402 602
                203 403 603""";
          }
        };
    day.run("3", "6");
  }
}
