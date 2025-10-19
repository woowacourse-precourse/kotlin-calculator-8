package calculator

import camp.nextstep.edu.missionutils.Console

fun main() {
    // TODO: 프로그램 구현
    val raw = Console.readLine() ?: ""

    val input = raw.replace("\\n", "\n")

    val (delimiters, body) = parseDelimiters(input)

    val regex = delimiters
        .map { Regex.escape(it.toString()) }
        .joinToString("|")
        .toRegex()

    val numbers = if (body.isBlank()) {
        emptyList()
    } else {
        body.split(regex)
            .filter { it.isNotBlank() }
            .map { it.toInt() }
    }

    if (numbers.any { it < 0 }) {
        throw IllegalArgumentException("음수는 허용되지 않습니다.")
    }

    val sum = numbers.sum()
    println("결과 : $sum")
}

private fun parseDelimiters(s: String): Pair<MutableList<Char>, String> {
    val delimiters = mutableListOf( ':', ',') // 기본값
    if (s.startsWith("//")) {
        val nl = s.indexOf('\n')
        if (nl >= 0) {
            val custom = s.substring(2, nl)

            custom.forEach { ch ->
                if (!delimiters.contains(ch)) delimiters.add(ch)
            }
            val body = s.substring(nl + 1)
            return delimiters to body
        }
    }
    return delimiters to s
}

