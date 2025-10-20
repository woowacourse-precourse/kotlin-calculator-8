package calculator

import camp.nextstep.edu.missionutils.Console

fun main() {
    println("덧셈할 문자열을 입력해 주세요.")
    val inputString = Console.readLine()

    if (inputString.isNullOrEmpty()) {
        println("결과 : 0")
        return
    }

    var valueString = inputString

    if (inputString.startsWith("//")) {
        val endIndex = inputString.indexOf("\\n")

        if (endIndex != -1) {
            val customDelimiter = inputString.substring(2, endIndex)

            valueString = inputString.substring(endIndex + 2)
            valueString = valueString.replace(customDelimiter, ",")
        }
    }

    val standardizedString = valueString.replace(':', ',')
    val numbers = standardizedString.split(',')

    var sum = 0

    for (number in numbers) {
        if (number.isBlank()) {
            continue
        }

        val number = number.toIntOrNull()

        if (number == null) {
            throw IllegalArgumentException("숫자 이외의 값이 입력되었습니다: $number")
        }

        if (number < 0) {
            throw IllegalArgumentException("음수가 입력되었습니다: $number")
        }

        sum += number
    }

    println("결과 : $sum")









}
