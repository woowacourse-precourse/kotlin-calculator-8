package calculator

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class AddSplitTest {

    private val addSplit = AddSplit()

    // 빈 문자열 테스트
    @Test
    fun `빈 문자열은 0을 반환`() {
        val result = addSplit.emptyString()
        assertThat(result).containsExactly("0")
    }

    // 커스텀 구분자 테스트
    @Test
    fun `커스텀 구분자로 문자열 분리`() {
        val result = addSplit.customString("//;\\n1;2;3")
        assertThat(result).containsExactly("1", "2", "3")
    }

    @Test
    fun `커스텀 구분자와 기본 구분자 함께 사용`() {
        val result = addSplit.customString("//;\\n1;2,3")
        assertThat(result).containsExactly("1", "2", "3")
    }

    @Test
    fun `커스텀 구분자로 숫자 하나만 있는 문자열을 분리`() {
        val result = addSplit.customString("//;\\n1")
        assertThat(result).containsExactly("1")
    }
}

