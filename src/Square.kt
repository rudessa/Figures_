// Класс квадрата
class Square(var x: Int, var y: Int, var side: Int) :
    Figure(0), Movable, Transforming {

    // Конструктор по умолчанию
    constructor() : this(0, 0, 1)

    // Площадь квадрата
    override fun area(): Float {
        return (side * side).toFloat()
    }

    // Перемещение
    override fun move(dx: Int, dy: Int) {
        x += dx
        y += dy
    }

    // Масштабирование
    override fun resize(zoom: Int) {
        side *= zoom
    }

    // Поворот на 90 градусов вокруг точки
    override fun rotate(direction: RotateDirection, centerX: Int, centerY: Int) {
        // Вычисляем относительные координаты
        val relX = x - centerX
        val relY = y - centerY

        // Поворачиваем координаты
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
        // Размер квадрата не меняется при повороте
    }

    override fun toString(): String {
        return "Square(x=$x, y=$y, side=$side, area=${area()})"
    }
}