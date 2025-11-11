error id: file://<WORKSPACE>/tasktrait.scala:[394..397) in Input.VirtualFile("file://<WORKSPACE>/tasktrait.scala", "trait Task {
    def activity(): Unit 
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

class Publish extends Bind with Print {
    def 
    def publish(): Unit = {
        super.activity()
        println("Publishing activity executed.")
    }
}



object Main extends App {
    val publish = new Publish
    publish.publish()
}")
file://<WORKSPACE>/file:<WORKSPACE>/tasktrait.scala
file://<WORKSPACE>/tasktrait.scala:21: error: expected identifier; obtained def
    def publish(): Unit = {
    ^
#### Short summary: 

expected identifier; obtained def