class Robot {
    var distanceTraveled = 0
    var pos = 'r'
    val colorSequence = "roygbv"

    fun move(nextPos: Char) {
        val idxPos = colorSequence.indexOf(pos)
        val idxNextPos = colorSequence.indexOf(nextPos)
        val idxDiff = idxNextPos - idxPos

        distanceTraveled += if (idxDiff > 0) {
            idxDiff
        } else {
            idxDiff + colorSequence.length
        }
        pos = nextPos
    }
}

fun main() {
    val moveSequence = readInput("02")[0].trim().toCharArray()
    val robot = Robot()
    for (move in moveSequence) robot.move(move)
    robot.distanceTraveled.println()
}