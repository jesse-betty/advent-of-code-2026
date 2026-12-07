fun day07Part1(input: List<String>): Pair<Int, Int>? {
    val relevantLines = filterRelevantLines(input, "SHOVEL")

    val definitions: Map<String, String> = relevantLines.associate { line ->
        val match = targetRegex.matchEntire(line.trim())!!
        match.groupValues[1] to match.groupValues[2].trim()
    }

    val coordinates = mutableMapOf<String, Pair<Int, Int>>()
    val shovelCoords = getCoordinates("SHOVEL", definitions, coordinates)

    return shovelCoords
}

fun day07Part2(input: List<String>): Pair<Int, Int>? {
    val relevantLines = filterRelevantLines(input, "X")

    val definitions: Map<String, String> = relevantLines.associate { line ->
        val match = targetRegex.matchEntire(line.trim())!!
        match.groupValues[1] to match.groupValues[2].trim()
    }

    val coordinates = mutableMapOf<String, Pair<Int, Int>>()
    val xCoords = getCoordinates("X", definitions, coordinates)

    return xCoords
}

private val targetRegex = Regex("""^([A-Z]+)\s+is\s+(.+)$""")

private fun extractTargetAndDependencies(line: String): Pair<String, List<String>> {
    val match = targetRegex.matchEntire(line.trim()) ?: return "" to emptyList()

    val target = match.groupValues[1]
    val definition = match.groupValues[2].trim()

    val dependencies = when {
        definition.startsWith("at ") -> emptyList()
        definition.contains(" from ") -> listOf(definition.substringAfter(" from ").trim())
        definition.contains("between ") && definition.contains(" and ") -> {
            val betweenPart = definition.substringAfter("between ")
            listOf(
                betweenPart.substringBefore(" and ").trim(),
                betweenPart.substringAfter(" and ").trim()
            )
        }

        else -> emptyList()
    }

    return target to dependencies
}

private fun storeNeededTargets(
    target: String,
    dependenciesMap: Map<String, List<String>>,
    neededTargets: MutableList<String>
) {
    if (target in neededTargets) return
    neededTargets.add(target)
    val dependencies = dependenciesMap[target] ?: emptyList()
    for (dependency in dependencies) {
        storeNeededTargets(dependency, dependenciesMap, neededTargets)
    }
}

private fun filterRelevantLines(input: List<String>, root: String): List<String> {
    val parsedLines = input.mapNotNull { line ->
        val (target, dependencies) = extractTargetAndDependencies(line)
        if (target.isEmpty()) null else Triple(line, target, dependencies)
    }

    val dependenciesMap: Map<String, List<String>> = parsedLines.associate { (_, target, dependencies) ->
        target to dependencies
    }

    val neededTargets = mutableListOf<String>()
    storeNeededTargets(root, dependenciesMap, neededTargets)

    return parsedLines.filter { (_, target, _) -> target in neededTargets }.map { (line, _, _) -> line }
}

private fun getCoordinates(
    name: String,
    definitions: Map<String, String>,
    coordinates: MutableMap<String, Pair<Int, Int>>
): Pair<Int, Int>? {
    coordinates[name]?.let { return it }

    val definition = definitions[name] ?: return null
    val result = when {
        definition.startsWith("at ") -> {
            val coordsPart = definition.removePrefix("at ").trim()
            val (xString, yString) = coordsPart.split(",")
            Pair(xString.trim().toInt(), yString.trim().toInt())
        }

        definition.contains(" from ") -> {
            val deltaPart = definition.substringBefore(" from ").trim()
            val source = definition.substringAfter(" from ").trim()
            val (diffXString, diffYString) = deltaPart.split(",")
            val (sourceX, sourceY) = getCoordinates(source, definitions, coordinates) ?: return null
            Pair(sourceX + diffXString.trim().toInt(), sourceY + diffYString.trim().toInt())
        }

        definition.contains("between ") && definition.contains(" and ") -> {
            val betweenPart = definition.substringAfter("between ")
            val first = betweenPart.substringBefore(" and ").trim()
            val second = betweenPart.substringAfter(" and ").trim()
            val (x1, y1) = getCoordinates(first, definitions, coordinates) ?: return null
            val (x2, y2) = getCoordinates(second, definitions, coordinates) ?: return null
            Pair((x1 + x2) / 2, (y1 + y2) / 2)
        }

        else -> null
    }

    if (result != null) {
        coordinates[name] = result
    }
    return result
}

fun main() {
    val input = readInput("Day07")
    day07Part1(input).println()
    day07Part2(input).println()
}
