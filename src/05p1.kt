class Microwave(var v: Int = 0) {
    private fun append(x: String) { v = (v.toString() + x).toInt() }
    private fun mul(x: String) { v *= x.toInt() }
    private fun div(x: String) { v /= x.toInt() }
    private fun replace(x: Char, y: Char) {
        v = v.toString().replace(x, y).toInt()
    }
    private fun toOct() { v = v.toString(8).toInt() }
    private fun backspace() {
        val res = v.toString().dropLast(1)
        v = if (res.isEmpty()) {
            0
        } else {
            res.toInt()
        }
    }
    fun handle(op: String) {
        if (op[0] == '*') this.mul(op.drop(1))
        else if (op[0] == '/') this.div(op.drop(1))
        else if (op.contains("->")) {
            val (left, right) = op.split("->")
            assert(left.length == 1 && right.length == 1)
            this.replace(left[0], right[0])
        }
        else if (op == "oct") this.toOct()
        else if (op == "bksp") this.backspace()
        else this.append(op)
    }
}

fun processSequence(sequence: String): Int {
    val m = Microwave()
    sequence.trim().split(" ").forEach { m.handle(it) }
    return m.v
}

fun main() {
    val ops = readInput("05")[0]
        .split(" ")
        .map { it.drop(1).dropLast(1) }

    val sequences = ops.toMutableList()
    for (op1 in ops) {
        for (op2 in ops) {
            sequences += "$op1 $op2"
        }
    }
    for (op1 in ops) {
        for (op2 in ops) {
            for (op3 in ops) {
                sequences += "$op1 $op2 $op3"
            }
        }
    }

    val uniqueResults = HashSet<Int>()
    sequences.map { processSequence(it) }.forEach { uniqueResults += it }
    uniqueResults.reduce { acc, i -> acc + i }.println()
}