package calculator

import camp.nextstep.edu.missionutils.Console

object StringAddCalculator {
    private val DEFAULT_DELIMS = Regex("[,:]")

    fun add(input: String?): Int {
        if (input.isNullOrBlank()) return 0

        val (delims, body) = if (input.startsWith("//")) parseCustom(input) else DEFAULT_DELIMS to input
        if (body.isEmpty()) return 0

        val parts = delims.split(body)
        require(parts.none { it.isBlank() }) { "빈 값은 허용되지 않습니다." }

        val numbers = parts.map { token ->
            val n = token.trim().toIntOrNull() ?: throw IllegalArgumentException("숫자만 입력하세요.")
            require(n >= 0) { "음수는 허용되지 않습니다: $n" }
            n
        }
        return numbers.sum()
    }

    private fun parseCustom(input: String): Pair<Regex, String> {
        val nl = input.indexOf('\n')
        require(nl >= 0) { "커스텀 구분자 형식이 잘못되었습니다." }

        val custom = input.substring(2, nl)
        require(custom.isNotEmpty()) { "커스텀 구분자가 비어 있습니다." }
        require(custom.length == 1) { "커스텀 구분자는 한 글자여야 합니다." }

        val regex = Regex("(?:${Regex.escape(custom)}|,|:)")
        val body = input.substring(nl + 1)
        return regex to body
    }
}

fun main() {
    println("덧셈할 문자열을 입력해 주세요.")
    val first = Console.readLine() ?: ""

    var input = first.replace("\\n", "\n")

    if (input.startsWith("//") && !input.contains('\n')) {
        val second = Console.readLine() ?: ""
        input = input + "\n" + second
    }

    val result = StringAddCalculator.add(input)
    println("결과 : $result")
}
