/*
 * Complete the 'countResponseTimeRegressions' function below.
 *
 * The function is expected to return an INTEGER.
 * The function accepts INTEGER_ARRAY responseTimes as parameter.
 */
fun countElementsGreaterThenAverageOfPreviousElements(responseTimes: Array<Int>): Int {
    // If there are fewer than 2 elements, there is no "previous" set to compare with
    if (responseTimes.size <= 1) return 0

    var count = 0
    var sum = 0L // use Long to avoid overflow for large arrays / values

    for (i in responseTimes.indices) {
        if (i > 0) {
            // We want to check: responseTimes[i] > (prefixSum / i)
            // To avoid integer division issues and keep everything integral, compare:
            // responseTimes[i] * i > prefixSum
            val current = responseTimes[i].toLong()
            if (current > sum / i) {
                count++
            }
        }
        sum += responseTimes[i]
    }

    return count
}

fun main() {
//    val responseTimesCount = readln().trim().toInt()
//
//    val responseTimes = Array(responseTimesCount) { 0 }
//    for (i in 0..<responseTimesCount) {
//        val responseTimesItem = readln().trim().toInt()
//        responseTimes[i] = responseTimesItem
//    }
//
//    val result = countElementsGreaterThenAverageOfPreviousElements(responseTimes)
//
//    println(result)

//    var arr = arrayOf(1,3,4,7,8)
//    var mid = arr.size / 2 // 2 + 1
//
//    var arr = arrayOf(4,7,8)
//
//    println("mid:" + arr.size / 2)

    testPrintList()
}

fun mergeList(list1: List<Int>, list2: List<Int>): List<Int> {
    return list1 + list2
}

fun intersectList(list1: List<Int>, list2: List<Int>): List<Int> {
    val set2 = list2.toSet()
    list1.all { it == 0 }
    // distinct intersection, preserving list1 iteration order
    return list1.distinct().filter { it in list2 }
}

fun testPrintList() {
    val list1 = listOf(1,2,3)
    val list2 = listOf(2,3,4)
    val expectedIntersection = listOf(1,2,3,4)

    val mergedList = mergeList(list1, list2)
    println("new merged list $mergedList")

    val intersectList = intersectList(list1, list2)

    if (expectedIntersection == intersectList) {
        println("PASSED")
    } else {
        println("FAILED! intersected list: $intersectList")
    }
}
