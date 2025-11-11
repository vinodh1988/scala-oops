trait Process {
    def execute(): Unit
}

// Mixin with abstract method
trait Logging {
    def log(msg: String): Unit // abstract method
}

class FileProcess extends Process with Logging {
    override def execute(): Unit = {
        log("Starting file process")
        println("Processing file...")
        log("File process completed")
    }
    override def log(msg: String): Unit = println(s"[FileProcess] $msg")
}

// Mixin with abstract override method
trait Timing extends Process {
    abstract override def execute(): Unit = {
        val start = System.currentTimeMillis()
        super.execute()
        val end = System.currentTimeMillis()
        println(s"Execution took ${end - start} ms")
    }
}

class TimedFileProcess extends FileProcess with Timing

object Demo extends App {
    val p = new TimedFileProcess
    p.execute()

    val simpleProcess = new FileProcess with Timing
    simpleProcess.execute()
}