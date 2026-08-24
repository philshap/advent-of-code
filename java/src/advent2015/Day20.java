package advent2015;

import aoc.common.*;

import java.util.function.BiConsumer;

public class Day20 extends Day {

  static final int MAX_HOUSE = 10_000_000;

  public Day20() {
    super(20);
  }

  void deliver(int[] houses, int elf) {
    for (int house = elf; house < houses.length; house += elf) {
      houses[house] += elf * 10;
    }
  }

  int findHouse(int target, BiConsumer<int[], Integer> deliver) {
    int[] houses = new int[MAX_HOUSE];
    for (int elf = 1; elf < MAX_HOUSE / 2; elf++) {
      deliver.accept(houses, elf);
    }
    for (int house = 1; house < houses.length; house++) {
      if (houses[house] >= target) {
        return house;
      }
    }
    return 0;
  }

  @Override
  protected String part1() {
    int target = Integer.parseInt(data);
    int house = findHouse(target, this::deliver);
    return String.valueOf(house);
  }

  void deliver2(int[] houses, int elf) {
    int end = Math.min(elf * 50, houses.length);
    for (int house = elf; house < end; house += elf) {
      houses[house] += elf * 11;
    }
  }

  @Override
  protected String part2() {
    int target = Integer.parseInt(data);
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
