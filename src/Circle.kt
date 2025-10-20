import kotlin.math.PI

// Класс круга
class Circle(var x: Int, var y: Int, var radius: Int) :
    Figure(0), Movable, Transforming {

    // Конструктор по умолчанию
    constructor() : this(0, 0, 1)

    // Площадь круга
    override fun area(): Float {
        return (PI * radius * radius).toFloat()
    }

    // Перемещение центра
    override fun move(dx: Int, dy: Int) {
        x += dx
        y += dy
    }

    // Масштабирование радиуса
    override fun resize(zoom: Int) {
        radius *= zoom
    }

    // Поворот круга вокруг точки (перемещаем центр)
    override fun rotate(direction: RotateDirection, centerX: Int, centerY: Int) {
        // Вычисляем относительные координаты
        val relX = x - centerX
        val relY = y - centerY

        // Поворачиваем координаты центра
        when (direction) {
            RotateDirection.Clockwise -> {
                x = centerX + relY
                y = centerY - relX
            }
            RotateDirection.CounterClockwise -> {
                x = centerX - relY
                y = centerY + relX
            }
        }
    }

    override fun toString(): String {
        return "Circle(x=$x, y=$y, radius=$radius, area=${area()})"
    }
}