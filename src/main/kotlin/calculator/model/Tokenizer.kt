package calculator.model

class Tokenizer {
    fun tokenize(delimiters: Set<String>, numberString: String): List<String> =
        if (delimiters.isEmpty()) listOf(numberString)
        else numberString.split(delimiters.joinToString("|") { Regex.escape(it) }.toRegex())
}
