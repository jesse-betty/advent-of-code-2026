import java.io.File

fun readInput(name: String): List<String> = File("inputs/$name.txt").readLines()

fun readInputText(name: String): String = File("inputs/$name.txt").readText().trimEnd()

fun Any?.println() = println(this)
