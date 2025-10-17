package calculator

object StringCalculator {

    fun add(input: String?): Int {
        // 01. 입력값이 null 또는 빈 문자열일 경우
        if (input.isNullOrBlank()) return 0
        
        // 02. 커스텀 구분자와 기본 구분자 처리
        val (delimiter, numbersPart) = parseDelimiter(input)
        
        // 03. 구분자 기준으로 숫자 분리
        val numbers = numbersPart.split(Regex(delimiter))
            .map { toIntOrThrow(it) }
        
        // 04. 음수 검증
        validateNumbers(numbers)
        
        // 05. 합계 계산
        return numbers.sum()
    }

    // 커스텀 구분자 파싱
    private fun parseDelimiter(input: String): Pair<String, String> {
        return if (input.startsWith("//")) {

            val parts = input.split("\\n", limit = 2)
            if (parts.size < 2) {
                throw IllegalArgumentException("커스텀 구분자 형식이 잘못되었습니다.")
            }
            val customDelimiter = parts[0].substring(2)
            Pair(Regex.escape(customDelimiter), parts[1])
        } else {
            Pair("[,:]", input)
        }
    }


    // 문자열을 Int로 변환 및 검증
    private fun toIntOrThrow(str: String): Int {
        return str.toIntOrNull() ?: throw IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: $str")
    }

    // 음수 검증
    private fun validateNumbers(numbers: List<Int>) {
        val negatives = numbers.filter { it < 0 }
        if (negatives.isNotEmpty()) {
            throw IllegalArgumentException("음수는 허용되지 않습니다: $negatives")
        }
    }
}
