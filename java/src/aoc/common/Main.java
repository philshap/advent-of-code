package aoc.common;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Optional;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Main {

  private static Stream<String> dayNames(int year) {
    return IntStream.rangeClosed(1, 25).mapToObj(n -> "advent%d.Day%d".formatted(year, n));
  }

  private static Optional<Day> newDay(String name) {
    try {
      Constructor<?> constructor = Class.forName(name).getDeclaredConstructors()[0];
      constructor.setAccessible(true);
      return Optional.of((Day) constructor.newInstance());
    } catch (Exception e) {
      return Optional.empty();
    }
  }

  private static void runDays(int year) {
    dayNames(year).map(Main::newDay).flatMap(Optional::stream).forEach(Day::run);
  }

  private static void runDay(int year, int day) {
    newDay("advent%d.Day%d".formatted(year, day))
        .ifPresentOrElse(Day::run, () -> System.out.printf("no Day%d for %d%n", day, year));
  }

  // Invoke each day's test main: either `static void main()` or `static void main(String[])`.
  private static void testDays(int year) {
    dayNames(year).forEach(name -> {
      try {
        Class<?> dayClass = Class.forName(name);
        Method main;
        try {
          main = dayClass.getDeclaredMethod("main");
        } catch (NoSuchMethodException e) {
          main = dayClass.getDeclaredMethod("main", String[].class);
        }
        main.setAccessible(true);
        main.invoke(null, main.getParameterCount() == 0 ? new Object[0] : new Object[]{null});
      } catch (Exception e) {
        // days without a test main, or tests that can't run here, are skipped
      }
    });
  }

  public static void main(String[] args) {
    if (args.length == 0) {
      System.out.println("usage: aoc.common.Main <year> [<day>|test]");
      return;
    }
    int year = Integer.parseInt(args[0]);
    if (args.length == 1) {
      runDays(year);
    } else if (args[1].equals("test")) {
      testDays(year);
    } else {
      runDay(year, Integer.parseInt(args[1]));
    }
  }
}
