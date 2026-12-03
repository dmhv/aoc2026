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

    // Iterating over each tree and treating it as a potential top-left corner of a square,
    // then checking if all other corners also have trees
    var squares = 0
    for (squareSize in 1..min(maxRow, maxCol)) {
        for ((top, left) in trees) {
            if (
                (trees.contains(Pair(top, left + squareSize))) &&  // top-right
                (trees.contains(Pair(top + squareSize, left))) &&  // bottom-left
                (trees.contains(Pair(top + squareSize, left + squareSize))) // bottom-right
            ) squares++
        }
    }
    println("Found $squares squares")
}