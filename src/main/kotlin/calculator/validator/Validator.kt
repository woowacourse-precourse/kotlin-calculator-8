package calculator.validator

import java.math.BigDecimal

class Validator() {

    fun isNullOrBlank(input: String): Boolean {
        return input.isBlank()
    }

    //커스텀구분자 선언 형식 검사
    fun validateCustomDelimiterFormat(input: String) {

        if (input.startsWith("//")) {
            require(input.contains("\\n")) { "커스텀 구분자 선언 형식이 올바르지 않습니다." }
        }
    }

    //"//"와 "\n" 사이가 비어있는 지 검사
    fun validateCustomDelimiter(delimiter: String) {
        require(delimiter.isNotBlank()) { "커스텀 구분자가 선언되지 않았습니다." }
    }

    //본문 입력 형식 및 값 검사
    fun validateParsedBody(parsedBody: List<String>) {
        val formattedBody = parsedBody.map { it.toBigDecimalOrNull() }
        require(formattedBody.all { it != null }) { "숫자가 아닌 값이 포함되어 있거나 배치가 올바르지 않습니다." }
        require(formattedBody.all { it!! > BigDecimal.ZERO }) { "0, 음수는 허용되지 않습니다." }
    }
}