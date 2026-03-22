import java.util.LinkedList
import kotlin.math.ceil

/*
 * Complete the 'dynamicArray' function below.
 *
 * The function is expected to return an INTEGER_ARRAY.
 * The function accepts following parameters:
 *  1. INTEGER n
 *  2. 2D_INTEGER_ARRAY queries
 * List<int> answersArray = new List<int>();
    int lastAnswer = 0;

    for(int i = 0; i < queries.Count; i++){
        int x = queries[i][1];
        int y = queries[i][2];
        if(queries[i][0] == 1){
            int idx = (x^lastAnswer) % n;
            arr[idx].Add(y);
        }else if(queries[i][0] == 2){
            int idx = (x ^ lastAnswer) % n;
            lastAnswer = arr[idx][y % arr[idx].Count];
            answersArray.Add(lastAnswer);
        }
    }
    return answersArray;
 */

// Create a linked list of n empty lists: arr = [ [], [], ... [] ]

fun main() {
//    val n = readln().toInt()
//    val list: LinkedList<Int> = LinkedList()
    val list = mutableListOf(5,6,4,9,4,6)
//    for(i in 1..n) {
        println(list)
//    }
    // Add a new element to the end of the list: arr[idx].Add(y)
    list.add(7)
    println("new list: $list")
    //    ****************
    // Create a linked list of n empty lists: arr = [ [], [], ... [] ]
     val arr = Array(3) { mutableListOf<Int>() }
     println("arr: ${arr.contentDeepToString()}")
     arr[0].add(1)
     arr[1].add(2)

    println("arr first element: ${arr[0]}")
     println("arr second element: ${arr[1]}")

    //    ****************
    val set = setOf(5,6,4,9,4,6)
    println("set: $set")

    //    ****************
    val set2 = set.toMutableSet()
    set2.add(7)
    for (element in set2) {
        println("set2 element: $element")
    }

    val myMap = mapOf("home" to Address("home address"),
        "office" to "office address")
    for (map in myMap) {
        println(map)
    }
}

data class Address(val value: String)

class Address2(value: String)

fun getMinimumDays(taskLoad: Array<Int>, dailyProcessing: Array<Int>, k: Int): Int {
    // 1- calculate the minimum number of days for k servers to become idle
    if (k == 0) return 0
    if (k > taskLoad.size) return taskLoad.size

    for (i in 0..<taskLoad.size) {
        val currentDays = ceil(taskLoad[i].toDouble() / dailyProcessing[i].toDouble()).toInt()
        taskLoad[i] = currentDays
    }

    val minDays = taskLoad.sorted()
    return minDays[k-1]
}


fun dynamicArray(n: Int, queries: Array<Array<Int>>): Array<Int> {
    val arr = Array(n) { mutableListOf<Int>() }
    var lastAnswer = 0
    val answersArray = mutableListOf<Int>()

    for(query in queries) {
        val type = query[0]
        val x = query[1]
        val y = query[2]
        if(type == 1) {
            val idx = (query[1] xor lastAnswer) % n
            arr[idx].add(y)
        } else if (type == 2) {
            val idx = (x xor lastAnswer) % n
            lastAnswer = arr[idx][y % arr[idx].size]
            answersArray.add(lastAnswer)
        }
    }
    return answersArray.toTypedArray()
}

fun rotateLeft(d: Int, arr: Array<Int>): Array<Int> {
    val rotatedArray = Array(arr.size) {0}
    for(i in arr.indices) {
        if(i - d < 0) {
            rotatedArray[i - d + arr.size] = arr[i]
        } else {
            rotatedArray[i-d] = arr[i]
        }
    }
    return rotatedArray
}

fun rotateRight(d: Int, arr: Array<Int>): Array<Int> {
    val rotatedArray = Array(arr.size) {0}
    for(i in arr.indices) {
        if(i + d >= arr.size) {
            rotatedArray[i + d - arr.size] = arr[i]
        } else {
            rotatedArray[i + d] = arr[i]
        }

        rotatedArray[(i + d) % arr.size] = arr[i]
    }
    return rotatedArray
}

fun rotateRightBest(d: Int, arr: Array<Int>): Array<Int> {
    val n = arr.size
    if (n == 0) return arr

    val shift = ((d % n) + n) % n  // handles large and negative d safely
    val rotatedArray = Array(n) { 0 }

    for (i in arr.indices) {
        val newIndex = (i + shift) % n
        rotatedArray[newIndex] = arr[i]
    }

    return rotatedArray
}

fun rotateLeftBest(d: Int, arr: Array<Int>): Array<Int> {
    val n = arr.size
    if (n == 0) return arr

    val shift = ((d % n) + n) % n  // handles large and negative d safely
    val rotatedArray = Array(n) { 0 }

    for (i in arr.indices) {
        val newIndex = (i - shift + n) % n
        rotatedArray[newIndex] = arr[i]
    }

    return rotatedArray
}

fun gradingStudents(grades: Array<Int>): Array<Int> =
    grades.map { g ->
        if (g < 38) g
        else {
            val next = ((g + 4) / 5) * 5
            if (next - g < 3) next else g
        }
    }.toTypedArray()

fun matchingStrings(stringList: Array<String>, queries: Array<String>): Array<Int> =
    queries.map { query -> stringList.count { it == query } }.toTypedArray()

fun xmain() {

    rotateLeftBest(2, arrayOf(1,2,3,4,5))


    val first_multiple_input = readln().trimEnd().split(" ")

    val n = first_multiple_input[0].toInt()

    val q = first_multiple_input[1].toInt()

    val queries = Array(q) { Array(3) { 0 } }

    for (i in 0..< q) {
        queries[i] = readln().trimEnd().split(" ").map{ it.toInt() }.toTypedArray()
    }

    val result = dynamicArray(n, queries)

    println(result.joinToString("\n"))
}
