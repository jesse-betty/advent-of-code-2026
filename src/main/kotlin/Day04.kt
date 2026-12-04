fun day04Part1(input: List<String>): Int {
    var totalInstructions = 0

    for (barcode in input) {
        if (barcode.all { it == '?' } || barcode.length == 1) {
            totalInstructions += 1
            continue
        }

        var foundShorter = false
        for (steplength in 1 until barcode.length) {
            var isValid = true

            for (barcodeIndex in 0 until steplength) {
                var expectedColor: Char? = null
                for (i in barcodeIndex until barcode.length step steplength) {
                    val char = barcode[i]
                    if (char != '?') {
                        if (expectedColor == null) {
                            expectedColor = char
                        } else if (expectedColor != char) {
                            isValid = false
                            break
                        }
                    }
                }
                if (!isValid) break
            }

            if (isValid) {
                totalInstructions += steplength
                foundShorter = true
                break
            }
        }

        if (!foundShorter) {
            totalInstructions += barcode.length
        }
    }

    return totalInstructions
}

fun day04Part2(input: List<String>): Int {
    val largeBarcode = input.map { it.replace(Regex("\\r?\\n"), "") }.joinToString("")
    return day04Part1(listOf(largeBarcode))
}

fun main() {
    val input = readInput("Day04")
    day04Part1(input).println()
    day04Part2(input).println()
}