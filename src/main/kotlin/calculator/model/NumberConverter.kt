package calculator.model

class NumberConverter {
    fun convert(tokens: List<String>): DoubleArray {
        return tokens.map { token ->
            val number = token.toDoubleOrNull()
                ?: throw IllegalArgumentException("유효한 숫자가 아닙니다: $token")

            require(number >= 0) { "음수는 허용되지 않습니다: $number" }

            number
        }.toDoubleArray()
    }
}
