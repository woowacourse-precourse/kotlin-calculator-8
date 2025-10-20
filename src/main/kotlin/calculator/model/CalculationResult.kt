package calculator.model

sealed interface CalculationResult {
    data class Success(val value: Int) : CalculationResult
    data class Failure(val error: CalculationError) : CalculationResult
}
