package calculator

class DelimiterSum {
    val inputValidator = InputValidator()
    fun splitAndSum(input: String): Int {
        if (input.isEmpty()) {
            return 0
        }
        val delimiters = parseCustomDelimiter(input)
        val content = extractContent(input)
        val numbers = content.split(*delimiters.toTypedArray())
        inputValidator.validateInput(numbers)
        var sum = 0
        for (num in numbers) {
            sum += num.trim().toInt()
        }
        return sum
    }

    fun parseCustomDelimiter(input: String): List<String> {
        if (input.startsWith("//") && input.contains("\\n")) {
            val startIndex = input.indexOf("//")
            val lastIndex = input.indexOf("\\n")
            val customDelimiter = input.substring(startIndex + 2, lastIndex)
            return listOf(customDelimiter, ",", ":")
        }
        return listOf(",", ":")
    }

    fun extractContent(input: String): String {
        val newlineIndex = input.indexOf("\\n")
        return if (newlineIndex != -1) {
            input.substring(newlineIndex + 2)
        } else {
            input
        }
    }
}