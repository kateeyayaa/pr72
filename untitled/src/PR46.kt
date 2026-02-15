fun main() {
    try {
        print("Введите номер дня недели (1-7): ")
        val day = readLine()!!.toInt()

        when (day) {
            1, 2, 3, 4, 5 -> println("Рабочий день")
            6, 7 -> println("Выходной день")
            else -> println("Некорректный номер дня недели")
        }
    }catch(e:NumberFormatException)
{
    println("неверный формат данных")
}
}