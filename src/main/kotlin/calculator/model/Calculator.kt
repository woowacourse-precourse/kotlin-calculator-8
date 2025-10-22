package calculator.model

import java.math.BigDecimal

class Calculator() {
    fun add(numbers: List<BigDecimal>): BigDecimal {

        return numbers.sumOf { it }
    }
}