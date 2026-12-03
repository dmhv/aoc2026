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
    // r in the first loop corresponds to the rotation of the map
    for (r in 0..min(maxRow, maxCol)) {
        for (squareSize in 1..(min(maxRow, maxCol) - r)) {
            for ((top, left) in trees) {
                if (  // quick out-of-bounds check cuts the total runtime by about 70%
                    (left - r < 0) ||
                    (top + squareSize + r > maxRow) ||
                    (left + squareSize > maxCol)
                ) continue
                if (  // .containsAll is actually slower here
                    (trees.contains(Pair(top + r, left + squareSize))) &&  // top-right
                    (trees.contains(Pair(top + squareSize, left - r))) &&  // bottom-left
                    (trees.contains(Pair(top + squareSize + r, left + squareSize - r))) // bottom-right
                ) squares++
            }
        }
    }
    println("Found $squares squares")
}