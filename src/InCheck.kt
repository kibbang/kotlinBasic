fun main(args: Array<String>) {
    val priceA: Int = 100

    if (priceA in arrayOf(100, 200, 300)) {
        println("priceA = $priceA")
    } else {
        println("priceA is not in the list")
    }
}