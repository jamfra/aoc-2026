#!/usr/bin/env bash
set -euo pipefail

if [[ $# -ne 1 ]] || ! [[ "$1" =~ ^[0-9]+$ ]]; then
  echo "Usage: $0 <day-number> (e.g. $0 2)" >&2
  exit 1
fi

DAY_NUM=$((10#$1))
if (( DAY_NUM < 1 || DAY_NUM > 25 )); then
  echo "Day number must be between 1 and 25" >&2
  exit 1
fi

PADDED=$(printf "%02d" "$DAY_NUM")
DAY_DIR="days/day${PADDED}"
TEST_DIR="tests/day${PADDED}"

if [[ -e "$DAY_DIR" ]]; then
  echo "Error: $DAY_DIR already exists." >&2
  exit 1
fi

mkdir -p "$DAY_DIR" "$TEST_DIR"

cat > "${DAY_DIR}/Day${PADDED}.kt" <<EOF
package day${PADDED}

import aoc.Day
import aoc.DayInput

object Day${PADDED} : Day(${DAY_NUM}) {
    override fun part1(input: DayInput): Any {
        TODO("Implement Day ${DAY_NUM} Part 1")
    }

    override fun part2(input: DayInput): Any? = null
}

fun main() = Day${PADDED}.run(
    samplePart1 = null,
    samplePart2 = null,
)
EOF

: > "${DAY_DIR}/input.txt"
: > "${DAY_DIR}/sample.txt"

cat > "${TEST_DIR}/Day${PADDED}Test.kt" <<EOF
package day${PADDED}

import aoc.readSample
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day${PADDED}Test {
    @Test
    fun \`part 1 matches sample\`() {
        // assertEquals(expected, Day${PADDED}.part1(readSample(${DAY_NUM})))
    }
}
EOF

echo "Created ${DAY_DIR}/ and ${TEST_DIR}/"
