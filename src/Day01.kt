fun main() {
    fun part1(input: List<String>): Int {
        return input
            .groupBy { it }
            .toList()
            .sortedByDescending { it.second.count() }
            .take(3)
            .fold(1) { acc, pair -> acc * pair.first.toInt() }
    }

    fun part2(input: List<String>): Int {
        return input
            .groupBy { it }
            .toList()
            .sortedByDescending { it.second.count() }
            .takeLast(3)
            .fold(1) { acc, pair -> acc * pair.first.toInt() }
    }

    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}

/* Golfcoder template:
fun main() = println(generateSequence(::readln)
    .groupBy { it }
    .entries
    .sortedByDescending { it.value.count() }
    .take(3)
    .map { it.key.toInt() }
    .reduce(Int::times)
)
 */
