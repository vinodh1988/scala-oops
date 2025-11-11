trait Pizza {
    def description: String = "Plain pizza"
    def cost: Double = 5.0
}

trait CheeseTopping extends Pizza {
    abstract override def description: String = super.description + ", cheese"
    abstract override def cost: Double = super.cost + 1.5
}

trait PepperoniTopping extends Pizza {
    abstract override def description: String = super.description + ", pepperoni"
    abstract override def cost: Double = super.cost + 2.0
}

trait OliveTopping extends Pizza {
    abstract override def description: String = super.description + ", olives"
    abstract override def cost: Double = super.cost + 1.0
}

// Example usage
object PizzaShop extends App {
    val pizza1 = new Pizza with CheeseTopping with PepperoniTopping
    println(pizza1.description) // Plain pizza, cheese, pepperoni
    println(pizza1.cost)        // 8.5

    val pizza2 = new Pizza with OliveTopping with CheeseTopping
    println(pizza2.description) // Plain pizza, olives, cheese
    println(pizza2.cost)        // 7.5
}