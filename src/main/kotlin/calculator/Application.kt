package calculator

import camp.nextstep.edu.missionutils.Console

fun stringCalculator(inputString: String): Int {
    val delimiter = getDelimiter(inputString)
    return 0
}

fun getDelimiter(inputString: String): String {
    val defaultDelimiter = ",:"
    val customDelimiterRegex = Regex("//(.*?)\\\\n")
    val customDelimiterResult = customDelimiterRegex.find(inputString)
    if (customDelimiterResult != null) {
        val customDelimiterString = customDelimiterResult.groupValues[1].trim()
        if (customDelimiterString.isEmpty()) return "[$defaultDelimiter]"
        val customChars = customDelimiterString.replace(Regex("""[\\-^\]]""")) { "\\${it.value}" }
        println(customChars)
        return "[$defaultDelimiter$customChars]"
    }
    return "[$defaultDelimiter]"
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
