package calculator

object StringCalculator {
    private val DEFAULT_SEPARATOR = charArrayOf(',',':')

    fun add(text: String?): Int{
        if(text.isNullOrBlank()){
            return 0
        }

        val numbers=parseNumber(text)
        negativeNumbers(numbers)

        var sum = 0

        for(number in numbers){
            sum += number
        }

        return sum
    }

    private fun parseNumber(text: String): List<Int>{
        val pairs = ADD_SEPARATOR(text)

        val separators = pairs.first
        val formula = pairs.second

        val stringNumbers = formula.split(*separators)

        val numbers = mutableListOf<Int>()

        for(str in stringNumbers){
            val number = str.toIntOrNull()

            if(number == null){
                throw IllegalArgumentException("숫자가 아닌 값 포함.")
            }else{
                numbers.add(number)
            }
        }
        return numbers
    }

    private fun ADD_SEPARATOR(text: String): Pair<CharArray, String> {
        val str = "\\n"
        if (text.startsWith("//") && text.contains(str)) {
            val newSeparator = text[2]

            val newText = text.substringAfter(str)
            return Pair(charArrayOf(newSeparator), newText)
        }

        return Pair(DEFAULT_SEPARATOR, text)
    }

    private fun negativeNumbers(numbers: List<Int>) {
        val negativeNumbers = mutableListOf<Int>()
        for (number in numbers) {
            if (number < 0) {
                negativeNumbers.add(number)
            }
        }

        if (negativeNumbers.isNotEmpty()) {
            throw IllegalArgumentException("음수는 입력할 수 없습니다.")
        }
    }
}