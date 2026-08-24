package advent2023;

import java.util.List;

// Adapter for this year's style: days take the input as a parameter
// instead of using the inherited field.
public abstract class Day extends aoc.common.Day {
    protected Day(int number) {
        super(number);
    }

    protected abstract String part1(List<String> input);

    protected abstract String part2(List<String> input);

    @Override
    protected String part1() {
        return part1(input);
    }

    @Override
    protected String part2() {
        return part2(input);
    }
}
