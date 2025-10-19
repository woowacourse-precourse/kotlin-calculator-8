package calculator

// 숫자 문자열 목록을 받아 덧셈 결과를 반환하는 클래스
class Caculator {
    fun addNumbers(numbers: List<String>): Int {
        var sum = 0
        for (numStr in numbers) {
            val num = numStr.toIntOrNull()
            if (num == null) {
                throw IllegalArgumentException("잘못된 숫자 형식입니다: $numStr")
            }
            if (num < 0) {
                throw IllegalArgumentException("음수는 사용할 수 없습니다.")
            }
            sum += num
        }
        return sum
    }
}