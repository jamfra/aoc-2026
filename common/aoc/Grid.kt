package aoc

class Grid {
    private val items: MutableList<MutableList<Char>> = mutableListOf()

    fun addRow(input: String) {
        items.add(input.toMutableList())
    }

    fun getAtLocation(point: Point): Char {
        return items[point.y][point.x]
    }

    fun height(): Int = items.size
    fun width(): Int = items[0].size

    fun points(): List<Point> {
        return (0 until height()).flatMap { y ->
            (0 until width()).map { x -> Point(x, y) }
        }
    }

    companion object {
        fun fromInputString(input: DayInput): Grid {
            val lines = input.lines()

            val grid = Grid()


            lines.forEach {
                grid.addRow(it)
            }

            return grid
        }
    }
}

data class Point(val x: Int, val y: Int) {
    fun down(): Point = Point(x, y + 1)
    fun right(): Point = Point(x + 1, y)
    fun left(): Point = Point(x - 1, y)
    fun up(): Point = Point(x, y - 1)

    fun translate(xt: Int, yt: Int): Point {
        return Point(x + xt, y + yt)
    }
}