package advent2026;

import aoc.common.Day;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public class Day5 extends Day {
  protected Day5() {
    super(5);
  }

  // Press a button on the fancy microwave
  String press(String value, String button) {
    int val = Integer.parseInt(value);
    return switch (button.length()) {
      // [A]
      case 3 -> val == 0 ? button.substring(1, 2) : value + button.charAt(1);
      // [*A], [/A]
      case 4 -> {
        int num = button.charAt(2) - '0';
        yield String.valueOf(button.charAt(1) == '/' ? val / num : val * num);
      }
      // [bksp], [oct], [A->B]
      default -> switch (button.charAt(1)) {
        case 'b' -> value.length() == 1 ? "0" : value.substring(0, value.length() - 1);
        case 'o' -> Integer.toOctalString(val);
        default -> value.replace(button.charAt(1), button.charAt(4));
      };
    };
  }

  @Override
  protected String part1() {
    List<String> buttons = Arrays.stream(data.trim().split(" ")).toList();
    Set<String> seen = new HashSet<>();
    Queue<String> queue = new LinkedList<>();
    queue.add("0");
    for (int i = 0; i < 3; i++) {
      for (String micro : List.copyOf(queue)) {
        buttons.stream()
            .map(button -> press(micro, button))
            .filter(seen::add)
            .forEach(queue::add);
      }
    }
    int sum = seen.stream().mapToInt(Integer::parseInt).sum();
    return String.valueOf(sum);
  }

  @Override
  protected String part2() {
    List<String> buttons = Arrays.stream(data.trim().split(" ")).toList();
    Set<String> seen = new HashSet<>();
    Queue<String> queue = new LinkedList<>();
    queue.add("0");
    while (!queue.isEmpty()) {
      var micro = queue.poll();
      buttons.stream()
          .map(button -> press(micro, button))
          .filter(value -> value.length() <= 4)
          .filter(seen::add)
          .forEach(queue::add);
    }
    int sum = seen.stream().mapToInt(Integer::parseInt).sum();
    return String.valueOf(sum);
  }

  static void main() {
    Day day = new Day5() {
      @Override
      protected String getData() {
        return "[9] [*9] [/2] [1->9] [oct] [bksp]";
      }
    };
    day.run("4268", "35332647");
  }
}
