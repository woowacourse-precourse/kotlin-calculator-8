package calculator

import camp.nextstep.edu.missionutils.Console

fun main() {
    val delimiterSum = DelimiterSum()

    println("덧셈할 문자열을 입력해 주세요.")
    val input = Console.readLine()
    println("결과 : ${delimiterSum.splitAndSum(input)}")
}