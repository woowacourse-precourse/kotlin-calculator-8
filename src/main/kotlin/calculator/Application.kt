package calculator

import camp.nextstep.edu.missionutils.Console

object StringAddCalculator {
    private val DEFAULT_DELIMS = Regex("[,:]")

    fun add(input: String?): Int {
        if (input.isNullOrBlank()) return 0

        val (delims, body) = if (input.startsWith("//")) parseCustom(input) else DEFAULT_DELIMS to input
        if (body.isEmpty()) return 0

        val parts = delims.split(body)
        val numbers = parts.map { token ->
            val n = token.trim().toIntOrNull() ?: throw IllegalArgumentException("숫자만 입력하세요.")
    }

        val nl = input.indexOf('\n')

        val custom = input.substring(2, nl)

        val regex = Regex("(?:${Regex.escape(custom)}|,|:)")
        val body = input.substring(nl + 1)
        return regex to body
    }
}

fun main() {
}
