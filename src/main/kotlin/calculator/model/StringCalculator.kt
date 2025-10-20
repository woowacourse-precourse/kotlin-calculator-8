package calculator.model


object StringCalculator {

    fun calculate(input: String): CalculationResult {
        // 내부 구현인 DelimiterStrategy에 로직을 위임합니다.
        val strategy = Delimiter.getStrategy(input)
        return strategy.sum(input)
    }
}
