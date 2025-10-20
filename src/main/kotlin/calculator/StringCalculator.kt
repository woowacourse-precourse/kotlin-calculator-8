package calculator

object StringCalculator {
    private val CUSTOM_DELIMITER_REGEX = Regex("//(.+)\n(.*)")
    private val DEFAULT_DELIMITERS_REGEX = Regex("[,:\n]")


    fun add(text: String?): Int{
        if (text.isNullOrBlank()) {
            return 0
        }

        val numbers = splitText(text).filter { it.isNotEmpty() }.map { it.toInt() }

        val negatives = numbers.filter { it < 0 }
        if (negatives.isNotEmpty()) {
            throw IllegalArgumentException()
        }

        return numbers.sum()

    }

    private fun splitText(text: String): List<String> {
        val customMatchResult = CUSTOM_DELIMITER_REGEX.find(text)

        return if(customMatchResult != null) {
            val delimiter = customMatchResult.groupValues[1]
            val numbersPart = customMatchResult.groupValues[2]
            numbersPart.split(Regex.escape(delimiter).toRegex())
        } else {
            text.split(DEFAULT_DELIMITERS_REGEX)
        }
    }

}
