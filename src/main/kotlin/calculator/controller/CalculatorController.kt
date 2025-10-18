package calculator.controller

import calculator.model.InputParser
import calculator.model.NumberConverter
import calculator.model.Tokenizer
import calculator.view.ConsoleView

class CalculatorController(
    private val view: ConsoleView = ConsoleView(),
) {
    fun run() {
        val input = view.readLine()

        runCatching {
            if (input.isEmpty()) return@runCatching 0

            val (customDelimiters, numberString) = InputParser().parse(input)
            val delimiters = DEFAULT_DELIMITER + customDelimiters
            val numberTokens = Tokenizer().tokenize(delimiters, numberString)
            val numbers = NumberConverter().convert(numberTokens)

            numbers.sum()
        }.onSuccess { sum ->
            view.printResult("$sum")
        }.onFailure { exception ->
            throw exception
        }
    }

    companion object {
        val DEFAULT_DELIMITER = setOf(",", ":")
    }
}
