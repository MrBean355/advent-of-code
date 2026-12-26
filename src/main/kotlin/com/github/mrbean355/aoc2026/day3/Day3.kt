package com.github.mrbean355.aoc2026.day3

import com.github.mrbean355.aoc.Point
import com.github.mrbean355.aoc.Puzzle
import com.github.mrbean355.aoc.grid.CharGrid
import com.github.mrbean355.aoc.grid.Grid
import com.github.mrbean355.aoc.grid.get

private const val TREE = '#'

class Day3(private val input: Grid<Char>) : Puzzle {

    override fun part1(): Any {
        val trees = input.filter { input[it] == TREE }.toSet()

        return trees.sumOf { (x, y) ->
            var matches = 0
            val lastIndex = input.width - 1 - x

            for (increment in 1..lastIndex) {
                val right = Point(x + increment, y)
                val below = Point(x, y + increment)
                val diagonal = Point(x + increment, y + increment)

                if (right in trees && below in trees && diagonal in trees) {
                    ++matches
                }
            }
            matches
        }
    }

    override fun part2(): Any {
        return 0
    }

    companion object : Puzzle.InputTransformer<Grid<Char>> {

        override fun invoke(input: List<String>): Grid<Char> {
            return CharGrid(input)
        }
    }
}
