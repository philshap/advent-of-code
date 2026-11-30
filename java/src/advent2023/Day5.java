package advent2023;

import aoc.common.Day;
import aoc.common.Support;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class Day5 extends Day {
    public Day5() {
        super(5);
    }

    record Seed(long start, long length) {
        long end() {
            return start + length;
        }
    }

    record Range(long destination, long source, long length) {

        long end() {
            return source + length;
        }

        static final Pattern RANGE = Pattern.compile("(\\d+) (\\d+) (\\d+)");

        public static Range fromLine(String line) {
            return RANGE.matcher(line).results()
                    .map(range -> new Range(Long.parseLong(range.group(1)),
                                            Long.parseLong(range.group(2)),
                                            Long.parseLong(range.group(3))))
                    .findFirst().orElseThrow();
        }

        Long toDest(long i) {
            if (source <= i && i < end()) {
                return destination + (i - source);
            }
            return null;
        }

        // Map seed to range. Return part mapped inside and parts outside, if any.
        // Only pass outside parts to next possible range.

        Stream<Seed> toDest(Seed seed) {
//            System.out.print(seed + " " + this + " => ");
            if (seed.end() < source || seed.start > end()) {
                // seed is outside range, no change to value.
                return Stream.of(seed);
            }
            if (source <= seed.start && seed.end() <= end()) {
                // seed is entirely inside range
                return Stream.of(new Seed( destination + (seed.start - source), seed.length));
            }
            if (seed.start < source && seed.end() < end()) {
                // overlap lower bound
                long lowLength = source - seed.start;
                return Stream.of(new Seed(seed.start, lowLength),
                                 new Seed(destination, seed.length - lowLength));
            }
            if (seed.start >= source && seed.end() >= end()) {
                // overlap high bound
                long highLength = end() - seed.start;
                return Stream.of(new Seed(destination + (seed.start - source), highLength),
                                 new Seed(end(), seed.length - highLength));
            }
            // overlap both high and low
            long lowLength = source - seed.start;
            return Stream.of(new Seed(seed.start, lowLength),
                             new Seed(destination, length),
                             new Seed(end(), seed.length - (length + lowLength)));
        }
    }

    record RangeMap(String name, List<Range> ranges) {
        long mapSeed(long seed) {
            return ranges.stream()
                    .map(range -> range.toDest(seed))
                    .filter(Objects::nonNull)
                    .findFirst().orElse(seed);
        }

        Stream<Seed> mapSeed(Seed seed) {
            return ranges.stream().flatMap(range -> range.toDest(seed));
        }
    }

    record Data(List<Long> seeds, List<RangeMap> maps) {
        static Data fromLines(List<String> lines) {
            List<Long> seeds = Support.longs(lines.getFirst());
            RangeMap rangeMap = null;
            List<RangeMap> maps = new ArrayList<>();
            for (int i = 1; i < lines.size(); i++) {
                String line = lines.get(i);
                if (line.isEmpty()) {
                    rangeMap = new RangeMap(lines.get(++i), new ArrayList<>());
                    maps.add(rangeMap);
                } else {
                    rangeMap.ranges.add(Range.fromLine(line));
                }
            }
            return new Data(seeds, maps);
        }

        long plantSeed(long seed) {
            long location = seed;
            for (RangeMap map : maps) {
                location = map.mapSeed(location);
            }
            return location;
        }

        LongStream locations() {
            return seeds.stream().mapToLong(i -> i).map(this::plantSeed).sorted();
        }
    }

    @Override
    public String part1() {
        Data data = Data.fromLines(input);
        return String.valueOf(data.locations().findFirst().orElseThrow());
    }

    record Data2(List<Seed> seeds, List<RangeMap> maps) {
        static Data2 fromLines(List<String> lines) {
            List<Seed> seeds = Support.partition(Support.longs(lines.getFirst()), 2)
//                    .peek(System.out::println)
                    .map(longs -> new Seed(longs.getFirst(), longs.get(1)))
                    .toList();
            RangeMap rangeMap = null;
            List<RangeMap> maps = new ArrayList<>();
            for (int i = 1; i < lines.size(); i++) {
                String line = lines.get(i);
                if (line.isEmpty()) {
                    rangeMap = new RangeMap(lines.get(++i), new ArrayList<>());
                    maps.add(rangeMap);
                } else {
                    rangeMap.ranges.add(Range.fromLine(line));
                }
            }
            return new Data2(seeds, maps);
        }

        Collection<Seed> plantSeed(Seed seed) {
            Set<Seed> outSeeds = Set.of(seed);
            for (RangeMap map : maps) {
                outSeeds = outSeeds.stream().flatMap(map::mapSeed).collect(Collectors.toSet());
            }
            return outSeeds;
        }

        long lowSeed() {
            return seeds.stream().flatMap(seed -> plantSeed(seed).stream()).map(Seed::start).sorted().findFirst().orElseThrow();
        }
    }

    @Override
    public String part2() {
        return String.valueOf(Data2.fromLines(input).lowSeed());
    }

    static void main() {
        var day = new Day5() {
          @Override
          protected String getData() {
            return """
                seeds: 79 14 55 13

                seed-to-soil map:
                50 98 2
                52 50 48

                soil-to-fertilizer map:
                0 15 37
                37 52 2
                39 0 15

                fertilizer-to-water map:
                49 53 8
                0 11 42
                42 0 7
                57 7 4

                water-to-light map:
                88 18 7
                18 25 70

                light-to-temperature map:
                45 77 23
                81 45 19
                68 64 13

                temperature-to-humidity map:
                0 69 1
                1 0 69

                humidity-to-location map:
                60 56 37
                56 93 4""";
          }
        };
        day.run("35", null);
    }
}
