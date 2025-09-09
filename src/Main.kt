
fun main() {
    print("Введите число: ")
    val num = readln().toInt()

    if (num > 0)
    {
        var newNum = num
        var result = ""
        while (newNum > 0) {
            result = (newNum % 2).toString() + result
            newNum /= 2
        }
        println("Двоичное представление: $result")
    }
    else if (num == 0) { println(0) }
    else { println("Ошибка: введите натуральное число") }

    print("Введите число: ")
    val num2 = readln().toInt()
    println(num2.toString(2))
}