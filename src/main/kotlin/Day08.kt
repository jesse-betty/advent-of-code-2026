fun day08Part1(input: List<String>): String {
    val seed = input[0].substringAfter(":").trim()
    val passwordStart = input[1].substringAfter(":").trim().toInt()
    val passwordLength = input[2].substringAfter(":").trim().toInt()
    return findPassword(seed, passwordStart, passwordLength)
}

fun day08Part2(input: List<String>): String {
    // val seed = input[0].substringAfter(":").trim()
    // val passwordStartOrigin = input[1].substringAfter(":").trim().toInt()
    // val passwordStart = passwordStartOrigin + 100000000000000
    // val passwordLength = input[2].substringAfter(":").trim().toInt()
    // return findPassword(seed, passwordStart, passwordLength)
    return ""
}

private fun findPassword(seed: String, passwordStart: Int, passwordLength: Int): String {
    val text = StringBuilder(seed)
    val neededLength = passwordStart - 1 + passwordLength
    var step = 1

    while (text.length < neededLength) {
        val startIndex = step - 1
        val reversedPart = text.substring(startIndex, startIndex + step).reversed()
        text.append(reversedPart)
        step++
    }

    val startIndex = passwordStart - 1
    return text.substring(startIndex, startIndex + passwordLength)
}

fun main() {
    val input = readInput("Day08")
    day08Part1(input).println()
    day08Part2(input).println()
}