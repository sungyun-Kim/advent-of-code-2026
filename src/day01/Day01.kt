package day01

import println
import readDayInputs

const val MAX_NUMBER = 999

fun main() {

    fun getSortedIdsByFrequency(input: List<String>): List<Int> {
        val counts = IntArray(MAX_NUMBER + 1)

        for (line in input)
            counts[line.toInt()]++

        return counts.indices
            .filter { counts[it] > 0 }
            .sortedByDescending { counts[it] }
    }

    fun part1(input: List<String>): Int =
        getSortedIdsByFrequency(input)
            .take(3)
            .reduce(Int::times)

    fun part2(input: List<String>): Int =
        getSortedIdsByFrequency(input)
            .takeLast(3)
            .reduce(Int::times)

    val (testInput, input) = readDayInputs()

    // Part 1
    if (testInput.isNotEmpty()) println("Part 1 example = ${part1(testInput)}")
    if (input.isNotEmpty()) println("Part 1 = ${part1(input)}")

    // Part 2
    if (testInput.isNotEmpty()) println("Part 2 example = ${part2(testInput)}")
    if (input.isNotEmpty()) println("Part 2 = ${part2(input)}")
}
