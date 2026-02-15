fun main() {
    try{
    print("Введите a, b, c, d: ")
    val a = readLine()!!.toDouble()
    val b = readLine()!!.toDouble()
    val c = readLine()!!.toDouble()
    val d = readLine()!!.toDouble()

    print("Введите x: ")
    val x = readLine()!!.toDouble()

    val inFirst = x in a..b
    val inSecond = x in c..b

    when {
        inFirst && inSecond -> println("x принадлежит пересечению отрезков")
        inFirst -> println("x принадлежит отрезку [a, b]")
        inSecond -> println("x принадлежит отрезку [c, d]")
        else -> println("x не принадлежит ни одному отрезку")
    }
        }catch(e:NumberFormatException)
    {
        println("неверный формат данных")
    }
}