package advent2015;

import aoc.common.*;

import java.util.function.BiConsumer;

public class Day20 extends Day {

  static final int MAX_HOUSE = 10_000_000;

  public Day20() {
    super(20);
  }

  void deliver(int[] gifts, int elf) {
    for (int house = elf; house < gifts.length; house += elf) {
      gifts[house] += elf * 10;
    }
  }

  int findHouse(int target, BiConsumer<int[], Integer> deliver) {
    int[] gifts = new int[MAX_HOUSE];
    for (int elf = 1; elf < MAX_HOUSE / 2; elf++) {
      deliver.accept(gifts, elf);
    }
    for (int house = 1; house < gifts.length; house++) {
      if (gifts[house] >= target) {
        return house;
      }
    }
    return 0;
  }

  @Override
  protected String part1() {
    int target = Support.integers(data).getFirst();
    int house = findHouse(target, this::deliver);
    return String.valueOf(house);
  }

  void deliver2(int[] gifts, int elf) {
    int end = Math.min(elf * 50, gifts.length);
    for (int house = elf; house < end; house += elf) {
      gifts[house] += elf * 11;
    }
  }

  @Override
  protected String part2() {
    int target = Support.integers(data).getFirst();
    int house = findHouse(target, this::deliver2);
    return String.valueOf(house);
  }

  static void main() {
    Day day = new Day20() {
      @Override
      protected String getData() {
        return "2000";
      }
    };
    day.run("84", "72");
  }
}
