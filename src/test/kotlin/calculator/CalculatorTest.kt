package calculator

import calculator.model.Calculator
import calculator.model.Parser
import calculator.validator.Validator
import calculator.view.OutputView
import camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest
import camp.nextstep.edu.missionutils.test.NsTest
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.junit.jupiter.params.provider.ValueSource
import java.math.BigDecimal

class CalculatorTest : NsTest() {

    @ParameterizedTest(name = "입력: \"{0}\" -> 출력: \"결과 : 0\"")
    @ValueSource(strings = ["\n", " ", "    "])
    fun `빈 문자열 또는 공백 입력 테스트`(given: String) {
        assertSimpleTest {
            run(given)
            assertThat(output()).describedAs("입력: \"$given\"")
                .contains("결과 : 0")
        }
    }

    @ParameterizedTest(name = "입력: \"{0}\" -> 출력: \"결과 : 0\"")
    @ValueSource(strings = ["//!\\n", "//!\\n   "])
    fun `커스텀구분자 선언 후 본문이 없으면 조기 종료 테스트`(given: String) {
        assertSimpleTest {
            run(given)
            assertThat(output()).describedAs("입력: \"$given\"")
                .contains("결과 : 0")
        }
    }

    /*
        커스텀 구분자 선언부 및 본문 분리
     */

    @ParameterizedTest(name = "입력: \"{0}\" -> 선언부: {1}, 본문: {2}")
    @CsvSource(
        value = ["1,2:3 | '' | 1,2:3", "//;\\n1;2;3 | ; | 1;2;3", "//!@*\\n1*2*3 | !@* | 1*2*3"],
        delimiter = '|'
    )
    fun `선언부 및 본문 분리 테스트`(given: String, expectedDeclaration: String, expectedBody: String) {

        val parser = Parser(Validator())

        val (declaration, body) = parser.splitDeclarationAndBody(given)

        assertThat(declaration.trim())
            .describedAs("입력: \"$given\" - 선언부")
            .isEqualTo(expectedDeclaration.trim())

        assertThat(body.trim())
            .describedAs("입력: \"$given\" - 본문")
            .isEqualTo(expectedBody.trim())
    }

    @ParameterizedTest(name = "입력: \"{0}\" -> IllegalArgumentException")
    @ValueSource(strings = ["//&1,2,3", "//&\\1,2,3", "//&n1,2,3"])
    fun `커스텀 구분자 선언 형식이 올바르지 않으면 에러`(given: String) {
        val parser = Parser(Validator())

        assertThrows<IllegalArgumentException> {
            parser.splitDeclarationAndBody(given)
        }

    }

    @ParameterizedTest(name = "입력: \"{0}\" -> IllegalArgumentException")
    @ValueSource(strings = ["//\\n1,2,3", "//  \\n1,2,3"])
    fun `커스텀 구분자 선언 시 구분자가 공백이면 에러`(given: String) {
        val parser = Parser(Validator())

        assertThrows<IllegalArgumentException> {
            parser.splitDeclarationAndBody(given)
        }
    }

    /*
     추출 테스트
     */

    @ParameterizedTest(name = "선언부: \"{0}\" -> 구분자: {1}")
    @CsvSource(value = ["'' | ,:", "!@* | ,:!@*"], delimiter = '|')
    fun `커스텀 구분자 추출 테스트`(given: String, expected: String) {
        val parser = Parser(Validator())
        val delimiters = parser.defineDelimiters(given)
        val expectedSet = expected.toSet()

        assertThat(delimiters).describedAs("입력: \"$given\"")
            .containsExactlyInAnyOrderElementsOf(expectedSet)
    }

    @ParameterizedTest(name = "본문: \"{0}\" -> 숫자: {1}")
    @CsvSource(
        value = [
            "1,2:3 | ,: | 1,2,3",
            "1!2,3:4 | ,:! | 1,2,3,4",
            "1*2*3!4@5 | ,:*!@ | 1,2,3,4,5",
            "01,002,003 | ,: | 1,2,3",
            "0.1,0.5 | ,: | 0.1,0.5",
            "1.1.2.5 | ,:. | 1,1,2,5"
        ], delimiter = '|'
    )
    fun `숫자 추출 테스트`(givenBody: String, givenDelimiters: String, expected: String) {
        val parser = Parser(Validator())
        val delimiters = givenDelimiters.toSet()
        val numbers = parser.parseBody(givenBody, delimiters)

        val expectedNumbers = expected.split(",").map { it.toBigDecimal() }

        assertThat(numbers)
            .describedAs("구분자: \"$givenDelimiters\", 본문: \"$givenBody\"")
            .containsExactlyInAnyOrderElementsOf(expectedNumbers)
    }

    @ParameterizedTest(name = "본문: \"{0}\" -> IllegalArgumentException")
    @ValueSource(strings = ["1,-1,3", "0,1,2", "1,@,3"])
    fun `구분자로 분리한 값이 양수가 아니면 에러`(given: String) {

        val parser = Parser(Validator())
        val delimiters = setOf(',', ':')

        assertThrows<IllegalArgumentException> {
            parser.parseBody(given, delimiters)
        }

    }

    @ParameterizedTest(name = "본문: \"{0}\" -> IllegalArgumentException")
    @ValueSource(strings = ["1,,3", ",1,2", "1,2,", ",,,"])
    fun `숫자와 구분자의 배치 순서가 올바르지 않은 경우`(given: String) {
        val parser = Parser(Validator())
        val delimiters = setOf(',', ':')

        assertThrows<IllegalArgumentException> {
            parser.parseBody(given, delimiters)
        }
    }

    /*
        계산 테스트
     */
    @ParameterizedTest(name = "숫자: \"{0}\" -> 계산 결과: \"{1}\"  ")
    @CsvSource(value = ["1,2,3 | 6", "0.1,2.3 | 2.4"], delimiter = '|')
    fun `덧셈 계산 테스트`(givenNum: String, expected: String) {
        val calculator = Calculator()
        val numbers = givenNum.split(",").map { it.toBigDecimal() }

        val result = calculator.add(numbers)
        assertThat(result)
            .describedAs("숫자: $numbers")
            .isEqualTo(expected.toBigDecimal())
    }

    /*
        정수 출력 테스트
     */

    @Test
    fun `결과가 정수면 정수 형태로 출력`() {
        val result = BigDecimal("3.0")

        assertSimpleTest {
            OutputView.displayResult(result)
            assertThat(output()).isEqualTo("결과 : 3")
        }
    }


    override fun runMain() {
        main()
    }
}