package day01

import aoc.Day
import aoc.DayInput

object Day01 : Day(1) {
    override fun part1(input: DayInput): Int {
        return input.ints()
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedByDescending {it.value}
            .take(3)
            .map { it.key }
            .reduce(Int::times)
    }

    override fun part2(input: DayInput): Int {
        return input.ints()
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedBy {it.value}
            .take(3)
            .map { it.key }
            .reduce(Int::times)
    }
}

fun main() = Day01.run(
    samplePart1 = 186276,
    samplePart2 = 193050,
)
