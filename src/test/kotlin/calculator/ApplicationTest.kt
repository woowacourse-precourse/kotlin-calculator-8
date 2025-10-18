package calculator

import camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest
import camp.nextstep.edu.missionutils.test.NsTest
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class ApplicationTest : NsTest() {
    @Test
    @DisplayName("커스텀 구분자 사용")
    fun customDelimiterTest() {
        assertSimpleTest {
            run("//;\\n1")
            assertThat(output()).contains("결과 : 1")
        }
    }

    @Test
    @DisplayName("예외 테스트")
    fun exceptionTest() {
        assertSimpleTest {
            assertThrows<IllegalArgumentException> { runException("-1,2,3") }
        }
    }

    @Test
    @DisplayName("입력이 빈 문자열일 경우 0을 반환한다")
    fun emptyInputTest() {
        assertSimpleTest {
            run("\n")
            assertThat(output()).contains("결과 : 0")
        }
    }

    @Test
    @DisplayName("커스텀 구분자는 여러개일 수 있다")
    fun multipleDelimitersTest() {
        assertSimpleTest {
            run("//;\\n//-\\n1;6;6-10")
            assertThat(output()).contains("결과 : 23")
        }
    }

    @Test
    @DisplayName("커스텀 구분자는 단일 문자이다")
    fun delimiterTest() {
        assertSimpleTest {
            assertThrows<IllegalArgumentException> { runException("//::\\n1,2,3") }
        }
    }


    @Test
    @DisplayName("숫자를 구성하는 문자(0-9)나 소수점(.)은 커스텀 구분자로 사용할 수 없다")
    fun invalidDelimiterTest() {
        assertSimpleTest {
            assertThrows<IllegalArgumentException> { runException("//4\\n1,2,3") }
        }
    }

    @Test
    @DisplayName("숫자로 변환할 수 없는 항목 혹은 음수일 경우 예외를 던진다")
    fun invalidNumberTest() {
        assertSimpleTest {
            assertThrows<IllegalArgumentException> { runException("1,a,-3") }
        }
    }

    override fun runMain() {
        main()
    }
}
