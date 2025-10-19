package calculator

// 기본 및 커스텀 구분자로 문자열을 분리하는 책임을 가지는 클래스
class AddSplit {
    // 커스텀 구분자 패턴: //{구분자}\n{숫자들}
    private val regex = """//(.)\\n(.*)""".toRegex()

    // 빈 입력일 때 처리: 0으로 취급하는 리스트 반환
    fun emptyString(): List<String> {
        return listOf("0")
    }

    // 커스텀 구분자로 문자열 분리
    fun customString(input: String): List<String> {
        val matchResult = regex.find(input)
        if (matchResult != null) {
            val delimiter = matchResult.groupValues[1]
            val numbersPart = matchResult.groupValues[2]
            return numbersPart.split(delimiter,",",":")
        }
        return emptyList()
    }

    // 기본 구분자로 문자열 분리
    fun defaultString(input: String): List<String> {
        return input.split(",", ":")
    }
}