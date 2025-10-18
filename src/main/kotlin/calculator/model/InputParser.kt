package calculator.model

class InputParser {
    fun parse(input: String): Pair<Set<String>, String> {
        val segments = input.split("\\n")

        val delimiterSegments = segments.takeWhile { it.startsWith("//") }

        if (delimiterSegments.isEmpty()) return emptySet<String>() to input

        val delimiters = delimiterSegments.map { segment ->
            val delimiter = segment.removePrefix("//")

            require(delimiter.isValidDelimiter()) { "구분자가 유효하지 않습니다: '$delimiter'" }
            delimiter
        }.toSet()

        val numberString = segments.drop(delimiterSegments.size).joinToString("\\n")
        require(numberString.isNotEmpty()) { "숫자가 없습니다." }

        return delimiters to numberString
    }

    private fun String.isValidDelimiter(): Boolean = length == 1 && !this[0].isDigit() && this[0] != '.'
}
