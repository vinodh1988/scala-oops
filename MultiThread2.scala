import scala.util.Random

object MultiThread2 extends App {
    class TaskThread(name: String, stopNumber: Int, purpose: String) extends Thread(name) {
        override def run(): Unit = {
            val rand = new Random()
            var running = true
            while (running) {
                val num = rand.nextInt(100)
                println(s"[$name] Purpose: $purpose - Generated: $num")
                if (num == stopNumber) {
                    println(s"[$name] Stopping as encountered $stopNumber")
                    running = false
                }
                Thread.sleep(200)
            }
        }
    }

    val thread1 = new TaskThread("Thread-1", 15, "Logging numbers")
    val thread2 = new TaskThread("Thread-2", 52, "Calculating stats")
    val thread3 = new TaskThread("Thread-3", 99, "Monitoring events")

    thread1.start()
    thread2.start()
    thread3.start()
}