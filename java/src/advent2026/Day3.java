package advent2026;

import aoc.common.Day;
import aoc.common.Pair;
import aoc.common.Pos;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Day3 extends Day {
  protected Day3() {
    super(3);
  }

  record Grid(Set<Pos> trees, int height, int width) {
    Grid(List<String> lines) {
      var trees = Pos.streamOf(lines).filter(pair -> pair.r() == '#')
          .map(Pair::l).collect(Collectors.toSet());
      this(trees, lines.size(), lines.getFirst().length());
    }

    // Find all boxes with tl as the top left corner.
    long countBoxes(Pos tl, int maxDy) {
      return IntStream.range(1, width - tl.x()).boxed()
          .flatMap(dx -> IntStream.range(0, maxDy).mapToObj(dy -> new Pos(dx, dy)))
          .filter(offset -> {
            Pos offset2 = new Pos(-offset.y(), offset.x());
            return trees.contains(tl.plus(offset)) &&
                trees.contains(tl.plus(offset2)) &&
                trees.contains(tl.plus(offset).plus(offset2));
          })
          .count();
    }

    long countBoxes(Pos tl) {
      return countBoxes(tl, 1);
    }

    long countBoxes2(Pos tl) {
      return countBoxes(tl, height - tl.y());
    }
  }

  @Override
  protected String part1() {
    var grid = new Grid(input);
    long count = grid.trees.stream().mapToLong(grid::countBoxes).sum();
    return String.valueOf(count);
  }

  @Override
  protected String part2() {
    var grid = new Grid(input);
    long count = grid.trees.stream().mapToLong(grid::countBoxes2).sum();
    return String.valueOf(count);
  }

  static void main() {
    Day day = new Day3() {
      @Override
      protected String getData() {
        return """
            #######
            #######
            #######
            #######
            #######
            #######
            #######""";
      }
    };
    day.run("91", "196");
  }
}
