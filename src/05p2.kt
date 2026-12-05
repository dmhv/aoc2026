import java.util.LinkedList

fun main() {
    val ops = readInput("05")[0]
        .split(" ")
        .map { it.drop(1).dropLast(1) }

    // BFS
    val seen = HashSet<Int>()
    val queue = LinkedList<Int>()
    queue.addLast(0)
    seen.add(0)

    while (queue.isNotEmpty()) {
        val prev = queue.removeFirst()
        seen.add(prev)
        for (op in ops) {
            val m = Microwave(prev)
            m.handle(op)
            if (m.v < 1e4 && !seen.contains(m.v)) queue.addLast(m.v)
        }
    }
    seen.reduce { acc, i -> acc + i }.println()
}