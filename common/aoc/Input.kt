package aoc

import java.nio.file.Files
import java.nio.file.Path

fun dayFolder(day: Int): String = "day${day.toString().padStart(2, '0')}"

class DayInput(
    val day: Int,
    val fileName: String = "input.txt",
) {
    private val folder = dayFolder(day)

    private fun localPath(): Path = Path.of("days", folder, fileName)

    private fun resourcePath(): String = "/$folder/$fileName"

    fun exists(): Boolean =
        Files.isRegularFile(localPath()) || DayInput::class.java.getResource(resourcePath()) != null

    fun isBlank(): Boolean = !exists() || raw().isBlank()

    fun raw(): String {
        val path = localPath()
        val content = if (Files.isRegularFile(path)) {
            Files.readString(path)
        } else {
            DayInput::class.java.getResourceAsStream(resourcePath())
                ?.bufferedReader()
                ?.use { it.readText() }
                ?: error("Input file not found: days/$folder/$fileName")
        }
        return content.replace("\r\n", "\n").trimEnd('\n')
    }

    fun lines(): List<String> {
        val text = raw()
        return if (text.isEmpty()) emptyList() else text.split('\n')
    }

    fun nonEmptyLines(): List<String> = lines().filter { it.isNotBlank() }

    fun sections(): List<List<String>> = lines().splitByBlank()

    fun ints(): List<Int> = nonEmptyLines().map { it.trim().toInt() }

    fun longs(): List<Long> = nonEmptyLines().map { it.trim().toLong() }
}

fun readInput(day: Int, fileName: String = "input.txt"): DayInput = DayInput(day, fileName)

fun readSample(day: Int, fileName: String = "sample.txt"): DayInput = DayInput(day, fileName)

fun readText(day: Int, fileName: String = "input.txt"): String = DayInput(day, fileName).raw()

fun readLines(day: Int, fileName: String = "input.txt"): List<String> = DayInput(day, fileName).lines()

fun readSections(day: Int, fileName: String = "input.txt"): List<List<String>> =
    DayInput(day, fileName).sections()

fun List<String>.splitByBlank(): List<List<String>> {
    val result = mutableListOf<List<String>>()
    var current = mutableListOf<String>()
    for (line in this) {
        if (line.isBlank()) {
            if (current.isNotEmpty()) {
                result.add(current)
                current = mutableListOf()
            }
        } else {
            current.add(line)
        }
    }
    if (current.isNotEmpty()) {
        result.add(current)
    }
    return result
}
