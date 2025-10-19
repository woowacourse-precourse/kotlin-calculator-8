package calculator

import camp.nextstep.edu.missionutils.Console

fun main() {
    val input = Console.readLine()
    val numbers = input.splitWithSeparator(input.extractCustomSeparator())
    numbers.checkOnlyPositiveNumber()
    println("결과 : ${numbers.sum()}")
}

private fun List<Int>.checkOnlyPositiveNumber() = forEach {
    if (it < 0) throw IllegalArgumentException()
}

private fun String.splitWithSeparator(separator: String?): List<Int> {
    return replace("//$separator\\n", "")
        .replaceIfNotNull(separator, ":")
        .replace(",", ":")
        .split(":")
        .mapNotNull {
            it.toIntOrNull()
        }
}

private fun String.replaceIfNotNull(oldValue: String?, newValue: String) =
    if (oldValue != null) replace(oldValue, newValue) else this

private fun String.extractCustomSeparator(): String? {
    if (!startsWith("//")) return null
    val separator = StringBuilder()
    for (i in 2 until this.length) {
        if (this[i] == '\\' && this[i + 1] == 'n') {
            break
        }
        separator.append(this[i])
    }
    return separator.toString()
}
