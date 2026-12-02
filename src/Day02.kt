fun main() {
    fun part1(input: List<String>): Int {
        val colors = "roygbv".repeat(10000)
        var index = 0
        input[0]
            .toCharArray()
            .forEach {
                index = colors.indexOf(it, index + 1)
            }
        return index
    }

    fun part2(input: List<String>): Int {
        val colors = "roygbv".repeat(10000)
        var index = 0
        input[0]
            .toCharArray()
            .sortedBy { "rvbgyo".indexOf(it) }
            .forEach {
                index = colors.indexOf(it, index + 1)
            }
        return index
    }

    val input = readInput("Day02")
    part1(input).println()
    part2(input).println()
}

fun mainGolfcoder() {
    val colors = "roygbv".repeat(10000)
    var index = 0
    readln()
        .toCharArray()
        .sortedBy { "rvbgyo".indexOf(it) }
        .forEach {
            index = colors.indexOf(it, index + 1)
        }
    println(index)
}
