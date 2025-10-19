package calculator

import camp.nextstep.edu.missionutils.Console

object StringAddCalculator {
    private val DEFAULT_DELIMS = Regex("[,:]")

    fun add(input: String?): Int {

        val (delims, body) = if (input.startsWith("//")) parseCustom(input) else DEFAULT_DELIMS to input

        val parts = delims.split(body)

    }

}

fun main() {
}
