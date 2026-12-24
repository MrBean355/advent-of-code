package com.github.mrbean355.aoc2026.day2

import com.github.mrbean355.aoc.Puzzle

private const val WAYPOINTS = "roygbv"
private const val START = 0

class Day2(private val input: List<Int>) : Puzzle {

    override fun part1(): Any {
        return (listOf(START) + input).findDistance()
    }

    override fun part2(): Any {
        val input = input.toMutableList()
        var current = START
        var distance = 0

        while (input.isNotEmpty()) {
            val next = input.findLongestDistance(current)
            distance += findDistanceBetween(current, next)
            input.remove(next)
            current = next
        }

        return distance
    }

    private fun List<Int>.findDistance(): Int {
        return zipWithNext().fold(0) { acc, (first, second) ->
            acc + findDistanceBetween(first, second)
        }
    }

    private fun findDistanceBetween(from: Int, to: Int): Int {
        val diff = to - from
        return if (diff <= 0) diff + WAYPOINTS.length else diff
    }

    private fun List<Int>.findLongestDistance(from: Int): Int {
        return maxBy { candidate ->
            findDistanceBetween(from, candidate)
        }
    }

    companion object : Puzzle.InputTransformer<List<Int>> {

        override fun invoke(input: List<String>): List<Int> {
            return input.single().map(WAYPOINTS::indexOf)
        }
    }
}
