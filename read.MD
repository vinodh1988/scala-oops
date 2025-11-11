# Trait and `abstract override` in Scala

## Trait

A trait in Scala is similar to an interface in Java, but it can also contain concrete methods. Traits are used to define object types by specifying the signature of supported methods.

```scala
trait Logger {
    def log(msg: String): Unit
}
```

## `abstract override`

The `abstract override` modifier is used when you want to override a method in a trait, but you also want to require that another trait or class provides a concrete implementation. This is common in stackable modifications.

```scala
trait TimestampLogger extends Logger {
    abstract override def log(msg: String): Unit = {
        super.log(s"${java.time.Instant.now}: $msg")
    }
}
```

**Usage Example:**

```scala
class ConsoleLogger extends Logger {
    def log(msg: String): Unit = println(msg)
}

class MyApp extends ConsoleLogger with TimestampLogger

val app = new MyApp
app.log("Hello, Scala!") // Prints timestamp + message
```

## Key Points

- `abstract override` can only be used in traits.
- The trait must be mixed into a class or trait that provides a concrete implementation of the method being overridden.
- Useful for stackable behavior.


## `sealed` Keyword

The `sealed` keyword in Scala restricts where a trait or class can be extended. When a class or trait is marked as `sealed`, it can only be subclassed in the same file. This is useful for defining closed hierarchies, such as algebraic data types (ADTs).

```scala
sealed trait Shape
case class Circle(radius: Double) extends Shape
case class Rectangle(width: Double, height: Double) extends Shape
```

**Key Points:**

- Prevents extension outside the file, enabling exhaustive pattern matching.
- Commonly used for ADTs and ensuring all subclasses are known at compile time.
- Improves safety and maintainability.

## `sealed class`

A `sealed class` in Scala is similar to a sealed trait. It restricts subclassing to the same file, ensuring all subclasses are known at compile time. This is useful for exhaustive pattern matching and creating closed class hierarchies.

```scala
sealed class Animal
case class Dog(name: String) extends Animal
case class Cat(name: String) extends Animal
```

**Key Points:**

- Subclasses must be defined in the same file.
- Enables safer and more predictable pattern matching.
- Useful for modeling fixed sets of types.

## Sealed Methods and Variables

In Scala, the `sealed` keyword cannot be applied directly to methods or variables. It is only used for classes and traits to restrict their extension to the same file. If you want to control the visibility or inheritance of methods and variables, use access modifiers like `private`, `protected`, or `final`.

**Key Points:**

- `sealed` is not valid for methods or variables.
- Use `final` to prevent method overriding.
- Use `private` or `protected` to restrict access to variables and methods.

## Creating Trait Instances with Lambda Expressions

In Scala, you can create an instance of a trait by providing an implementation using a lambda (anonymous function), especially for traits with a single abstract method (SAM). This is similar to functional interfaces in Java.

```scala
val logger: Logger = (msg: String) => println(s"Log: $msg")
logger.log("Trait instance using lambda")
```

**Key Points:**

- Works for traits with a single abstract method.
- Enables concise instantiation without defining a new class.
- Useful for quick implementations and passing behavior as parameters.