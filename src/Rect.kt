import kotlin.math.abs

// Класс прямоугольника
class Rect(var x: Int, var y: Int, var width: Int, var height: Int) :
    Figure(0), Movable, Transforming {

    var color: Int = -1
    lateinit var name: String

    // Дополнительный конструктор
    constructor(rect: Rect) : this(rect.x, rect.y, rect.width, rect.height)

    // Перемещение
    override fun move(dx: Int, dy: Int) {
        x += dx
        y += dy
    }

    // Площадь
    override fun area(): Float {
        return (width * height).toFloat()
    }

    // Масштабирование
    override fun resize(zoom: Int) {
        width *= zoom
        height *= zoom
    }

    // Поворот на 90 градусов вокруг точки
    override fun rotate(direction: RotateDirection, centerX: Int, centerY: Int) {
        // Вычисляем относительные координаты
        val relX = x - centerX
        val relY = y - centerY

        // Поворачиваем координаты
        when (direction) {
            RotateDirection.Clockwise -> {
                // (x, y) -> (y, -x)
                x = centerX + relY
                y = centerY - relX
            }
            RotateDirection.CounterClockwise -> {
                // (x, y) -> (-y, x)
                x = centerX - relY
                y = centerY + relX
            }
        }

        // Меняем местами ширину и высоту
        val temp = width
        width = height
        height = temp
    }

    override fun toString(): String {
        return "Rect(x=$x, y=$y, width=$width, height=$height, area=${area()})"
    }
}