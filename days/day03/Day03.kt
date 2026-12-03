package day03

import aoc.Day
import aoc.DayInput
import aoc.Grid
import aoc.Point

object Day03 : Day(3) {
    override fun part1(input: DayInput): Int =
        Forest(Grid.from(input)).countSquares()

    override fun part2(input: DayInput): Int =
        Forest(Grid.from(input)).countSquares(includeTilted = true)
}

private class Forest(private val grid: Grid) {
    fun countSquares(includeTilted: Boolean = false): Int {
        val sides = sideVectors(includeTilted)
        return grid.points()
            .filter(::isTree)
            .sumOf { countSquaresAt(it, sides) }
    }

    private fun countSquaresAt(origin: Point, sides: List<Point>): Int =
        sides.count { isSquareOfTrees(Square(origin, it)) }

    private fun sideVectors(includeTilted: Boolean): List<Point> {
        val maxSpan = maxOf(grid.width, grid.height) - 1
        return (1..maxSpan).flatMap { dx ->
            val maxDy = if (includeTilted) maxSpan - dx else 0
            (0..maxDy).map { dy -> Point(dx, dy) }
        }
    }

    private fun isTree(point: Point): Boolean = grid[point] == '#'

    private fun isSquareOfTrees(square: Square): Boolean = square.corners.all(::isTree)
}

private data class Square(val origin: Point, val side: Point) {
    val corners: List<Point>
        get() {
            val perp = side.perpendicular()
            return listOf(origin, origin + side, origin + side + perp, origin + perp)
        }
}

fun main() = Day03.run(
    samplePart1 = 91,
    samplePart2 = 196,
)
