package calculator.model

import java.util.regex.Pattern

private val CUSTOM_DELIMITER_REGEX = Regex("""^//(.*)\\n(.*)""")

internal sealed interface Delimiter {
    fun sum(input: String): CalculationResult

    companion object {
        fun getStrategy(input: String): Delimiter {
            return if (CUSTOM_DELIMITER_REGEX.containsMatchIn(input)) {
                Custom
            } else {
                Default
            }
        }
    }
}

internal object Default : Delimiter {
    private val delimiters = Regex("[,:]")
    override fun sum(input: String): CalculationResult {
        val stringNumbers = input.split(delimiters)
        return processStringNumbers(stringNumbers)
    }
}

internal object Custom : Delimiter {
    override fun sum(input: String): CalculationResult {
        val matchResult = CUSTOM_DELIMITER_REGEX.find(input)!!
        val customDelimiter = matchResult.groupValues[1]
        val numbersPart = matchResult.groupValues[2]

        val allDelimiters = Regex("[,:]|${Pattern.quote(customDelimiter)}")

        val stringNumbers = numbersPart.split(allDelimiters)
        return processStringNumbers(stringNumbers)
    }
}

internal fun processStringNumbers(numbers: List<String>): CalculationResult {
    val processedNumbers = mutableListOf<Int>()
    for (s in numbers) {
        val trimmed = s.trim()

        val number = trimmed.toIntOrNull() ?: return CalculationResult.Failure(CalculationError.INVALID_NUMBER_FORMAT)
        if (number < 0) return CalculationResult.Failure(CalculationError.NEGATIVE_NUMBER_NOT_ALLOWED)
        processedNumbers.add(number)
    }
    return CalculationResult.Success(processedNumbers.sum())
}
