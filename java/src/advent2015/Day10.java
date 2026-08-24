package advent2015;

import aoc.common.*;

import java.util.stream.Stream;

public class Day10 extends Day {
  protected Day10() {
    super(10);
  }

  String lookAndSay(String sequence) {
    StringBuilder buf = new StringBuilder();
    char digit = 0;
    int count = 0;
    for (char ch : sequence.toCharArray()) {
      if (digit != ch) {
        if (digit != 0) {
          buf.append(count).append(digit);
        }
        digit = ch;
        count = 1;
      } else {
        count++;
      }
    }
    buf.append(count).append(digit);
    return buf.toString();
  }

  @Override
  protected String part1() {
    int length = Stream.iterate(input.getFirst(), this::lookAndSay).skip(40)
        .findFirst().orElseThrow().length();
    return String.valueOf(length);
  }

  @Override
  protected String part2() {
    int length = Stream.iterate(input.getFirst(), this::lookAndSay).skip(50)
        .findFirst().orElseThrow().length();
    return String.valueOf(length);
  }

  static void main() {
    Day day = new Day10() {
      @Override
      protected String getData() {
        return "1";
      }
    };
    day.run("82350", "1166642");
  }
}
