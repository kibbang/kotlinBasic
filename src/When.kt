fun main(args: Array<String>) {
    val price: Int = 100

    when (price) {
        100 -> println("price = $price")
        200 -> println("price = $price")
        else -> println("price is not in the list")
    }


    when (price) {
        in 100..199 -> println("price = $price")
        in 200..299 -> println("price = $price")
        in 300..399 -> println("price = $price")
        else -> println("price is not in the list")
    }
}