fun main() {
    val longBarcode = readInput("04").reduce { acc, string -> acc + string }
    for (patternLength in 1..longBarcode.length) {
        if (isValidPatternLength(patternLength, longBarcode)) {
            println("$patternLength")
            break
        }
    }
}

