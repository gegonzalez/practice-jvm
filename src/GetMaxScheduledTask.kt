/*
 * Complete the 'getMaxScheduledTasks' function below.
 *
 * The function is expected to return an INTEGER.
 * The function accepts following parameters:
 *  1. INTEGER_ARRAY taskComplexity
 *  2. INTEGER k
 */

fun getMaxScheduledTasks(taskComplexity: Array<Int>, k: Int): Int {
    // 1- evaluate the task complexity for each task
    // count those tasks if the task complexity is bigger that the previous task complexity than it passes
    // print the result
    if (taskComplexity.isEmpty()) return 0
    if (k == 0) return taskComplexity.toHashSet().size

    val complexityValues: Set<Int> = taskComplexity.toHashSet()
    var maxScheduledTasks = 0

    for (startValue in complexityValues) {
        // Avoid overflow when checking (startValue - k)
        val previousValueAsLong = startValue.toLong() - k.toLong()
        if (previousValueAsLong in Int.MIN_VALUE.toLong()..Int.MAX_VALUE.toLong()) {
            if (previousValueAsLong.toInt() in complexityValues) continue
        }

        var currentValue = startValue
        var countScheduledTasks = 1

        while (true) {
            // Avoid overflow when computing (currentValue + k)
            val nextValueAsLong = currentValue.toLong() + k.toLong()
            if (nextValueAsLong !in Int.MIN_VALUE.toLong()..Int.MAX_VALUE.toLong()) break

            val nextValue = nextValueAsLong.toInt()
            if (nextValue !in complexityValues) break

            currentValue = nextValue
            countScheduledTasks++
        }

        if (countScheduledTasks > maxScheduledTasks) {
            maxScheduledTasks = countScheduledTasks
        }
    }
    return maxScheduledTasks
}

fun getTotalX(a: Array<Int>, b: Array<Int>): Int {
    // Count integers x where:
    //  - every element in A divides x
    //  - x divides every element in B
    // Search space is [max(A), min(B)] because anything outside can't satisfy both constraints.
    if (a.isEmpty() || b.isEmpty()) return 0

    var validCount = 0
    val start = a.maxOrNull()!!
    val end = b.minOrNull()!!

    for (x in start..end) {
        val allADivideX = a.all { x % it == 0 }
        if (!allADivideX) continue

        val xDividesAllB = b.all { it % x == 0 }
        if (xDividesAllB) validCount++
    }

    return validCount
}

fun main(args: Array<String>) {
    val taskComplexityCount = readLine()!!.trim().toInt()

    val taskComplexity = Array<Int>(taskComplexityCount, { 0 })
    for (i in 0 until taskComplexityCount) {
        val taskComplexityItem = readLine()!!.trim().toInt()
        taskComplexity[i] = taskComplexityItem
    }

    val k = readLine()!!.trim().toInt()

    val result = getMaxScheduledTasks(taskComplexity, k)

    println(result)
}
