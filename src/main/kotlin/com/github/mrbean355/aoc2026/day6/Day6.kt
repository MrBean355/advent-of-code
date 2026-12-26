package com.github.mrbean355.aoc2026.day6

import com.github.mrbean355.aoc.Puzzle

class Day6(private val input: List<String>) : Puzzle {

    override fun part1(): Any {
        val graph = mutableMapOf<String, MutableSet<String>>()

        fun connect(a: String, b: String) {
            graph.getOrPut(a) { mutableSetOf() }.add(b)
            graph.getOrPut(b) { mutableSetOf() }.add(a)
        }

        input.forEach { line ->
            val (id, next) = line.split('-')
            next.split(',').forEach {
                connect(id, it)
            }
        }

        while (true) {
            if (graph.size == 1) {
                return graph.keys.first()
            }

            val toTrim = graph.filter { it.value.size < 4 }
            graph.keys.removeAll(toTrim.keys)
            graph.values.forEach {
                it.removeAll(toTrim.keys)
            }
        }
    }

    override fun part2(): Any {
        return 0
    }
}
