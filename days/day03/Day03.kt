package day03

import aoc.Day
import aoc.DayInput
import aoc.Grid
import aoc.Point

object Day03 : Day(3) {
    override fun part1(input: DayInput): Int =
        Forest.fromInput(input).findSquares()

    override fun part2(input: DayInput): Int =
        Forest.fromInput(input).findSquares(withRotations = true)
}

class Forest(val grid: Grid) {
    fun findSquares(withRotations: Boolean = false): Int {
        return grid.points().filter { isTree(it) }
            .fold(0) { acc, point -> acc + squaresFromLocation(point, withRotations) }
    }

    fun isTree(point: Point): Boolean {
        return grid.getAtLocation(point) == '#'
    }

    fun squaresFromLocation(point: Point, withRotations: Boolean = false): Int {
        var result = 0
        val gw = grid.width() - 1
        val gh = grid.height() - 1

        for (i in 1..gw) {
            var corners =
                Square(point, point.translate(i, 0), point.translate(i, i), point.translate(0, i))
            if (corners.inBounds(gh) && isSquareOfTrees(corners)) {
                result += 1
            }

            if (!withRotations) {
                continue
            }

            corners = corners.rotateAroundFixedPoint()

            while (!corners.upRight()) {
                if (corners.inBounds(gh) && isSquareOfTrees(corners)) {
                    result += 1
                }
                corners = corners.rotateAroundFixedPoint()
            }
        }

        return result
    }

    fun isSquareOfTrees(square: Square): Boolean {
        return square.points().all { isTree(it) }
    }

    companion object {
        fun fromInput(input: DayInput): Forest {
            return Forest(Grid.fromInputString(input))
        }
    }
}

class Square(val tl: Point, val tr: Point, val br: Point, val bl: Point) {
    fun rotateAroundFixedPoint(): Square {
        return Square(tl.right().left(), tr.down().left(), br.left().left(), bl.up().left())
    }

    fun inBounds(size: Int): Boolean {
        return this.points().all { (x, y) -> x in 0..size && y in 0..size }
    }

    fun upRight(): Boolean {
        return tl.y == tr.y || tl.y == br.y || tl.y == bl.y
    }

    fun points(): List<Point> {
        return listOf(tl, tr, br, bl)
    }
}

fun main() = Day03.run(
    samplePart1 = 91,
    samplePart2 = 196,
)
