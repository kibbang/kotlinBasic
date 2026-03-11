fun main(args: Array<String>) {

    val priceA: Int = 100
    val priceB: Int = 200

    sumPrice(priceA, priceB)

    println(sumPrice(priceA, priceB))
}

fun sumPrice(price1: Int, price2: Int): Int {
    val price = price1 + price2
    return price
}