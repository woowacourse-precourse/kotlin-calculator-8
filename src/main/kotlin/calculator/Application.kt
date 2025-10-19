package calculator

import camp.nextstep.edu.missionutils.Console

private fun stringCalculator(inputString: String) {
    val numberString = getDelimiterAndNumbers(inputString)
    val result = sumString(numberString)
    println("결과 : $result")
}

private fun getDelimiterAndNumbers(inputString: String): List<String> {
    var delimiter = ",:"
    val customDelimiterRegex = Regex("//(.*)\\\\n(.*)")
    val customDelimiterResult = customDelimiterRegex.find(inputString)
    var numberString = inputString

    if (customDelimiterResult != null) {
        val customDelimiterString = customDelimiterResult.groupValues[1].trim()
        numberString = customDelimiterResult.groupValues[2].trim()
        val customChars = customDelimiterString.replace(Regex("""[\\-^\]]""")) { "\\${it.value}" }
        delimiter = "[$delimiter$customChars]"
    }

    if (numberString.isBlank()) return emptyList()
    return numberString.split(delimiter.toRegex())
}

private fun sumString(numberString: List<String>): Int {
    if (numberString.isEmpty()) return 0

    return numberString.sumOf { number ->
        number.toIntOrNull()
            ?.also { require(it >= 0) { "음수($it)는 입력할 수 없습니다." } }
            ?: throw IllegalArgumentException("숫자가 아닌 값($number)은 입력할 수 없습니다.")
    }
}

fun main() {
    // TODO: 프로그램 구현
    println("덧셈할 문자열을 입력해 주세요.")
    val inputString = Console.readLine()
    if (inputString.isNullOrBlank()) println("0")
    else stringCalculator(inputString)
}
