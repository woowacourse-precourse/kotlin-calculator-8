package calculator

fun main() {
    var n = readLine() ?: ""
    var new = ",|:"
    if(n == "") {
        print(0)
        return
    }
    if(n.startsWith("//")) {
        val separate = n.indexOf("\\n")
        if(separate == -1) throw IllegalArgumentException()
        new = n.substring(2, separate)
        n = n.substring(separate+2)
    }
    val arr = n.split(Regex(new))

    arr.map {
        it.toInt() ?: throw IllegalArgumentException()
    }
    val minus = arr.filter {
        it.toInt() < 0
    }
    if(minus.isNotEmpty()) throw IllegalArgumentException()

    var sum = 0
    for(i in arr){
        sum += i.toInt()
    }
    println("결과 : $sum")
}
