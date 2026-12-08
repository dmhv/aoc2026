fun main() {
    val seed = "nctkdbwv"
    val passwordStart = 1313
    val passwordLength = 16

    var s = seed
    var i = 0
    while (s.length < (passwordLength + passwordStart)) {
        s = expand(s, i)
        i++
    }

    s.substring(passwordStart - 1, passwordStart + passwordLength - 1).println()
}

private fun expand(s: String, n: Int): String {
    if (n < 0) throw IllegalArgumentException("n must be positive")
    return s + s.substring(n, 2*n+1).reversed()
}
