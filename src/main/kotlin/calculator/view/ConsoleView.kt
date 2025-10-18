package calculator.view

import camp.nextstep.edu.missionutils.Console

class ConsoleView: View {
    override fun readLine(): String {
        println(INPUT_MESSAGE)

        return Console.readLine()
    }

    override fun printResult(sum: String) = println(OUTPUT_MESSAGE + sum)

    companion object {
        private const val INPUT_MESSAGE = "덧셈할 문자열을 입력해 주세요."
        private const val OUTPUT_MESSAGE = "결과 : "
    }
}
