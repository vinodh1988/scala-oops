trait Task {
    def activity(): Unit = {
        println("Base task activity executed.")
    }
}

trait Print extends Task {
  abstract  override def activity(): Unit = {
        super.activity()
        println("Print activity executed.")
    }
}

trait Bind extends Task{
   abstract override def activity(): Unit = {
        super.activity()
        println("Bind activity executed.")
    }
}

trait Publish extends Task  {
     
    abstract override def activity(): Unit = {
        super.activity()
        println("Publishing activity executed.")
    }
}



object Main extends App {
    val publish = new Print with Bind with Publish {
        override def activity(): Unit = 
            {
            super.activity()
            println("Custom activity in Main executed.")
            }
    }
    publish.activity()  
}