package aoc.common;

import java.net.URI;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.function.Supplier;

public abstract class Day {
  protected abstract String part1();

  protected abstract String part2();

  protected final int number;
  protected final List<String> input;
  protected final String data;

  protected Day(int number) {
    this.number = number;
    this.data = getData().trim();
    this.input = Support.splitInput(data);
  }

  public int number() {
    return number;
  }

  public static String compare(String expected, String actual) {
    if (expected == null) {
      return actual;
    }
    if (actual.equals(expected)) {
      return "PASS";
    }
    return "FAIL - expected (%s) != actual (%s)".formatted(expected, actual);
  }

  public void run() {
    run(null, null);
  }

  record PartRun(String result, String duration) {
    static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("s.SSSSS");

    void print(int number, int part, String expected) {
      System.out.printf("day %2s part %s: (%s) %s%n", number, part, duration, compare(expected, result));
    }

    static PartRun run(Supplier<String> part) {
      Instant start = Instant.now();
      String result = part.get();
      Duration between = Duration.between(start, Instant.now());
      // https://stackoverflow.com/a/65586659
      return new PartRun(result, LocalTime.ofNanoOfDay(between.toNanos()).format(FORMAT));
    }
  }

  public void run(String part1, String part2) {
    PartRun.run(this::part1).print(number, 1, part1);
    PartRun.run(this::part2).print(number, 2, part2);
  }

  private static final String INPUT_URL = "https://adventofcode.com/%d/day/%d/input";

  // The year is derived from the day's package name, e.g. advent2025.Day1 -> 2025.
  private int year() {
    return Integer.parseInt(getClass().getPackageName().replaceAll("\\D", ""));
  }

  protected String getData() {
    try {
      return CachingHttpReader.getData(new URI(INPUT_URL.formatted(year(), number)).toURL());
    } catch (Exception e) {
      throw new RuntimeException(e);
    }
  }
}
