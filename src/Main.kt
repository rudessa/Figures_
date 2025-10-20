fun main() {
    println("=== Демонстрация работы с фигурами ===\n")

    // Создаем фигуры
    val rect = Rect(2, 2, 4, 2)
    val circle = Circle(4, 3, 2)
    val square = Square(8, -2, 4)

    // Массив фигур
    val figures: Array<Figure> = arrayOf(rect, circle, square)

    println("--- Исходные фигуры ---")
    figures.forEach { println(it) }

    // Тест перемещения
    println("\n--- Перемещение на (2, 1) ---")
    figures.forEach {
        if (it is Movable) {
            it.move(2, 1)
            println(it)
        }
    }

    // Тест масштабирования
    println("\n--- Масштабирование с коэффициентом 2 ---")
    figures.forEach {
        if (it is Transforming) {
            it.resize(2)
            println(it)
        }
    }

    // Тест поворота по часовой стрелке
    println("\n--- Поворот по часовой стрелке вокруг (0, 0) ---")
    figures.forEach {
        if (it is Transforming) {
            it.rotate(RotateDirection.Clockwise, 0, 0)
            println(it)
        }
    }

    // Тест поворота против часовой стрелки
    println("\n--- Поворот против часовой стрелки вокруг (5, 5) ---")
    val testRect = Rect(2, 4, 4, 2)
    println("До поворота: $testRect")
    testRect.rotate(RotateDirection.CounterClockwise, 0, 0)
    println("После поворота: $testRect")

    // Демонстрация полиморфизма
    println("\n--- Полиморфизм: работа через базовый класс ---")
    val f1: Figure = Rect(0, 0, 5, 3)
    val f2: Figure = Circle(0, 0, 3)
    val f3: Figure = Square(0, 0, 4)

    println("Площадь прямоугольника: ${f1.area()}")
    println("Площадь круга: ${f2.area()}")
    println("Площадь квадрата: ${f3.area()}")

    // Демонстрация работы с интерфейсом Movable
    println("\n--- Работа через интерфейс Movable ---")
    val movables: Array<Movable> = arrayOf(rect, circle, square)
    movables.forEach {
        it.move(-1, -1)
        println(it)
    }
}