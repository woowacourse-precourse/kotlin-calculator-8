package calculator

class StringCalculator {
    fun add(numbers: String): Int {
        if (numbers.isBlank()) {
            return 0
        }

        val (customDelimiter, numbersToProcess) = extractCustomDelimiter(numbers)
        val delimiters = getDelimiters(customDelimiter)
        
        val numberList = parseNumbers(numbersToProcess, delimiters)
        validateNumbers(numberList)
        
        return numberList.sum()
    }

    private fun extractCustomDelimiter(numbers: String): Pair<String?, String> {
        return if (numbers.startsWith("//")) {
            val processedNumbers = numbers.replace("\\n", "\n")
            val newlineIndex = processedNumbers.indexOf('\n')
            if (newlineIndex != -1) {
                val delimiter = processedNumbers.substring(2, newlineIndex)
                val numbersToProcess = processedNumbers.substring(newlineIndex + 1)
                Pair(delimiter, numbersToProcess)
            } else {
                Pair(null, numbers)
            }
        } else {
            Pair(null, numbers)
        }
    }

    private fun getDelimiters(customDelimiter: String?): List<String> {
        val defaultDelimiters = listOf(",", ":")
        return if (customDelimiter != null) {
            defaultDelimiters + customDelimiter
        } else {
            defaultDelimiters
        }
    }

    private fun parseNumbers(numbers: String, delimiters: List<String>): List<Int> {
        if (numbers.isBlank()) {
            return emptyList()
        }
        
        var numbersString = numbers
        
        for (delimiter in delimiters) {
            numbersString = numbersString.replace(delimiter, ",")
        }
        
        return numbersString.split(",")
            .filter { it.isNotBlank() }
            .map { it.trim().toInt() }
    }

    private fun validateNumbers(numbers: List<Int>) {
        val negativeNumbers = numbers.filter { it < 0 }
        if (negativeNumbers.isNotEmpty()) {
            throw IllegalArgumentException("음수는 허용되지 않습니다: ${negativeNumbers.joinToString()}")
        }
    }
}