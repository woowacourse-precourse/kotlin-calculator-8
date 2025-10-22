package calculator.model

import calculator.validator.Validator
import java.math.BigDecimal

class Parser(val validator: Validator) {

    fun getNumbers(input: String): List<BigDecimal> {

        val (declaration, body) = splitDeclarationAndBody(input)

        val delimiters = defineDelimiters(declaration)
        val numbers = parseBody(body, delimiters)

        return numbers
    }

    //선언부와 본문 분리
    fun splitDeclarationAndBody(input: String): Pair<String, String> {

        validator.validateCustomDelimiterFormat(input)

        if (!input.startsWith("//")) return Pair("", input)

        val endIdx = input.indexOf("\\n")
        val customDelimiters = input.substring(2, endIdx)

        validator.validateCustomDelimiter(customDelimiters)

        return Pair(customDelimiters, input.substring(endIdx + 2))

    }

    //구분자 정의
    fun defineDelimiters(declaration: String): Set<Char> {
        val delimiters = mutableSetOf(',', ':')

        if (declaration.isBlank()) return delimiters

        val cleanedDeclaration = declaration.replace(" ", "")

        cleanedDeclaration.forEach { ch ->
            delimiters.add(ch)
        }

        return delimiters
    }

    //본문에서 숫자 추출
    fun parseBody(body: String, delimiters: Set<Char>): List<BigDecimal> {
        if (validator.isNullOrBlank(body)) return emptyList()

        //구분자를 정규식으로 변환: ex) ',', ':' -> ",|:"
        val regex = delimiters
            .joinToString("|") { Regex.escape(it.toString()) }
            .toRegex()

        val parsedBody = body.split(regex)

        validator.validateParsedBody(parsedBody)
        return parsedBody.map { it.toBigDecimal() }
    }
}