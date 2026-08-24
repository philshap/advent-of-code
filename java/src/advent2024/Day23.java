package advent2024;

import aoc.common.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Day23 extends Day {
  protected Day23() {
    super(23);
  }

  static <T> Set<T> union(Collection<T> s1, Collection<T> s2) {
    var set = new HashSet<>(s1);
    set.addAll(s2);
    return set;
  }

  static <T> Set<T> intersection(Collection<T> s1, Collection<T> s2) {
    var set = new HashSet<>(s1);
    set.retainAll(s2);
    return set;
  }

  record Node(String node) {
    boolean isT() {
      return node.charAt(0) == 't';
    }
  }

  record Network(Map<Node, List<Node>> map) {
    static Pattern CONNECTION = Pattern.compile("(..)-(..)");

    static Network fromData(String data) {
      var network = new Network(new HashMap<>());
      CONNECTION.matcher(data).results().forEach(result -> {
        var n1 = new Node(result.group(1));
        var n2 = new Node(result.group(2));
        network.map.computeIfAbsent(n1, (x) -> new ArrayList<>()).add(n2);
        network.map.computeIfAbsent(n2, (x) -> new ArrayList<>()).add(n1);
      });
      return network;
    }

    List<Set<Node>> collectTriplets(Node node) {
      return map.get(node).stream()
                .flatMap(n1 -> map.get(n1).stream()
                                  .filter(n2 -> map.get(n2).contains(node))
                                  .map(n2 -> Set.of(node, n1, n2)))
                .distinct()
                .toList();
    }

    // Use Bron–Kerbosch algorithm to find all maximal cliques in the graph.
    void findCliques(Set<Node> result, Set<Node> possible, Set<Node> excluded, List<Set<Node>> results) {
      if (possible.isEmpty() && excluded.isEmpty()) {
        results.add(result);
      }
      var iterPossible = new HashSet<>(possible);
      var iterExcluded = new HashSet<>(excluded);
      for (Node node : possible) {
        findCliques(union(result, Set.of(node)),
                    intersection(iterPossible, map.get(node)),
                    intersection(iterExcluded, map.get(node)),
                    results);
        iterPossible.remove(node);
        iterExcluded.add(node);
      }
    }

    List<Set<Node>> findCliques() {
      List<Set<Node>> result = new ArrayList<>();
      findCliques(Set.of(), map.keySet(), Set.of(), result);
      return result;
    }
  }

  @Override
  protected String part1() {
    var network = Network.fromData(data);
    Set<Set<Node>> sets =
        network.map.keySet().stream()
                   .filter(Node::isT)
                   .flatMap(node -> network.collectTriplets(node).stream())
                   .collect(Collectors.toSet());
    return String.valueOf(sets.size());
  }

  @Override
  protected String part2() {
    Set<Node> largest = Network.fromData(data)
                               .findCliques().stream()
                               .max(Comparator.comparingInt(Set::size)).orElseThrow();
    return largest.stream().map(Node::node).sorted().collect(Collectors.joining(","));
  }

  public static void main(String[] args) {
    var day = new Day23() {
      @Override
      protected String getData() {
        return """
            kh-tc
            qp-kh
            de-cg
            ka-co
            yn-aq
            qp-ub
            cg-tb
            vc-aq
            tb-ka
            wh-tc
            yn-cg
            kh-ub
            ta-co
            de-co
            tc-td
            tb-wq
            wh-td
            ta-ka
            td-qp
            aq-cg
            wq-ub
            ub-vc
            de-ta
            wq-aq
            wq-vc
            wh-yn
            ka-de
            kh-ta
            co-tc
            wh-qp
            tb-vc
            td-yn""";
      }
    };
    System.out.println(day.part1().equals("7"));
    System.out.println(day.part2().equals("co,de,ka,ta"));
  }
}
