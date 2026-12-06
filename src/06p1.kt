fun main() {
    val lines = readInput("06")
    var neighbors = createAdjacencyMap(lines)

    println("Before peeling: ${neighbors.keys.size} nodes")

    var i = 0
    while (true) {
        neighbors = peelOuterLayer(neighbors)
        println("..after peeling ${++i} layers: ${neighbors.keys.size} nodes")

        if (neighbors.keys.size == 1) {
            println("Final node: ${neighbors.keys.first()}")
            break
        }
    }
}

/**
 * Assumes lattice-like structure of the graph.
 * Removes all nodes which are not in the middle (have fewer than 4 neighbors).
 */
private fun peelOuterLayer(m: Map<Int, Set<Int>>): Map<Int, Set<Int>> {
    val outerLayer = m.filter { it.value.size < 4 }.keys
    val tmp = m.filter { !outerLayer.contains(it.key) }.toMutableMap()
    for (key in tmp.keys) tmp[key] = tmp[key]?.minus(outerLayer) ?: setOf()
    return tmp
}

private fun createAdjacencyMap(lines: List<String>): Map<Int, Set<Int>> {
    val neighbors = HashMap<Int, Set<Int>>()
    lines.forEach {
        val (from, toList) = it.split("-")
        val intFrom = from.toInt()
        assert(from.length == 1)
        for (to in toList.split(",")) {
            assert(to.length == 1)
            val intTo = to.toInt()
            neighbors[intFrom] = neighbors[intFrom]?.plus(intTo) ?: setOf(intTo)
            neighbors[intTo] = neighbors[intTo]?.plus(intFrom) ?: setOf(intFrom)
        }
    }
    return neighbors
}
