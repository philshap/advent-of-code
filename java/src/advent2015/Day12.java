package advent2015;

import aoc.common.*;

public class Day12 extends Day {
  protected Day12() {
    super(12);
  }

  @Override
  protected String part1() {
    var sum = input.stream().mapToInt(line -> Support.intStream(line).sum()).sum();
    return String.valueOf(sum);
  }

  boolean isRedValue(Json.Element element) {
    return "red".equals(element.getAsString());
  }

  int jsonValue(Json.Element element) {
    var array = element.getAsJsonArray();
    if (array != null) {
      return array.stream().mapToInt(this::jsonValue).sum();
    }
    var object = element.getAsJsonObject();
    if (object != null) {
      var values = object.getMap().values();
      if (values.stream().anyMatch(this::isRedValue)) {
        return 0;
      }
      return values.stream().mapToInt(this::jsonValue).sum();
    }
    var primitive = element.getAsJsonPrimitive();
    if (primitive != null && primitive.isNumber()) {
      return primitive.getAsInt();
    }
    return 0;
  }

  int jsonSum(String line) {
    return jsonValue(Json.Element.fromJson(line));
  }

  @Override
  protected String part2() {
    var sum = input.stream().mapToInt(this::jsonSum).sum();
    return String.valueOf(sum);
  }

  static void main() {
    Day day = new Day12() {
      @Override
      protected String getData() {
        return """
            [1,2,3]
            [1,{"c":"red","b":2},3]
            {"d":"red","e":[1,2,3,4],"f":5}
            [1,"red",5]""";
      }
    };
    day.run("33", "16");
  }
}
