package calculator

import camp.nextstep.edu.missionutils.Console
fun main() {
    println("덧셈할 문자열을 입력해 주세요.")
    val input = Console.readLine()

    try {
        val result = StringCalculator.add(input)
        println("결과 : $result")
    } catch(e: IllegalArgumentException){
        println("오류 : ${e.message}")
    }
}
