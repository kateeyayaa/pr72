fun main() {
        try {
            print("Введите первое число: ")
            var a = readLine()!!.toDouble()

            print("Введите второе число: ")
            val b = readLine()!!.toDouble()

            a = when {
                a <= b -> 0.0
                else -> a
            }

            println("Результат: a = $a, b = $b")
        }catch(e:NumberFormatException)
{
    println("неверный формат данных")
}

}