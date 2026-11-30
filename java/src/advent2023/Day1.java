package advent2023;

import aoc.common.*;

import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;

public class Day1 extends Day {

    public Day1() {
        super(1);
    }

    static String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    int findDigit(String s) {
        return Support.intStream(s).findFirst().orElseThrow();
    }

    private int calibrationValue(String s) {
        return findDigit(s) * 10 + findDigit(reverse(s));
    }

    public String part1() {
        int total = input.stream().mapToInt(this::calibrationValue).sum();
        return String.valueOf(total);
    }

    static final List<String> NAMES = List.of("one", "two", "three", "four", "five", "six", "seven", "eight", "nine");
    static final Pattern NUMBER_OR_NAME = Pattern.compile("(\\d|%s)".formatted(String.join("|", NAMES)));
    static final List<String> NAMES_REVERSED = NAMES.stream().map(Day1::reverse).toList();
    static final Pattern NUMBER_OR_NAME_REVERSED =
            Pattern.compile("(\\d|%s)".formatted(String.join("|", NAMES_REVERSED)));

    int findValue(String s, Pattern pattern, List<String> names) {
        return pattern.matcher(s).results().map(MatchResult::group).mapToInt(group -> {
            if (Character.isDigit(group.charAt(0))) {
                return Integer.parseInt(group);
            }
            return names.indexOf(group) + 1;
        }).findFirst().orElseThrow();
    }

    private int calibrationValue2(String s) {
        return findValue(s, NUMBER_OR_NAME, NAMES) * 10 +
                findValue(reverse(s), NUMBER_OR_NAME_REVERSED, NAMES_REVERSED);
    }

    public String part2() {
        int total = input.stream().mapToInt(this::calibrationValue2).sum();
        return String.valueOf(total);
    }

    static void main() {
      Day1 day = new Day1() {
        @Override
        protected String getData() {
          return """
              two1nine
              eightwo1three
              abcone2threexyz
              xtwone3four
              4nineeightseven2
              zoneight234
              7pqrstsixteen""";
        }
      };
      day.run("2968", "281");
    }
}
