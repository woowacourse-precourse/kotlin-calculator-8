package calculator.view

import camp.nextstep.edu.missionutils.Console

object InputView {

    fun displayInputGuide() {
        println("덧셈할 문자열을 입력해 주세요.")
    }

    fun getString(): String {
        val input = Console.readLine() ?: ""
        return input
    }
}