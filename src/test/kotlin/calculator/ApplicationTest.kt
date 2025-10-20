package calculator

import camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest
import camp.nextstep.edu.missionutils.test.NsTest
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

class ApplicationTest : NsTest() {

    // --- 성공 케이스 테스트 ---

    @Test
    fun `기본 구분자 테스트`() {
        assertSimpleTest {
            run("1,2:3")
            assertThat(output()).contains("결과 : 6")
        }
    }

    @Test
    fun `기본 구분자 및 공백 처리 테스트`() {
        assertSimpleTest {
            run("1, 2 , 3 : 4    ,    5")
            assertThat(output()).contains("결과 : 15")
        }
    }

    @Test
    fun `기본 커스텀 구분자 테스트`() {
        assertSimpleTest {
            run("//;\\n1;2;3")
            assertThat(output()).contains("결과 : 6")
        }
    }

    @Test
    fun `커스텀 구분자와 기본 구분자 혼합 테스트`() {
        assertSimpleTest {
            run("//;\\n1;2;3,4:5")
            assertThat(output()).contains("결과 : 15")
        }
    }

    @Test
    fun `다중 문자 커스텀 구분자 테스트`() {
        assertSimpleTest {
            run("//;;\\n1;;2;;3,4:5")
            assertThat(output()).contains("결과 : 15")
        }
    }

    @Test
    fun `다중 문자 커스텀 구분자 테스트2`() {
        assertSimpleTest {
            run("//as\\n1as2as3")
            assertThat(output()).contains("결과 : 6")
        }
    }


    @Test
    fun `백슬래시를 커스텀 구분자로 사용`() {
        assertSimpleTest {
            run("//\\\\n1\\2\\3:4,5")
            assertThat(output()).contains("결과 : 15")
        }
    }

    @Test
    fun `정규식 음수가아닌 - 는 그 자체로 커스텀 구분자로 사용가능`() {
        assertSimpleTest {
            run("//-\\n1-2-3:4,5")
            assertThat(output()).contains("결과 : 15")
        }
    }

    // --- 실패(오류) 케이스 테스트 ---

    @ParameterizedTest
    @ValueSource(strings = [
        "//-\\n1-2--3:4,5", // 커스텀 구분자 사이 빈 값
        "1,:2:3",           // 기본 구분자 사이 빈 값
        "1,2:3:",           // 마지막에 구분자
        "//;\\n1j2j3,4:5" , // 숫자가 아닌 값
        "//;\\n1[2[3,4:5" ,  // 커스텀 지정 구분자가 아닌 다른 값
        "asd"
    ])
    fun `유효하지 않은 형식의 입력 시 예외 발생 테스트`(input: String) {
        assertSimpleTest {
            val exception = assertThrows<IllegalArgumentException> {
                runException(input)
            }
            assertThat(exception.message).isEqualTo("숫자 이외의 값 또는 잘못된 구분자가 포함되어 있습니다.")
        }
    }

    @Test
    fun `음수가 포함된 경우 예외 발생 테스트`() {
        assertSimpleTest {
            val exception = assertThrows<IllegalArgumentException> {
                runException("-1,2,3")
            }
            assertThat(exception.message).isEqualTo("음수는 계산할 수 없습니다.")
        }
    }

    override fun runMain() {
        main()
    }
}
