package day02

import aoc.Day
import aoc.DayInput

object Day02 : Day(2) {
    override fun part1(input: DayInput): Int {
        return distance(input.raw())
    }

    override fun part2(input: DayInput): Int {
        val maxOrder = "rvbgyo"
        val newString = input.raw().toList().sortedBy { maxOrder.indexOf(it) }.joinToString("")

        return distance(newString)
    }

    private fun distance(input: String): Int {
        val seq = sequence {
            while (true){
                yieldAll("roygbv".toList())
            }
        }.iterator()

        var total = 0
        var counter = 0
        for (char in input) {
            while (char != seq.next() || counter == 0) {
                counter++
            }
            total += counter
            counter = 1
        }

        return total
    }
}

fun main() = Day02.run(
    samplePart1 = 23,
    samplePart2 = 103,
)
