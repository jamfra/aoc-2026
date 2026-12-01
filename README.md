# Advent of Code 2026 (Kotlin)

Kotlin + Gradle workspace structured so each day lives in its own folder alongside its `input.txt` and `sample.txt`, backed by shared helpers in `common/aoc/`.

## Project Structure

```text
aoc-2026/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle/libs.versions.toml
├── common/aoc/                 # Shared utilities
│   ├── Day.kt                  # Base Day class with sample verification & timing
│   ├── Input.kt                # File/resource input reading & parsing helpers
│   ├── Grid.kt                 # Point, Direction, and 2D Grid<T> utilities
│   └── Math.kt                 # gcd, lcm, and positive modulo helpers
├── days/
│   └── day01/                  # One folder per day
│       ├── Day01.kt
│       ├── input.txt
│       └── sample.txt
├── tests/
│   └── day01/
│       └── Day01Test.kt
└── scripts/
    └── new-day.sh              # Scaffold a new day folder + test
```

## Prerequisites

You need a **JDK 21+** and **Gradle** (or IntelliJ IDEA, which can download both automatically):

- Using Homebrew:
  ```bash
  brew install openjdk@21 gradle
  ```
- Or using `mise`:
  ```bash
  mise use -g java@temurin-21 gradle@latest
  ```
- Optional: generate the Gradle wrapper once Gradle is installed:
  ```bash
  gradle wrapper
  ```

## Usage

### Create a new day

```bash
./scripts/new-day.sh 2
```

This creates `days/day02/Day02.kt`, `days/day02/input.txt`, `days/day02/sample.txt`, and `tests/day02/Day02Test.kt`.

### Run a day

- In IntelliJ IDEA: click the run gutter icon next to `fun main()` in `days/dayXX/DayXX.kt`.
- From the terminal:
  ```bash
  gradle runDay -Pday=1
  ```
  (or `./gradlew runDay -Pday=1` after generating the wrapper)

### Run tests

```bash
gradle test
gradle test --tests "day01.*"
```

## Common Helpers (`aoc.*`)

- `DayInput`: `.raw()`, `.lines()`, `.nonEmptyLines()`, `.sections()`, `.ints()`, `.longs()`, `.grid()`
- Top-level input readers: `readInput(day)`, `readSample(day)`, `readText(day)`, `readLines(day)`, `readSections(day)`, `readGrid(day)`
- Parsing extensions: `String.ints()`, `String.longs()`, `List<String>.splitByBlank()`
- 2D Grid: `Point`, `Direction` (`turnRight`, `turnLeft`, `opposite`), `Grid<T>` (`fromLines`, `neighbors4`, `neighbors8`, `find`, `findAll`)
- Math: `gcd`, `lcm`, `Iterable<Long>.lcm()`, `Int.modPositive`, `Long.modPositive`
