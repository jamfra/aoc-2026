package aoc

class Grid(private val rows: List<String>) {
    val height = rows.size
    val width: Int = rows.firstOrNull()?.length ?: 0

    operator fun get(p: Point): Char? =
        rows.getOrNull(p.y)?.getOrNull(p.x)

    fun points(): Sequence<Point> = sequence {
        for (y in 0 until width) for (x in 0 until height) yield(Point(x, y))
    }

    companion object {
        fun from(input: DayInput): Grid = Grid(input.lines())
    }
}

data class Point(val x: Int, val y: Int) {
    operator fun plus(other: Point) = Point(x + other.x, y + other.y)

    fun perpendicular(): Point = Point(-y, x)
}