package day01

import aoc.readSample
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day01Test {
    @Test
    fun `part 1 matches sample`() {
        assertEquals(3, Day01.part1(readSample(1)))
    }
}
