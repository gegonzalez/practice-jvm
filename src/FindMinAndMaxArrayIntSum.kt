import java.math.BigInteger

/*
 * Complete the 'miniMaxSum' function below.
 *
 * The function accepts INTEGER_ARRAY arr as parameter.
 */

fun miniMaxSum(arr: Array<Int>) {
    // Promote to Long to avoid overflow
    val longArr = arr.map { it.toLong() }

    val total = longArr.sum()
    val minElement = longArr.minOrNull()!!
    val maxElement = longArr.maxOrNull()!!

    val minSum = total - maxElement
    val maxSum = total - minElement

    println("$minSum $maxSum")
}

fun arrayManipulation(n: Int, queries: Array<Array<Int>>): Long {
    val diff = LongArray(n + 1)

    for ((start, end, value) in queries) {
        diff[start - 1] += value.toLong()
        if (end < n) {
            diff[end] -= value.toLong()
        }
    }

    var max = 0L
    var current = 0L
    for (i in 0 until n) {
        current += diff[i]
        if (current > max) max = current
    }

    return max
}

fun main(args: Array<String>) {

    val arr = readLine()!!.trimEnd().split(" ").map{ it.toInt() }.toTypedArray()

    miniMaxSum(arr)
}
