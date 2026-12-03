import kotlin.math.min

fun main() {
    val trees = HashSet<Pair<Int, Int>>()
    readInput("03")
        .forEachIndexed { r, line ->
            line.forEachIndexed { c, char ->
                if (char == '#') trees.add(Pair(r, c))
            }
        }

    val maxRow = trees.maxBy { it.first }.first
    val maxCol = trees.maxBy { it.second }.second
    println("Max tree indices: $maxRow, $maxCol")

    var squares = 0
    for (squareSize in 1..min(maxRow, maxCol)) {
        for ((top, left) in trees) {
            if (!trees.contains(Pair(top, left + squareSize))) continue
            if (!trees.contains(Pair(top + squareSize, left))) continue
            if (!trees.contains(Pair(top + squareSize, left + squareSize))) continue
            squares++
        }
    }
    println("Found $squares squares")
}