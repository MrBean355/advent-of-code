package com.github.mrbean355.aoc2026.day1

import com.github.mrbean355.aoc.Puzzle

class Day1(private val input: List<Int>) : Puzzle {

    override fun part1(): Any {
        return countContainerIds()
            .takeLast(3)
            .fold(1) { acc, value ->
                acc * value
            }
    }

    override fun part2(): Any {
        return countContainerIds()
            .take(3)
            .fold(1) { acc, value ->
                acc * value
            }
    }

    private fun countContainerIds(): List<Int> {
        return input.groupingBy { it }.eachCount().entries
            .sortedBy { it.value }
            .map { it.key }
    }

    companion object : Puzzle.InputTransformer<List<Int>> {

        override fun invoke(input: List<String>): List<Int> {
            return input.map(String::toInt)
        }
    }
}
