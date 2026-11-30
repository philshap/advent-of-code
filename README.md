# Advent of Code

Solutions for [Advent of Code](https://adventofcode.com), one directory per year,
consolidated from one-repo-per-year into a single monorepo with full git history.

| Year | Language | Where |
|------|----------|-------|
| [2025](https://adventofcode.com/2025) | Java | `java/src/advent2025/` |
| [2024](https://adventofcode.com/2024) | Java | `java/src/advent2024/` |
| [2023](https://adventofcode.com/2023) | Java | `java/src/advent2023/` |
| [2021](https://adventofcode.com/2021) | Clojure | `2021/src/` |
| [2020](https://adventofcode.com/2020) | Clojure | `2020/src/` |
| [2019](https://adventofcode.com/2019) | Emacs Lisp | `2019/` |
| [2018](https://adventofcode.com/2018) | Clojure (+ early Emacs Lisp in `el/`) | `2018/src/` |
| [2016](https://adventofcode.com/2016) | Java | `java/src/advent2016/` |
| [2015](https://adventofcode.com/2015) | Java (days 9–25), Clojure (days 1–10) | `java/src/advent2015/`, `2015/src/` |

## Java (2015, 2016, 2023, 2024, 2025)

All Java years share one source tree, `java/src`, containing the common framework
(`aoc.common`: `Day`, `Support`, `Pos`, `Pair`, `CachingHttpReader`, `Combinations`,
`MD5`, `Json`, `Main`) plus one `adventYYYY` package per year.

Puzzle inputs are downloaded on demand and cached under `resources/cache/` (gitignored).
Get the session token by loading any AoC input page in a browser and copying the value
of the `session` cookie.

Compile (from the repo root):

```shell
javac -d out $(find java/src -name '*.java')
```

Run a year, a single day, or a year's sample-input tests (tests need no token):

```shell
SESSION_TOKEN="<AoC session token>" java -cp out aoc.common.Main 2024
SESSION_TOKEN="<AoC session token>" java -cp out aoc.common.Main 2024 17
java -cp out aoc.common.Main 2024 test
```

CI (`.github/workflows/build.yml`) compiles everything and runs every year's tests.

## Clojure (2015, 2018, 2020, 2021)

Each Clojure year keeps its own `deps.edn`; solutions read their puzzle input from
`src/dayN-input.txt` by relative path. Per the AoC guidelines these input files are
not committed (gitignored) — save your own inputs there. Run from inside the year
directory:

```shell
cd 2021 && clj -X main/-main
```

Start a new day by copying `src/template.clj`.

Note: no local input files survive for the 2015 Clojure days, so they don't run
until inputs are saved to `2015/src/dayN-input.txt`.

## Emacs Lisp (2019)

Open a `2019/dayN.el` file in Emacs and evaluate the buffer. Most inputs are inlined
as constants; answers are recorded in trailing comments. (`2018/el/` holds an earlier
Elisp attempt at 2018; `2018/src/Day13.java` is a one-off Java rewrite, not part of
the Java build.)

## Starting a new year

1. `mkdir java/src/adventYYYY`
2. Copy a recent day as a template: a class extending `aoc.common.Day` with a
   `private static void main()` that overrides `getData()` with the sample input and
   asserts the sample answers via `run(expected1, expected2)`.
3. Add the year to the test matrix in `.github/workflows/build.yml`.

## About AI use

The puzzle solutions are my own work, written without AI code generation. Claude (an AI assistant) helped only with combining my per-year repos into this monorepo and pulling out the shared Java framework. Those commits are marked `Co-Authored-By: Claude`.
