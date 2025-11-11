// Base class
class Shape(name: String) {
    def area(): Double = {
        println(s"$name: Area not defined")
        0.0
    }
}

// Subclass: Circle
class Circle(name: String, radius: Double) extends Shape(name) {
    override def area(): Double = {
        val a = Math.PI * radius * radius
        println(s"$name : Area of Circle = $a")
        a
    }
}

// Subclass: Rectangle
class Rectangle(name: String, width: Double, height: Double) extends Shape(name) {
    override def area(): Double = {
        val a = width * height
        println(s"$name : Area of Rectangle = $a")
        a
    }
}

object ShapeDemo {
    def main(args: Array[String]): Unit = {
        var s:Shape = new Shape("GenericShape")
        s.area()

        s = new Circle("CircleOne", 5.0)
        s.area()

        s = new Rectangle("RectangleOne", 4.0, 6.0)
        s.area()
    }
}