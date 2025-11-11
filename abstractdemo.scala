abstract class Vehicle(val name: String) {
    def start(): Unit
    def stop(): Unit
}

class Car(name: String) extends Vehicle(name) {
    override def start(): Unit = println(s"$name car started.")
    override def stop(): Unit = println(s"$name car stopped.")
}

class Bike(name: String) extends Vehicle(name) {
    override def start(): Unit = println(s"$name bike started.")
    override def stop(): Unit = println(s"$name bike stopped.")
}

object AbstractDemoApp extends App {
    val car:Vehicle = new Car("Toyota")
    val bike:Vehicle = new Bike("Yamaha")

    car.start()
    car.stop()
    bike.start()
    bike.stop()
}