package calculator

fun main() {
    val n = readLine() ?: ""
    var new = ",|:"
    if(n == "") {
        print(0)
        return
    }
    if(n.startsWith("//")) {
        val separate = n.indexOf("\n")
        new = n.substring(2, separate)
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
    println(sum)
}
