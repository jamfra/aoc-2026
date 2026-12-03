package aoc

class Grid(private val rows: List<String>) {
    val height = rows.size
    val width: Int = rows.firstOrNull()?.length ?: 0

    operator fun get(p: Point) =
        rows.getOrNull(p.y)?.getOrNull(p.x)

    fun points() = sequence {
        for (x in 0 until width) for (y in 0 until height) yield(Point(x, y))
    }

    companion object {
        fun from(input: DayInput): Grid = Grid(input.lines())
    }
}

data class Point(val x: Int, val y: Int) {
    fun down(): Point = Point(x, y + 1)
    fun right(): Point = Point(x + 1, y)
    fun left(): Point = Point(x - 1, y)
    fun up(): Point = Point(x, y - 1)

    operator fun plus(other: Point) = Point(x + other.x, y + other.y)

    fun perpendicular(): Point = Point(-y, x)
}