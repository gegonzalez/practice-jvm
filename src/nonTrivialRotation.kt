/*
 * Complete the 'isNonTrivialRotation' function below.
 *
 * The function is expected to return a BOOLEAN.
 * The function accepts following parameters:
 *  1. STRING s1
 *  2. STRING s2
 */

fun isNonTrivialRotation(s1: String, s2: String): Boolean {
    if (s1 == s2) return false



    return true
}

fun main(args: Array<String>) {
    val s1 = readLine()!!

    val s2 = readLine()!!

    val result = isNonTrivialRotation(s1, s2)

    println(if (result) 1 else 0)
}
