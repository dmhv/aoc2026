import java.security.KeyException

fun main() {
    val lines = readInput("07")
    val instructions = HashMap<String, String>()
    for (l in lines) {
        val (key, value) = l.split(" is ")
        instructions[key] = value
    }
    loc("SHOVEL", instructions).println()
}

private fun loc(k: String, kv: Map<String, String>): Pair<Int, Int> {
    val s = kv[k] ?: throw KeyException("$k is missing")

    if (s.startsWith("at")) {
        val (y, x) = s
            .removePrefix("at ")
            .split(',')
            .map { it.toInt() }
        return Pair(y, x)
    }
    if (s.contains("from")) {
        val (dirs, ref) = s.split(" from ")
        val (y, x) = dirs
            .split(",")
            .map { it.replace("+", "").toInt() }
        val (refY, refX) = loc(ref, kv)
        return Pair(refY + y, refX + x)
    }
    if (s.contains("between")) {
        val (ref1, ref2) = s
            .removePrefix("between ")
            .split(" and ")
        val (refY1, refX1) = loc(ref1, kv)
        val (refY2, refX2) = loc(ref2, kv)
        return Pair((refY1 + refY2) / 2, (refX1 + refX2) / 2)
    }
    throw IllegalArgumentException("Invalid instruction: $s")
}
