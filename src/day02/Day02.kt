package day02

import println
import readDayInputs

fun main() {

    fun getMatchedNumber(input: Char): Int {
        when (input) {
            'r' -> return 0
            'o' -> return 1
            'y' -> return 2
            'g' -> return 3
            'b' -> return 4
            'v' -> return 5
        }

        return -1
    }

    fun getDistance(current: Int, target: Int): Int {
        val diff = target - current
        return if (diff > 0) diff else diff + 6
    }

    fun consumeNextTarget(
        current: Int,
        remaining: IntArray
    ): Pair<Int, Int> {
        var maxDistance = 0
        var nextTarget = -1

        for (target in remaining.indices) {

            if (remaining[target] <= 0) continue

            val distance = getDistance(current, target)

            if (distance > maxDistance) {
                nextTarget = target
                maxDistance = distance
            }
        }

        remaining[nextTarget]--

        return nextTarget to maxDistance
    }

    fun part1(input: List<String>): Int {

        var answer = 0
        val program = input[0]
        var current = getMatchedNumber('r')

        for (color in program) {
            val target = getMatchedNumber(color)
            answer += getDistance(current, target)
            current = target
        }

        return answer
    }

    fun part2(input: List<String>): Int {
        val program = input[0]
        val remaining = IntArray(6)

        var answer = 0
        var current = getMatchedNumber('r')

        for (color in program)
            remaining[getMatchedNumber(color)]++

        repeat(program.length) {
            val (target, distance) = consumeNextTarget(current, remaining)
            current = target
            answer += distance
        }

        return answer
    }

    val (testInput, input) = readDayInputs()

    // Part 1
    if (testInput.isNotEmpty()) println("Part 1 example = ${part1(testInput)}")
    if (input.isNotEmpty()) println("Part 1 = ${part1(input)}")

    // Part 2
    if (testInput.isNotEmpty()) println("Part 2 example = ${part2(testInput)}")
    if (input.isNotEmpty()) println("Part 2 = ${part2(input)}")
}
