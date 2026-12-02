package aoc.common;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public record Pos(int x, int y) {
  public static final Pos U = new Pos(0, -1);
  public static final Pos R = new Pos(1, 0);
  public static final Pos D = new Pos(0, 1);
  public static final Pos L = new Pos(-1, 0);

  public static final Map<Character, Pos> CHAR_DIR = Map.of('^', U, '>', R, 'v', D, '<', L);
  public static final Map<Pos, Character> DIR_CHAR = Support.reverseMap(CHAR_DIR);

  public static final Map<Pos, Pos> TURN = Map.of(U, R, R, D, D, L, L, U);
  public static final Collection<Pos> DIRS = TURN.values();

  public static final Collection<Pos> EDGES = List.of(U, R, D, L,
      new Pos(-1, -1), new Pos(-1, 1), new Pos(1, -1), new Pos(1, 1));

  public static Stream<Pair<Pos, Character>> streamOf(List<String> input) {
    return IntStream.range(0, input.getFirst().length())
        .boxed()
        .flatMap(x -> IntStream.range(0, input.size())
            .mapToObj(y -> Pair.of(new Pos(x, y), input.get(y).charAt(x))));
  }

  public static Map<Pos, Character> collectByPos(List<String> input) {
    return collectByPos(input, Function.identity());
  }

  public static <T> Map<Pos, T> collectByPos(List<String> input, Function<Character, T> convert) {
    return streamOf(input).collect(Collectors.toMap(Pair::l, pair -> convert.apply(pair.r())));
  }

  public Pos(List<Integer> pair) {
    this(pair.getFirst(), pair.getLast());
  }

  public Pos plus(Pos p2) {
    return new Pos(x + p2.x, y + p2.y);
  }

  public Pos minus(Pos p2) {
    return new Pos(x - p2.x, y - p2.y);
  }

  public Pos scale(Pos pos) {
    return new Pos(x * pos.x, y * pos.y);
  }

  public boolean within(int x1, int x2, int y1, int y2) {
    return x1 <= x && x < x2 && y1 <= y && y < y2;
  }

  // manhattan distance
  public int distance(Pos other) {
    Pos difference = minus(other);
    return Math.abs(difference.x()) + Math.abs(difference.y());
  }
}
