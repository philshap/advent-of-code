package advent2024;

import aoc.common.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day22 extends Day {
  protected Day22() {
    super(22);
  }

  // To prune the secret number, calculate the value of the secret number modulo 16777216
  static long prune(long value) {
    return value % 16777216;
  }

  static long next(long number) {
    number = prune(number ^ (number * 64));
    number = prune(number ^ (number / 32));
    number = prune(number ^ (number * 2048));
    return number;
  }

  @Override
  protected String part1() {
    var total = Support.longStream(data)
                       .map(initial ->
                                Stream.iterate(initial, Day22::next)
                                      .skip(2000)
                                      .findFirst().orElseThrow())
                       .sum();
    return String.valueOf(total);
  }

  record Price(long number, Price prev) {
    int value() {
      return (int) (number % 10);
    }

    List<Integer> lastFour() {
      List<Integer> list = new ArrayList<>();
      int i = 0;
      for (var head = this; head.prev != null && i < 4; head = head.prev, i++) {
        list.add(head.value() - head.prev.value());
      }
      return list.reversed();
    }

    Price next() {
      return new Price(Day22.next(number), this);
    }

    int length() {
      int length = 0;
      for (var head = this; head != null; head = head.prev) {
        length++;
      }
      return length;
    }
  }

  static Map<List<Integer>, Integer> priceMap(long initialSecret) {
    return Stream.iterate(new Price(initialSecret, null), Price::next)
                 .dropWhile(price -> price.length() < 4)
                 .takeWhile(price -> price.length() < 2000)
                 // Collect all values by 4-tuple of price deltas, only keeping the first value.
                 .collect(Collectors.toMap(Price::lastFour, Price::value, (v1, v2) -> v1));
  }

  @Override
  protected String part2() {
    var mergedPriceMap = Support.longStream(data)
                                .boxed()
                                .parallel()
                                .flatMap(initial -> priceMap(initial).entrySet().stream())
                                // Merge 4-tuple values across all secrets by adding.
                                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, Integer::sum));
    // The best 4-tuple is the one with the largest value.
    int max = mergedPriceMap.values().stream().max(Integer::compare).orElseThrow();
    return String.valueOf(max);
  }

  public static void main(String[] args) {
    var day = new Day22() {
      @Override
      protected String getData() {
        return """
            1
            10
            100
            2024""";
      }
    };
    System.out.println(day.part1().equals("37327623"));
    var day2 = new Day22() {
      @Override
      protected String getData() {
        return """
            1
            2
            3
            2024""";
      }
    };
    System.out.println(day2.part2().equals("23"));
  }
}
