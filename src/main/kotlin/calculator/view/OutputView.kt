package calculator.view

import java.math.BigDecimal

object OutputView {

    fun displayResult(result: BigDecimal) {
        println("결과 : ${formatResult(result)}")
    }

    private fun formatResult(result: BigDecimal): String {
        //불필요한 0 제거
        val cleanedResult = result.stripTrailingZeros()

        return cleanedResult.toPlainString()
    }
}