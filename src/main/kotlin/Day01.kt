fun day01Part1(input: List<String>): Int {
    val counts = input.groupingBy { it }.eachCount()
    val mostUsed = counts.entries
        .sortedByDescending { it.value }
        .take(3)
        .map { it.key.toInt() }

    return mostUsed.reduce { acc, i -> acc * i }
}

fun day01Part2(input: List<String>): Int {
    val counts = input.groupingBy { it }.eachCount()
    val leastUsed = counts.entries
        .sortedBy { it.value }
        .take(3)
        .map { it.key.toInt() }
        
    return leastUsed.reduce { acc, i -> acc * i }
}

fun main() {
    val input = readInput("Day01")
    day01Part1(input).println()
    day01Part2(input).println()
}
