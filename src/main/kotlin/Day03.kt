fun day03Part1(input: List<String>): Int {
    var totalSquares = 0
    for (row in input.indices) {
        for (column in input[row].indices) {
            if (input[row][column] == '#') {
                totalSquares += countSquaresAt(input, row, column)
            }
        }
    }
    return totalSquares
}

data class Coord(val row: Int, val col: Int)

fun day03Part2(input: List<String>): Int {
    var totalSquares = 0

    for (row1 in input.indices) {
        for (column1 in input[row1].indices) {
            if (input[row1][column1] != '#') continue
            val treeA = Coord(row1, column1)

            for (row2 in input.indices) {
                for (column2 in input[row2].indices) {
                    if (row1 == row2 && column1 == column2) continue
                    if (input[row2][column2] != '#') continue
                    val treeB = Coord(row2, column2)
                    val dr = treeB.row - treeA.row
                    val dc = treeB.col - treeA.col
                    val turn90degrees = Coord(-dc, dr)
                    val treeC = Coord(treeB.row + turn90degrees.row, treeB.col + turn90degrees.col)
                    val treeD = Coord(treeA.row + turn90degrees.row, treeA.col + turn90degrees.col)
                    if (treeC.row in input.indices && treeC.col in input[treeC.row].indices &&
                        treeD.row in input.indices && treeD.col in input[treeD.row].indices &&
                        input[treeC.row][treeC.col] == '#' && input[treeD.row][treeD.col] == '#'
                    ) {
                        totalSquares += 1
                    }
                }
            }
        }
    }

    return totalSquares / 4
}

private fun countSquaresAt(input: List<String>, row: Int, column: Int): Int {
    val maxSize = minOf(input.lastIndex - row, input[row].lastIndex - column)
    var count = 0

    for (size in 1..maxSize) {
        val hasBottomLeft = input[row + size][column] == '#'
        val hasTopRight = input[row][column + size] == '#'
        val hasBottomRight = input[row + size][column + size] == '#'

        if (hasBottomLeft && hasTopRight && hasBottomRight) {
            count += 1
        }
    }

    return count
}

fun main() {
    val input = readInput("Day03")
    day03Part1(input).println()
    day03Part2(input).println()
}
