/*
 * Complete the 'findSmallestMissingPositive' function below.
 *
 * The function is expected to return an INTEGER.
 * The function accepts INTEGER_ARRAY orderNumbers as parameter.
 */

// Finds the smallest missing positive integer in the array
fun findSmallestMissingPositive(orderNumbers: Array<Int>): Int {
    val size = orderNumbers.size
    var i = 0
    // Place each number x at index x-1 if possible
    while (i < size) {
        val x = orderNumbers[i]
        val correctIndex = x - 1
        // Swap x to its correct position if in range and not already there
        if (x in 1..size && x != orderNumbers[correctIndex]) {
            orderNumbers[i] = orderNumbers[correctIndex]
            orderNumbers[correctIndex] = x
        } else {
            i++
        }
    }
    // After rearrangement, the first index j where orderNumbers[j] != j+1 is the answer
    for (j in orderNumbers.indices) {
        if (orderNumbers[j] != j+1) {
            return j+1
        }
    }
    // If all positions are correct, return size+1
    return size + 1
}

fun main(args: Array<String>) {
    val orderNumbersCount = readLine()!!.trim().toInt()

    val orderNumbers = Array<Int>(orderNumbersCount, { 0 })
    for (i in 0 until orderNumbersCount) {
        val orderNumbersItem = readLine()!!.trim().toInt()
        orderNumbers[i] = orderNumbersItem
    }

    val result = findSmallestMissingPositive(orderNumbers)

    println(result)
}
