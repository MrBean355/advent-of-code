package com.github.mrbean355.aoc2026.day5

sealed interface MicrowaveButton {

    data class Numeric(val value: Long) : MicrowaveButton

    data class Multiply(val value: Long) : MicrowaveButton

    data class Divide(val value: Long) : MicrowaveButton

    data class Replace(val value: Char, val with: Char) : MicrowaveButton

    data object Octal : MicrowaveButton

    data object Backspace : MicrowaveButton
}

fun MicrowaveButton.evaluate(input: Long): Long {
    return when (this) {
        is MicrowaveButton.Numeric -> input * 10 + value
        is MicrowaveButton.Multiply -> input * value
        is MicrowaveButton.Divide -> input / value
        is MicrowaveButton.Replace -> input.toString().replace(value, with).toLong()
        MicrowaveButton.Octal -> input.toString(8).toLong()
        MicrowaveButton.Backspace -> input / 10
    }.let {
        if (it > 9999) input else it
    }
}
