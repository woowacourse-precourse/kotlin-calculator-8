package calculator
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class CaculatorTest {

    private val caculator = Caculator()

    // 예외 테스트
    @Test
    fun `음수가 포함되면 예외 발생`() {
        assertThrows<IllegalArgumentException> {
            caculator.addNumbers(listOf("-1", "2", "3"))
        }
    }

    @Test
    fun `잘못된 숫자 형식이면 예외 발생`() {
        assertThrows<IllegalArgumentException> {
            caculator.addNumbers(listOf("1", "2", "abc"))
        }
    }

    @Test
    fun `잘못된 형식이면 예외 발생`() {
        assertThrows<IllegalArgumentException> {
            caculator.addNumbers(listOf("1", "2", "1-3"))
        }
    }

    @Test
    fun `특수문자가 포함 예외 발생`() {
        assertThrows<IllegalArgumentException> {
            caculator.addNumbers(listOf("1", "2", "@3"))
        }
    }

    @Test
    fun `빈 문자열이 포함 예외 발생`() {
        assertThrows<IllegalArgumentException> {
            caculator.addNumbers(listOf("1", "", "3"))
        }
    }
}