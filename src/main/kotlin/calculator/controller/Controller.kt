package calculator.controller

import calculator.model.Calculator
import calculator.model.Parser
import calculator.validator.Validator
import calculator.view.InputView
import calculator.view.OutputView
import java.math.BigDecimal

class Controller {
    private val validator = Validator()
    private val parser = Parser(validator)
    private val calculator = Calculator()

    fun run() {
        InputView.displayInputGuide()
        val input = InputView.getString()

        //입력값이 비어있다면 조기종료 case1)
        if (validator.isNullOrBlank(input)) {
            OutputView.displayResult(DEFAULT_RESULT)
            return
        }

        val numbers = parser.getNumbers(input)

        //numbers가 없다면 조기종료 case2)
        if (numbers.isEmpty()) {
            OutputView.displayResult(DEFAULT_RESULT)
            return
        }

        //계산 후 결과 출력
        val result = calculator.add(numbers)
        OutputView.displayResult(result)
    }

    companion object {
        private val DEFAULT_RESULT: BigDecimal = BigDecimal.ZERO
    }

}