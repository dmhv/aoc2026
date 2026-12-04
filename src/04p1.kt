fun main() {
    val barcodes = readInput("04")

    var total = 0
    for (b in barcodes) {
        for (patternLength in 1..b.length) {
            if (isValidInstructionLength(patternLength, b)) {
                total += patternLength
                println("$b -> $patternLength")
                break
            }
        }
    }
    total.println()
}

fun isValidInstructionLength(n: Int, s: String): Boolean {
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
