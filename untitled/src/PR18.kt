fun main() {
    try {
        print("Введите размеры отверстия A и B: ")
        val A = readLine()!!.toDouble()
        val B = readLine()!!.toDouble()

        print("Введите размеры кирпича x, y, z: ")
        val x = readLine()!!.toDouble()
        val y = readLine()!!.toDouble()
        val z = readLine()!!.toDouble()

        val result = when {
            (x <= A && y <= B) || (x <= B && y <= A) -> "Кирпич проходит"
            (x <= A && z <= B) || (x <= B && z <= A) -> "Кирпич проходит"
            (y <= A && z <= B) || (y <= B && z <= A) -> "Кирпич проходит"
            else -> "Кирпич не проходит"
        }
        println(result)
    }catch(e:NumberFormatException)
    {
        println("неверный формат данных")
    }
}