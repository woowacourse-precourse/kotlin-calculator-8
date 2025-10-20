package calculator

class InputValidator {
    fun validateInput(input: List<String>) {
        if (input.isEmpty()) {
            return
        }
        for (str in input) {
            val num = str.toIntOrNull()
            if (num == null) {
                throw IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다.")
            } else {
                if (num < 0) {
                    throw IllegalArgumentException("음수는 허용되지 않습니다: $num")
                }
            }
        }
    }
}