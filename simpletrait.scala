trait Greeter {
    def greet(name: String): Unit
}

trait Alter {
    def done(name:String): Unit = {
        println(s"Done for $name")
    }
}

class SimpleGreeter extends Greeter {
    def greet(name: String): Unit = {
        println(s"Hello, $name!")
    }
}

object SimpleTraitDemo {
    def main(args: Array[String]): Unit = {
        val greeter: Greeter = new SimpleGreeter
        greeter.greet("Scala User")
        val anotherGreeter: Greeter = new Greeter {
            def greet(name: String): Unit = {
                println(s"Hi there, $name! Welcome to Scala.")
            }
        }
        anotherGreeter.greet("Scala Enthusiast")
        val obj:Alter=new Alter() {
            override def done(name: String): Unit = {
                println(s"Custom done for $name")
            }
        }
        obj.done("Vinodh")

        //val newone:Alter = (x:String) => println(s"Lambda done for $x")
        //newone.done("LambdaUser")
       // val lambdaGreeter: Greeter = new Greeter
        //lambdaGreeter.greet("so")
// this syntax is alternative for anonymoous block if and only if
    //trait has only one abstract method
         val spotGreet:Greeter = (name: String) => println(s"Spot greeting for $name")
         spotGreet.greet("SpotUser")
    }
}