package advent2026;

import aoc.common.Day;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day2 extends Day {
  protected Day2() {
    super(2);
  }

  static final String WAYPOINTS = "roygbv";
  static final String WW = WAYPOINTS + WAYPOINTS;

  static int colorDistance(char current, char next) {
    int pos = WAYPOINTS.indexOf(current);
    return WW.indexOf(next, pos + 1) - pos;
  }

  interface Iter {
    Iter next();
    boolean hasNext();
    int distance();
  }

  int totalDistance(Iter iter) {
    return Stream.iterate(iter, Iter::next)
        .dropWhile(Iter::hasNext)
        .mapToInt(Iter::distance)
        .findFirst().orElseThrow();
  }

  record State(String program, int robot, int distance) implements Iter {
    State(String program) {
      this(program, 0, 0);
    }
    public State next() {
      int d = colorDistance(WAYPOINTS.charAt(distance % WAYPOINTS.length()), program.charAt(robot));
      return new State(program, robot + 1, distance + d);
    }
    public boolean hasNext() {
      return robot != program.length();
    }
  }

  @Override
  protected String part1() {
    int totalDistance = totalDistance(new State(data.trim()));
    return String.valueOf(totalDistance);
  }

  record State2(char current, int distance, Map<Character, Long> frequencies) implements Iter {
    int dist(char other) {
      return colorDistance(current, other);
    }

    char furthest() {
      return frequencies.keySet().stream().max(Comparator.comparingInt(this::dist)).orElseThrow();
    }

    Map<Character, Long> removeColor(char color) {
      var newFreq = new HashMap<>(frequencies);
      long count = newFreq.get(color);
      if (count == 1) {
        newFreq.remove(color);
      } else {
        newFreq.put(color, count - 1);
      }
      return newFreq;
    }

    public State2 next() {
      char next = furthest();
      return new State2(next, distance + dist(next), removeColor(next));
    }

    public boolean hasNext() {
      return !frequencies.isEmpty();
    }
  }

  @Override
  protected String part2() {
    var frequencies = Arrays.stream(data.trim().split(""))
        .collect(Collectors.groupingBy(s -> s.charAt(0), Collectors.counting()));
    char current = WAYPOINTS.charAt(0);
    int totalDistance = totalDistance(new State2(current, 0, frequencies));
    return String.valueOf(totalDistance);
  }

  static void main() {
    Day day = new Day2() {
      @Override
      protected String getData() {
        return "roygbvroygbvroygbv";
      }
    };
    day.run("23", "103");
  }
}
