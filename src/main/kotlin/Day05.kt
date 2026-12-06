fun day05Part1(input: List<String>): Int {
    val parsedInput = parseInput(input)
    return sumReachable(parsedInput, maxPresses = 3)
}

fun day05Part2(input: List<String>): Int {
    return 0
}

private fun pressButton(current: Int, button: String): Int {
    val content = button.removeSurrounding("[", "]")

    return when {
        content == "bksp" -> {
            if (current < 10) 0 else current / 10
        }
        content == "oct" -> {
            Integer.toOctalString(current).toInt()
        }
        content.startsWith("*") -> {
            val factor = content.drop(1).toInt()
            current * factor
        }
        content.startsWith("/") -> {
            val divisor = content.drop(1).toInt()
            current / divisor
        }
        "->" in content -> {
            val (from, to) = content.split("->")
            current.toString().replace(from, to).toInt()
        }
        else -> {
            if (current == 0) content.toInt()
            else "$current$content".toInt()
        }
    }
}

private fun sumReachable(parsedInput: List<String>, maxPresses: Int): Int {
    val allReachable = mutableSetOf(0)
    var currentValues = setOf(0)

    repeat(maxPresses) {
        val nextValues = mutableSetOf<Int>()
        for (value in currentValues) {
            for (button in parsedInput) {
                val nextValue = pressButton(value, button)
                if (allReachable.add(nextValue)) {
                    nextValues.add(nextValue)
                }
            }
        }
        currentValues = nextValues
    }

    return allReachable.sum()
}

private fun parseInput(input: List<String>): List<String> {
    val regex = Regex("""\[[^\]]+\]""")
    return input.flatMap { line ->
        regex.findAll(line).map { it.value }.toList()
    }
}

fun main() {
    val input = readInput("Day05")
    day05Part1(input).println()
    day05Part2(input).println()
}
