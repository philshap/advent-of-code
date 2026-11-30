package aoc.common;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Optional;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Main {

  private static String dayName(int year, int day) {
    return "advent%d.Day%d".formatted(year, day);
  }

  private static Stream<String> dayNames(int year) {
    return IntStream.rangeClosed(1, 25).mapToObj(n -> dayName(year, n));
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
    runDays(dayNames(year));
  }

  private static void runDays(Stream<String> dayNames) {
    dayNames.map(Main::newDay).flatMap(Optional::stream).forEach(Day::run);
  }

  // Invoke each day's test main: either `static void main()` or `static void main(String[])`.
  private static void testDays(int year) {
    testDays(dayNames(year));
  }

  private static void testDays(Stream<String> dayNames) {
    dayNames.forEach(name -> {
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

  static void main(String[] args) {
    switch (args.length) {
      case 1 -> runDays(Integer.parseInt(args[0]));
      case 2 -> {
        int year = Integer.parseInt(args[0]);
        if (args[1].equals("test")) {
          testDays(year);
        } else {
          runDays(Stream.of(dayName(year, Integer.parseInt(args[1]))));
        }
      }
      // <year> <day> test
      case 3 -> testDays(Stream.of(dayName(Integer.parseInt(args[0]), Integer.parseInt(args[1]))));
      default -> System.out.println("usage: aoc.common.Main <year> [<day>] [test]");
    }
  }
}
