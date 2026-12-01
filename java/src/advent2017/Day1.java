package advent2017;

import aoc.common.*;
import java.util.function.BinaryOperator;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;
import java.util.stream.IntStream;

public class Day1 extends Day {
  protected Day1() {
    super(1);
  }

  Pattern NUMBER = Pattern.compile("\\d");

  int plusOne(int i, int length) {
    return (i + 1) % length;
  }

  private int getCaptcha(BinaryOperator<Integer> next) {
    var digits = NUMBER.matcher(data).results().map(MatchResult::group).mapToInt(Integer::parseInt).toArray();
    return IntStream.range(0, digits.length).map(i -> digits[i] == digits[next.apply(i, digits.length)] ? digits[i] : 0).sum();
  }

  @Override
  protected String part1() {
    int captcha = getCaptcha(this::plusOne);
    return String.valueOf(captcha);
  }

  int plusHalf(int i, int length) {
    return (i + length / 2) % length;
  }

  @Override
  protected String part2() {
    int captcha = getCaptcha(this::plusHalf);
    return String.valueOf(captcha);
  }

  static void main() {
    Day day = new Day1() {
      @Override
      protected String getData() {
        return "91212129";
      }
    };
    day.run("9", "6");
  }
}
