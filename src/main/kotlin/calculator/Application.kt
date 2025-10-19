package calculator

import camp.nextstep.edu.missionutils.Console

object StringAddCalculator {
    private val DEFAULT_DELIMS = Regex("[,:]")

    fun add(input: String?): Int {
        if (input.isNullOrBlank()) return 0

        val (delims, body) = if (input.startsWith("//")) parseCustom(input) else DEFAULT_DELIMS to input
        if (body.isEmpty()) return 0

        val parts = delims.split(body)
    }

}

fun main() {
}
