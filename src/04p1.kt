fun main() {
    val barcodes = readInput("04")

    var total = 0
    for (b in barcodes) {
        for (patternLength in 1..b.length) {
            if (isValidPatternLength(patternLength, b)) {
                total += patternLength
                println("$b -> $patternLength")
                break
            }
        }
    }
    total.println()
}

/**
 * Pattern length `n` is valid iff for each index position of the pattern
 * the number of unique characters in the string `s` at all the indices that the given
 * position of the repeated pattern matches is equal to:
 *  1 (then that character has to be at that index of the pattern) or
 *  0 (then we don't care which character goes there).
 *
 * Example: `s` = `??b??v??`, pattern length `n` = `2`.
 * Position `0` of the pattern => we take elements of `s` with indices `0, 2, 4, 6`;
 * the only unique character there is `b`.
 * Position `1` of the pattern => we take elements of `s` with indices `1, 3, 5, 7`;
 * the only unique character there is `v`.
 * Thus, the pattern length is valid, and the pattern itself is `bv`,
 * although we don't care about it in this task.
 */
fun isValidPatternLength(n: Int, s: String): Boolean {
    if (n <= 0) throw Error("Invalid length $n, expected a positive integer")
    val chars = s.toCharArray()

    for (pos in 1..n) {
        val charsAtPos = chars
            .filterIndexed { i, c -> ((pos + i) % n == 0) && (c != '?') }
            .toSet()
        if (charsAtPos.size > 1) return false
    }
    return true
}
