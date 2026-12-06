import kotlin.math.sqrt

fun main() {
    val lines = readInput("06")
    val neighbors = createAdjacencyMap(lines)
    val gridSize = sqrt(neighbors.keys.size.toDouble()).toInt()

    val knownGridPositions = mapOf(
        0 to Pair(47, 30),
        1 to Pair(29, 59),
        2 to Pair(56, 35),
    )

    val corners = neighbors.filter { it.value.size == 2 }.keys.toList()

    val (dist, prev) = floydWarshall(neighbors)

    // go through each corner, treating it as the top-left one
    for (corner in corners) {
        val grid = Array(gridSize) { Array(gridSize) { -1 } }
        grid[0][0] = corner

        // top-right and bottom-left corners will be at a distance of `gridSize-1` from top-left
        val options = mutableListOf<Int>()
        for (otherCorner in corners) {
            if (corner == otherCorner) continue
            if (dist[corner][otherCorner] == gridSize - 1) options.add(otherCorner)
        }
        if (options.size != 2) throw Error("Expected exactly two options for top-right and bottom-left corners")

        for ((topRight, bottomLeft) in listOf(
            listOf(options[0], options[1]),
            listOf(options[1], options[0])
        )) {
            // fill top edge
            var path = findPath(corner, topRight, prev)
            for (i in 1..<gridSize) grid[0][i] = path[i]
            // fill left edge
            path = findPath(corner, bottomLeft, prev)
            for (i in 1..<gridSize) grid[i][0] = path[i]

            var (iTarget, jTarget) = listOf(-1, -1)  // target loc in grid coords

            // offsets between expected positions of the known elements and the actual positions
            val iOffsets = mutableSetOf<Int>()
            val jOffsets = mutableSetOf<Int>()

            // backfill the rest of the grid
            for (i in 1..<gridSize) {
                for (j in 1..<gridSize) {
                    // find the node at (i,j) by the intersection of the neighbors of nodes (i-1,j) and (i,j-1)
                    val nodeToTop = grid[i-1][j]
                    val nodeToLeft = grid[i][j-1]
                    val intersectionNodes = neighbors[nodeToTop]!!
                        .intersect(neighbors[nodeToLeft]!!)
                        .minus(grid[i-1][j-1])
                    val thisNode = intersectionNodes.first()
                    grid[i][j] = thisNode

                    if (thisNode == 1680) {
                        iTarget = i
                        jTarget = j
                    }

                    if (knownGridPositions.containsKey(thisNode)) {
                        val (iExpected, jExpected) = knownGridPositions[thisNode]!!
                        iOffsets.add(iExpected - i)
                        jOffsets.add(jExpected - j)
                    }
                }
            }

            // win condition: if iOffsets and jOffsets each contain one unique element
            if (iOffsets.size == 1 && jOffsets.size == 1) {
                val iTargetExpected = iTarget + iOffsets.first()
                val jTargetExpected = jTarget + jOffsets.first()
                println("Target node found at: $iTargetExpected,$jTargetExpected")
                return
            }
        }
    }
}

private fun createAdjacencyMap(lines: List<String>): Map<Int, Set<Int>> {
    val neighbors = HashMap<Int, Set<Int>>()
    lines.forEach {
        val (from, toList) = it.split("-")
        var intFrom = from.toInt() - 1
        if (intFrom == 2025) intFrom = 1680
        // At least in my task, it was a 41x41 grid, so 1681 elements.
        // It appears that the last element was changed to 2026 to fit the year,
        // thus I am undoing that here (and obviously adjusting for 0-indexing).

        for (to in toList.split(",")) {
            var intTo = to.toInt() - 1
            if (intTo == 2025) intTo = 1680
            neighbors[intFrom] = neighbors[intFrom]?.plus(intTo) ?: setOf(intTo)
            neighbors[intTo] = neighbors[intTo]?.plus(intFrom) ?: setOf(intFrom)
        }
    }
    return neighbors
}

/**
 * https://en.wikipedia.org/wiki/Floyd%E2%80%93Warshall_algorithm
 * Let `|V|` be the number of vertices in the graph.
 * Returns:
 * - `dist`: `|V|x|V|` array of distances between vertices
 * - `prev`: `|V|x|V|` array; `prev[u][v]` holds the penultimate vertex on the path from `u` to `v`
 *            except `prev[v][v] === v`.
 */
private fun floydWarshall(adj: Map<Int, Set<Int>>): Pair<Array<Array<Int>>, Array<Array<Int>>> {
    val cntNodes = adj.keys.size

    val dist = Array(cntNodes) { Array(cntNodes) { 9999 } }
    val prev = Array(cntNodes) { Array(cntNodes) { -1 } }

    val edges = HashSet<Pair<Int, Int>>()
    for (key in adj.keys) {
        for (other in adj[key]!!) {
            edges.add(Pair(key, other))
        }
    }

    // initialize edge connections
    for ((u, v) in edges) {
        dist[u][v] = 1
        prev[u][v] = u
    }

    // initialize node-to-itself connections
    for (v in adj.keys) {
        dist[v][v] = 0
        prev[v][v] = v
    }

    for (k in 0..<cntNodes) {
        for (i in 0..<cntNodes) {
            for (j in 0..<cntNodes) {
                if (dist[i][j] > dist[i][k] + dist[k][j]) {
                    dist[i][j] = dist[i][k] + dist[k][j]
                    prev[i][j] = prev[k][j]
                }
            }
        }
    }
    return Pair(dist, prev)
}

/**
 * Back-tracks the `prev` array to find the path `start -> ... -> end`
 */
private fun findPath(start: Int, end: Int, prev: Array<Array<Int>>): List<Int> {
    var v = end

    if (prev[start][v] == -1) return listOf()
    val p = mutableListOf(v)
    while (start != v) {
        v = prev[start][v]
        p.addFirst(v)
    }
    return p
}
