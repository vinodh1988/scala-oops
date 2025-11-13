object MultiThread {
    def main(args: Array[String]): Unit = {
        val documents = (1 to 30).map(i => s"Document-$i").toList
        val bindBooks = (1 to 30).map(i => s"Bind-Book-$i").toList
        val packBooks = (1 to 30).map(i => s"Pack-Book-$i").toList

        class Worker(name: String, items: List[String], action: String) extends Runnable {
            override def run(): Unit = {
                for (item <- items) {
                    println(s"[$name] $action: $item")
                    // small sleep and yield to encourage time-sharing / interleaving
                    try Thread.sleep(10L) catch { case _: InterruptedException => }
                   
                }
            }
        }

        val t1 = new Thread(new Worker("Printer", documents, "Printing"))
        val t2 = new Thread(new Worker("Binder", bindBooks, "Binding"))
        val t3 = new Thread(new Worker("Packer", packBooks, "Packing"))

        // set same priority to encourage time sharing
        t1.setPriority(Thread.NORM_PRIORITY)
        t2.setPriority(Thread.NORM_PRIORITY)
        t3.setPriority(Thread.NORM_PRIORITY)

        t1.start(); t2.start(); t3.start()
 t1.join(); t2.join(); t3.join()
        println("All tasks completed.")
    }
}