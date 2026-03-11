fun main(args: Array<String>) {
    var i : Int = 10
    val j: Int = 10

    i = 20

    println(i)
    println(j)

    var k : Int = 10
    var l: Int? = 20

    k = 20
    l = null
    println(k)
    println(l)

    val s = "ABC"
    val q = 1
    val w = 1L
    val d = 1.0
    val f = 1.0f
    println("s = " + s::class)
    println("i = " + q::class)
    println("l = " + w::class)
    println("d = " + d::class)
    println("f = " + f::class)


}