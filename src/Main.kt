/*
 * Complete the 'countResponseTimeRegressions' function below.
 *
 * The function is expected to return an INTEGER.
 * The function accepts INTEGER_ARRAY responseTimes as parameter.
 */
private fun countElementsGreatThanAverageOfPreviousElements(responseTimes: Array<Int>): Int {
    if (responseTimes.size <= 1) return 0

    var sum = 0L
    var count = 0

    for (i in responseTimes.indices) {
        if (i > 0) {
            val current = responseTimes[i].toLong()
            if (current * i > sum) {
                count++;
            }
        }
        sum += responseTimes[i]
    }
    println("sum: $sum")
    return count
}

fun main() {
    val responseTimes = arrayOf(1,1,3,4)

    val result = countElementsGreatThanAverageOfPreviousElements(responseTimes)

    println("result: $result")
}
