package aoc

import kotlin.time.measureTimedValue
abstract class Day(val day: Int) {
    protected val input: DayInput = DayInput(day, "input.txt")
    protected val sample: DayInput = DayInput(day, "sample.txt")

    abstract fun part1(input: DayInput): Any?

    open fun part2(input: DayInput): Any? = null

    fun run(samplePart1: Any? = null, samplePart2: Any? = null) {
        println("=== Advent of Code 2026 - Day ${day.toString().padStart(2, '0')} ===")
        runPart(partNumber = 1, expectedSample = samplePart1) { part1(it) }
        runPart(partNumber = 2, expectedSample = samplePart2) { part2(it) }
    }

    private fun runPart(
        partNumber: Int,
        expectedSample: Any?,
        solve: (DayInput) -> Any?,
    ) {
        if (!sample.isBlank()) {
            val (sampleResult, sampleTime) = measureTimedValue { solve(sample) }
            if (sampleResult != null) {
                val status = when (expectedSample) {
                    null -> ""
                    sampleResult -> " [PASS]"
                    else -> " [FAIL: expected $expectedSample]"
                }
                println("Part $partNumber (sample): $sampleResult$status ($sampleTime)")
            }
        }

        if (input.isBlank()) {
            println("Part $partNumber (input):  <days/${dayFolder(day)}/input.txt is empty>")
            return
        }

        val (result, elapsed) = measureTimedValue { solve(input) }
        if (result == null) {
            println("Part $partNumber (input):  <not implemented>")
        } else {
            println("Part $partNumber (input):  $result ($elapsed)")
        }
    }
}
