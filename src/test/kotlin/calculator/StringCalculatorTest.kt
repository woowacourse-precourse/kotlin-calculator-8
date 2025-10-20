package calculator

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class StringCalculatorTest {
    @Test
    fun `빈 문자열 처리 테스트`() {
        //when
        val input = " "
        val result = StringCalculator.add(input)

        //then
        assertEquals(0, result)
    }

    @Test
    fun `NULL 처리 테스트`() {
        //when
        val input = null
        val result = StringCalculator.add(input)

        //then
        assertEquals(0, result)
    }

    @Test
    fun `구분자 처리 테스트`() {
        val input = "1,2:3"
        val result = StringCalculator.add(input)

        assertEquals(6, result)
    }

    @Test
    fun `커스텀 구분자 처리 테스트`() {
        val input = "//;\n1;2;3"
        val result = StringCalculator.add(input)

        assertEquals(6, result)
    }

    @Test
    fun `여러 음수 예외 테스트`() {
        assertThrows<IllegalArgumentException> {
            StringCalculator.add("-1,-2,3")
        }
    }
}
