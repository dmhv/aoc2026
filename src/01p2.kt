fun main() {
    val vs = readInput("01").map { it.toInt() }
    val freqs = HashMap <Int, Int> (vs.size )
    for (v in vs) freqs[v] = (freqs[v] ?: 0)  + 1

    freqs.keys
        .sortedByDescending { -freqs.getOrDefault(it, 0) }
        .take(3)
        .reduce { acc, i -> acc * i }
        .println()
}
