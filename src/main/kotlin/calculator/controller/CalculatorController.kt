package calculator.controller

import calculator.model.CalculationError
import calculator.model.CalculationResult
import calculator.model.StringCalculator
import calculator.view.InputView
import calculator.view.OutputView

object CalculatorController {
    fun run() {
        val input = InputView.readInput()
        if (input.isNullOrEmpty()) {
            OutputView.printResult(0)
            return
        }

        when (val result = StringCalculator.calculate(input)) {
            is CalculationResult.Success -> OutputView.printResult(result.value)
            is CalculationResult.Failure -> {
                val errorMessage = mapErrorToMessage(result.error)
                // 요구사항에 따라, 잘못된 값 입력 시 IllegalArgumentException을 발생시켜 애플리케이션을 종료합니다.
                throw IllegalArgumentException(errorMessage)
            }
        }
    }

    private fun mapErrorToMessage(error: CalculationError): String {
        return when (error) {
            CalculationError.NEGATIVE_NUMBER_NOT_ALLOWED -> "음수는 계산할 수 없습니다."
            CalculationError.INVALID_NUMBER_FORMAT -> "숫자 이외의 값 또는 잘못된 구분자가 포함되어 있습니다."
        }
    }
}
