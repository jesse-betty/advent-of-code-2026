fun day06Part1(input: List<String>): Int {
    val neighborsByLightId = buildNeighborsMap(input)
    val cornerLightIds = neighborsByLightId
        .filterValues { it.size == 2 }
        .keys

    for (candidateCenterId in neighborsByLightId.keys) {
        val distances = distancesFrom(candidateCenterId, neighborsByLightId)
        val cornerDistances = cornerLightIds.mapNotNull { distances[it] }

        if (cornerDistances.size == 4 && cornerDistances.distinct().size == 1) {
            return candidateCenterId
        }
    }

    error("No valid center found")
}

fun day06Part2(input: List<String>): Int {
    return 0
}
private fun buildNeighborsMap(input: List<String>): Map<Int, Set<Int>> {
    val neighborsByLightId = mutableMapOf<Int, MutableSet<Int>>()

    fun connectLights(firstLightId: Int, secondLightId: Int) {
        neighborsByLightId.computeIfAbsent(firstLightId) { mutableSetOf() }.add(secondLightId)
        neighborsByLightId.computeIfAbsent(secondLightId) { mutableSetOf() }.add(firstLightId)
    }

    for (rawLine in input) {
        val trimmedLine = rawLine.trim()
        if (trimmedLine.isEmpty()) continue

        val (sourcePart, connectedPart) = trimmedLine.split("-")
        val sourceLightId = sourcePart.trim().toInt()
        val connectedLightIds = connectedPart.split(",")
            .map { it.trim().toInt() }

        for (targetLightId in connectedLightIds) {
            connectLights(sourceLightId, targetLightId)
        }
    }

    return neighborsByLightId
}

private fun distancesFrom(
    startLightId: Int,
    neighborsByLightId: Map<Int, Set<Int>>
): Map<Int, Int> {
    val distances = mutableMapOf(startLightId to 0)
    val queue = ArrayDeque<Int>().apply { add(startLightId) }

    while (queue.isNotEmpty()) {
        val currentId = queue.removeFirst()
        val currentDistance = distances.getValue(currentId)

        for (neighborId in neighborsByLightId[currentId].orEmpty()) {
            if (neighborId !in distances) {
                distances[neighborId] = currentDistance + 1
                queue.add(neighborId)
            }
        }
    }

    return distances
}

fun main() {
    val input = readInput("Day06")
    day06Part1(input).println()
    day06Part2(input).println()
}
