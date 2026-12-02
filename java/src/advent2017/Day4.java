package advent2017;

import aoc.common.Day;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

public class Day4 extends Day {
  Day4() {
    super(4);
  }

  record Passphrase(List<String> phrase) {
    Passphrase(String line) {
      this(Arrays.stream(line.split(" ")).toList());
    }
    boolean valid() {
      return Set.copyOf(phrase).size() == phrase.size();
    }
    boolean valid2() {
      return phrase.stream().map(s -> Arrays.hashCode(s.chars().sorted().toArray())).distinct().count() == phrase.size();
    }
  }

  @Override
  protected String part1() {
    long count = input.stream().map(Passphrase::new).filter(Passphrase::valid).count();
    return String.valueOf(count);
  }

  @Override
  protected String part2() {
    long count = input.stream().map(Passphrase::new).filter(Passphrase::valid2).count();
    return String.valueOf(count);
  }

  static void main() {
    var day = new Day4() {
      @Override
      protected String getData() {
        return """
            aa bb cc dd ee
            aa bb cc dd aa
            aa bb cc dd aaa
            ae bb cc dd ea""";
      }
    };
    day.run("3", "2");
  }
}
