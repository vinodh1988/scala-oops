abstract class Animal {
    def speak(): String 
}

class Dog extends Animal {
    override def speak(): String = "Woof!"
}

object OverrideDemo extends App {
   // val genericAnimal = new Animal
    val dog:Animal = new Dog

   // println(genericAnimal.speak()) // Output: Generic animal sound
    println(dog.speak())           // Output: Woof!
}