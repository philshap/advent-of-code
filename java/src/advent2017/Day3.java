package advent2017;

import aoc.common.Day;
import aoc.common.Pos;
import aoc.common.Support;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Day3 extends Day {
  Day3() {
    super(3);
  }

  @Override
  protected String part1() {
    int target = Support.intStream(data).findFirst().orElseThrow();
    Set<Pos> grid = new HashSet<>();
    Pos pos = new Pos(0, 0);
    int id = 1;
    Pos dir = Pos.L;
    while (id++ != target) {
      grid.add(pos);
      pos = pos.plus(dir);
      Pos newDir = Pos.TURN.get(dir);
      if (!grid.contains(pos.plus(newDir))) {
        dir = newDir;
      }
    }
    return String.valueOf(pos.distance(new Pos(0, 0)));
  }

  int adjValue(Map<Pos, Integer> grid, Pos pos) {
    int value = Pos.EDGES.stream().map(pos::plus).mapToInt(p -> grid.getOrDefault(p, 0)).sum();
    return Math.max(value, 1);
  }

  @Override
  protected String part2() {
    int target = Support.intStream(data).findFirst().orElseThrow();
    Map<Pos, Integer> grid = new HashMap<>();
    Pos pos = new Pos(0, 0);
    Pos dir = Pos.L;
    int value;
    while (true) {
      value = adjValue(grid, pos);
      if (value > target) {
        break;
      }
      grid.put(pos, value);
      pos = pos.plus(dir);
      Pos newDir = Pos.TURN.get(dir);
      if (!grid.containsKey(pos.plus(newDir))) {
        dir = newDir;
      }
    }
    return String.valueOf(value);
  }

  static void main() {
    var day = new Day3() {
      @Override
      protected String getData() {
        return "1024";
      }
    };
    day.run("31", "1968");
  }
}
