fun main(args: Array<String>) {

    val priceA: Int = 100
    val priceB: Int = 200
    val priceC: Int? = null

    if (priceA >= priceB) {
        println("priceA = $priceA")
    } else {
        println("priceB = $priceB")
    }

    if (priceC != null) {
        println("priceC = $priceC")
    } else {
        println("priceC is null")
    }
}