package calculator

import camp.nextstep.edu.missionutils.Console

private fun stringCalculator(inputString: String) {
    val numberString = getDelimiterAndNumbers(inputString)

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
    try {
        return numberString.split(delimiter.toRegex())
    } catch (e: Exception) {
        throw IllegalArgumentException("잘못된 입력입니다.")
    }

}

private fun sumString(numberString: List<String>): Int {

    return 0
}

fun main() {
    // TODO: 프로그램 구현
    println("덧셈할 문자열을 입력해 주세요.")
    val inputString = Console.readLine()
    if (inputString.isNullOrBlank()) println("0")
    else stringCalculator(inputString)
}
