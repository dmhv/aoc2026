/**
 * Calculate distance between two chars in a string, with non-positive distances wrapping around
 */
fun distance(fromPos: Char, toPos: Char, seq: String): Int {
    val idxPos = seq.indexOf(fromPos)
    val idxNextPos = seq.indexOf(toPos)
    val idxDiff = idxNextPos - idxPos

    return if (idxDiff > 0) {
        idxDiff
    } else {
        idxDiff + seq.length
    }
}

fun main() {
    val moveSequence = readInput("02")[0].trim().toCharArray()
    val colorToCount = moveSequence.groupBy { it }.mapValues { it.value.size }.toMutableMap()
    val colorSequence = "roygbv"

    var distanceTraveled = 0
    var pos = 'r'

    // We maximize the total distance by, first, always traveling to the same color as long as it's available,
    // and then moving to the furthest possible next color.
    // Thus, we can iterate over colors and their counts and ignore the move sequence.

    while (colorToCount.isNotEmpty()) {
        val countAtPos = colorToCount[pos] ?: break
        distanceTraveled += countAtPos * colorSequence.length
        colorToCount.remove(pos)
        println("exhausted $pos, current distance $distanceTraveled")

        // Find the next color
        var maxDistance = 0
        var nextPos = pos
        for (np in colorToCount.keys) {
            val thisDistance = distance(pos, np, colorSequence)
            if (thisDistance > maxDistance) {
                maxDistance = thisDistance
                nextPos = np
            }
        }

        // Move to the next color
        distanceTraveled += maxDistance
        colorToCount[nextPos] = colorToCount[nextPos]?.minus(1) ?: continue
        pos = nextPos
    }

    println("Final distance $distanceTraveled")
}