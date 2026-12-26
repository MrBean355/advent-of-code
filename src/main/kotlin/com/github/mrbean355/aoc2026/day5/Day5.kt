package com.github.mrbean355.aoc2026.day5

import com.github.mrbean355.aoc.Puzzle

class Day5(private val input: List<MicrowaveButton>) : Puzzle {

    override fun part1(): Any {
        return evaluate(maxButtons = 3)
    }

    override fun part2(): Any {
        return evaluate(maxButtons = Int.MAX_VALUE)
    }

    private fun evaluate(maxButtons: Int): Long {
        var iterations = 0
        var values = setOf(0L)

        while (true) {
            val newValues = mutableSetOf<Long>()

            input.forEach { button ->
                values.forEach { value ->
                    newValues += button.evaluate(value)
                }
            }

            if (++iterations == maxButtons || newValues == values) {
                return newValues.sum()
            }
            values = newValues
        }
    }

    companion object : Puzzle.InputTransformer<List<MicrowaveButton>> {

        override fun invoke(input: List<String>): List<MicrowaveButton> {
            return input.single().split(' ').map { part ->
                val instruction = part.drop(1).dropLast(1)

                when {
                    instruction.startsWith('*') -> MicrowaveButton.Multiply(instruction.drop(1).toLong())

                    instruction.startsWith('/') -> MicrowaveButton.Divide(instruction.drop(1).toLong())

                    instruction.contains("->") -> MicrowaveButton.Replace(
                        value = instruction.substringBefore("->").single(),
                        with = instruction.substringAfter("->").single(),
                    )

                    instruction == "oct" -> MicrowaveButton.Octal

                    instruction == "bksp" -> MicrowaveButton.Backspace

                    else -> MicrowaveButton.Numeric(instruction.toLong())
                }
            }
        }
    }
}
