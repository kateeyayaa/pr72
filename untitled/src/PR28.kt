fun main() {
    try {
        print("Введите a, b, c: ")
        val a = readLine()!!.toDouble()
        val b = readLine()!!.toDouble()
        val c = readLine()!!.toDouble()

        print("Введите d, e, f: ")
        val d = readLine()!!.toDouble()
        val e = readLine()!!.toDouble()
        val f = readLine()!!.toDouble()

        val D = a * e - b * d

        when {
            D != 0.0 -> {
                val x = (c * e - b * f) / D
                val y = (a * f - c * d) / D
                println("Единственное решение:")
                println("x = $x")
                println("y = $y")
            }

            else -> {
                println("Система не имеет единственного решения")
            }
        }
    }
        catch(e:NumberFormatException)
    {
        println("неверный формат данных")
    }
}