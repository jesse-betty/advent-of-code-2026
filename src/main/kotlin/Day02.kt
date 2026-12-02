fun day02Part1(input: List<String>): Int {
    val waypoints = getWaypoints()
    var position = 0

    for (char in input.first()) {
        val targetColorIndex = waypoints.getValue(char)
        position = nextPosition(position, targetColorIndex)
    }

    return position
}

fun day02Part2(input: List<String>): Int {
    val rearrangedInput = rearrangeInput(input)
    return day02Part1(rearrangedInput)
}


private fun getWaypoints(): Map<Char, Int> {
    val waypoints = listOf('r', 'o', 'y', 'g', 'b', 'v')
    return waypoints.mapIndexed { index, letter -> letter to index }.toMap()
}

private fun nextPosition(currentPosition: Int, targetColorIndex: Int): Int {
    val currentColor = currentPosition % 6

    return if (targetColorIndex > currentColor) {
        currentPosition + (targetColorIndex - currentColor)
    } else if (targetColorIndex < currentColor) {
        currentPosition + (6 - currentColor + targetColorIndex)
    } else {
        currentPosition + 6
    }
}

private fun rearrangeInput(input: List<String>): List<String> {
    val optimalOrder = listOf('r', 'v', 'b', 'g', 'y', 'o')
    val rearranged = input.first().toList().sortedBy { optimalOrder.indexOf(it) }.joinToString("")
    return listOf(rearranged)
}

fun main() {
    val input = readInput("Day02")
    day02Part1(input).println()
    day02Part2(input).println()
}

