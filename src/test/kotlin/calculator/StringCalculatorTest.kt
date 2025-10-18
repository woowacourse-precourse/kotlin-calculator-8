package calculator

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.assertj.core.api.Assertions.assertThat

class StringCalculatorTest {
    private val calculator = StringCalculator()

    @Test
    fun `빈 문자열은 0을 반환한다`() {
        assertThat(calculator.add("")).isEqualTo(0)
        assertThat(calculator.add(" ")).isEqualTo(0)
    }

    @Test
    fun `숫자 하나만 입력하면 해당 숫자를 반환한다`() {
        assertThat(calculator.add("1")).isEqualTo(1)
        assertThat(calculator.add("5")).isEqualTo(5)
    }

    @Test
    fun `쉼표 구분자로 숫자들을 더한다`() {
        assertThat(calculator.add("1,2")).isEqualTo(3)
        assertThat(calculator.add("1,2,3")).isEqualTo(6)
        assertThat(calculator.add("1,2,3,4,5")).isEqualTo(15)
    }

    @Test
    fun `콜론 구분자로 숫자들을 더한다`() {
        assertThat(calculator.add("1:2")).isEqualTo(3)
        assertThat(calculator.add("1:2:3")).isEqualTo(6)
    }

    @Test
    fun `쉼표와 콜론을 혼합하여 사용할 수 있다`() {
        assertThat(calculator.add("1,2:3")).isEqualTo(6)
        assertThat(calculator.add("1:2,3:4")).isEqualTo(10)
    }

    @Test
    fun `커스텀 구분자를 사용할 수 있다`() {
        assertThat(calculator.add("//;\\n1")).isEqualTo(1)
        assertThat(calculator.add("//;\\n1;2")).isEqualTo(3)
        assertThat(calculator.add("//;\\n1;2;3")).isEqualTo(6)
    }

    @Test
    fun `커스텀 구분자와 기본 구분자를 혼합하여 사용할 수 있다`() {
        assertThat(calculator.add("//;\\n1;2,3:4")).isEqualTo(10)
    }

    @Test
    fun `음수가 포함되면 예외를 발생시킨다`() {
        assertThrows<IllegalArgumentException> {
            calculator.add("-1,2,3")
        }
        
        assertThrows<IllegalArgumentException> {
            calculator.add("1,-2,3")
        }
        
        assertThrows<IllegalArgumentException> {
            calculator.add("//;\\n1;-2;3")
        }
    }

    @Test
    fun `예외 메시지에 음수들이 포함된다`() {
        val exception = assertThrows<IllegalArgumentException> {
            calculator.add("-1,-2,3")
        }
        assertThat(exception.message).contains("-1")
        assertThat(exception.message).contains("-2")
    }
}