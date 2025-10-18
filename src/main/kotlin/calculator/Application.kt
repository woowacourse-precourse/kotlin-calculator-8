package calculator

import camp.nextstep.edu.missionutils.Console

fun stringCalculator(inputString: String): Int {
    val numberString = getDelimiterAndNumbers(inputString)
    return 0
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
    return numberString.split(delimiter.toRegex())
}

fun main() {
    // TODO: 프로그램 구현
    println("덧셈할 문자열을 입력해 주세요.")
    val inputString = Console.readLine()
    if (inputString.isNullOrBlank()) {
        println("0")
    } else {
        stringCalculator(inputString)
    }
}
