package aoc.common;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public interface Support {
  Pattern NUMBER = Pattern.compile("(-?\\d+)");

  static <T> Stream<List<T>> partition(List<T> source, int length) {
    return partition(source, length, 0);
  }

  static <T> Stream<List<T>> partition(List<T> source, int length, int overlap) {
    int step = length - overlap;
    return IntStream.range(0, (source.size() - overlap + step - 1) / step)
        .mapToObj(n -> source.subList(n * step, n * step + length));
  }

  static List<Integer> integers(String input) {
    return NUMBER.matcher(input).results().map(MatchResult::group).map(Integer::parseInt).toList();
  }

  static IntStream intStream(String input) {
    return NUMBER.matcher(input).results().map(MatchResult::group).mapToInt(Integer::parseInt);
  }

  static List<Long> longs(String input) {
    return longStream(input).boxed().toList();
  }

  static LongStream longStream(String input) {
    return NUMBER.matcher(input).results().map(MatchResult::group).mapToLong(Long::parseLong);
  }

  static List<String> splitInput(String input) {
    return Arrays.asList(input.split("\n"));
  }

  ///  A computeIfAbsent that supports recursive functions.
  static <T, R> R computeIfAbsent(Map<T, R> cache, T input, Function<T, R> func) {
    // Support null func results
    if (cache.containsKey(input)) {
      return cache.get(input);
    }
    var result = func.apply(input);
    cache.put(input, result);
    return result;
  }

  static <T> List<List<T>> permutations(List<T> list) {
    List<List<T>> result = new ArrayList<>();
    backtrack(result, new ArrayList<>(), list);
    return result;
  }

  static <T> void backtrack(List<List<T>> result, List<T> tempList, List<T> list) {
    if (tempList.size() == list.size()) {
      result.add(new ArrayList<>(tempList));
    } else {
      for (int i = 0; i < list.size(); i++) {
        if (tempList.contains(list.get(i))) {
          // element already exists, skip
          continue;
        }
        tempList.add(list.get(i));
        backtrack(result, tempList, list);
        tempList.removeLast();
      }
    }
  }

  @SafeVarargs
  static <T> Stream<List<T>> cartesianProduct(List<T>... collections) {
    return Arrays.stream(collections)
        .reduce(
            Stream.of(List.of()),
            (acc, collection) -> acc.flatMap(list ->
                collection.stream().map(element -> {
                  List<T> newList = new ArrayList<>(list);
                  newList.add(element);
                  return newList;
                })),
            Stream::concat);
  }

  static Collector<Character, StringBuilder, String> collectToString() {
    return Collector.of(StringBuilder::new, StringBuilder::append, StringBuilder::append, StringBuilder::toString);
  }

  static long factorial(long n) {
    return LongStream.range(1, n + 1).reduce(1, (l1, l2) -> l1 * l2);
  }

  static <K, V> Map<V, K> reverseMap(Map<K, V> map) {
    return map.entrySet().stream().collect(Collectors.toMap(Map.Entry::getValue, Map.Entry::getKey));
  }
}
