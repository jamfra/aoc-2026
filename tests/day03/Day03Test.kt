package day03

import aoc.readSample
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day03Test {
    @Test
    fun `part 1 matches sample`() {
         assertEquals(5, Day03.part1(readSample(3)))
    }
}
