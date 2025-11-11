trait Logger {
    def log(msg: String): Unit = println(s"LOG: $msg")
}

trait TimestampLogger extends Logger {
    abstract override def log(msg: String): Unit = {
        super.log(s"${java.time.Instant.now}: $msg")
    }
}

trait ShortLogger extends Logger {
    val maxLength: Int = 15
    abstract override def log(msg: String): Unit = {
        super.log(
            if (msg.length <= maxLength) msg
            else msg.take(maxLength) + "..."
        )
    }
}

class Service extends Logger {
    def process(): Unit = {
        log("Service started")
        // ... do work
        log("Service finished successfully")
    }
}

// Multiple inheritance and composition using traits
class MyService extends Service
    with TimestampLogger
    with ShortLogger {
    override val maxLength: Int = 20
}

object TraitExampleApp extends App {
    val service = new MyService
    service.process()
}