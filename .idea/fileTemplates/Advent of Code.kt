package day${Day}

import readDayInputs

fun main() {
    fun part1(input: List<String>): Int {
        return input.size
    }

    fun part2(input: List<String>): Int {
        return input.size
    }

    val (testInput, input) = readDayInputs()

    // Part 1
    if (testInput.isNotEmpty()) println("Part 1 example = " + part1(testInput))
    if (input.isNotEmpty()) println("Part 1 = " + part1(input))

    // Part 2
    if (testInput.isNotEmpty()) println("Part 2 example = " + part2(testInput))
    if (input.isNotEmpty()) println("Part 2 = " + part2(input))
}
