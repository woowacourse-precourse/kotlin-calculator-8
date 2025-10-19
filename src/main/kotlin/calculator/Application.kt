package calculator
import camp.nextstep.edu.missionutils.Console

fun main() {
    val app = Application()
    app.run()
}

class Application() {

    private val addSplit = AddSplit()
    private val caculator = Caculator()

    // 사용자가 입력한 한 줄을 읽고 결과를 출력한다.
    fun run() {
        println("덧셈할 문자열을 입력해 주세요.")
        val input = Console.readLine()
        getResult(input)
    }

    // 입력 문자열을 타입별 처리 분리
    fun getResult(input: String) {
        val numbers: List<String> = when {
            input.isEmpty() -> addSplit.emptyString()
            addSplit.customString(input).isNotEmpty() -> addSplit.customString(input)
            else -> addSplit.defaultString(input)
        }

        val result = caculator.addNumbers(numbers)
        print("결과 : $result")
    }
}