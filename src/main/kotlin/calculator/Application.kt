package calculator

import camp.nextstep.edu.missionutils.Console

fun main() {
    val numbers = input()
    val result = calculate(numbers)
    printResult(result)
}

private fun input(): List<Int> {
    try {
        println(INPUT_MESSAGE)
        val input = Console.readLine()
        return parseNumbers(input)
    } catch (_: NumberFormatException) {
        throw IllegalArgumentException(ERROR_MESSAGE)
    }
}

private fun parseNumbers(input: String): List<Int> {
    val regex = Regex(PATTERN)
    val match = regex.find(input)

    val numbers = if (match != null) {
        val delimiters = match.groupValues[1]
        val content = match.groupValues[2]
        content.split(Regex.escape(delimiters).toRegex())
    } else {
        input.split(',', ':')
    }
    return numbers.map { number ->
        number.toValidInt()
    }
}

private fun String.toValidInt(): Int {
    val number = this.toInt()
    if (number <= 0) {
        throw NumberFormatException()
    }
    return number
}

private fun calculate(numbers: List<Int>): Int {
    return numbers.sum()
}

private fun printResult(result: Int) {
    println("$OUTPUT_MESSAGE $result")
}

private const val ERROR_MESSAGE = "잘못된 입력 값입니다. 애플리케이션을 종료합니다."
private const val INPUT_MESSAGE = "덧셈할 문자열을 입력해 주세요."
private const val OUTPUT_MESSAGE = "결과 :"
private const val PATTERN = """^//(.*?)\\n(.*)$"""