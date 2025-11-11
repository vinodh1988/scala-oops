error id: file://<WORKSPACE>/tasktrait.scala:[407..413) in Input.VirtualFile("file://<WORKSPACE>/tasktrait.scala", "trait Task {
    def activity(): Unit
}

trait Print extends Task {
    override def activity(): Unit = {
        println("Print activity executed.")
    }
}

trait Bind extends Task{
    override def activity(): Unit = {
        println("Bind activity executed.")
    }
}

class Publish extends Task {
    override def activity(): Unit = {
        println("Publishing activity executed.")
    }
}

class 

object Main extends App {
    val publish = new Publish
    publish.activity()
}")
file://<WORKSPACE>/file:<WORKSPACE>/tasktrait.scala
file://<WORKSPACE>/tasktrait.scala:25: error: expected identifier; obtained object
object Main extends App {
^
#### Short summary: 

expected identifier; obtained object