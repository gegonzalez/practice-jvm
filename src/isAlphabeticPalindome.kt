/*
 * Complete the 'isAlphabeticPalindrome' function below.
 *
 * The function is expected to return a BOOLEAN.
 * The function accepts STRING code as parameter.
 *
 * Given a string containing letters, digits, and symbols, determine if it reads
 * the same forwards and backwards when considering only alphabetic characters (case-insensitive).
 *
 * Constraints
    0 <= code.length <= 1000
    For all 0 <= i < code.length: 33 <= ASCII(code[i]) <= 126
    code contains only printable ASCII characters (letters, digits, symbols)

 - Step 1: Extract only letters → ['A','b','B','a']
 - Step 2: Convert to lowercase → ['a','b','b','a']
 - Step 3: Compare sequence forward and backward: 'abba' == 'abba' → true
 */

fun isAlphabeticPalindrome(code: String): Boolean {
    val letters = code.filter { it != ' ' && it.isLetter() }.lowercase()
//    println(letters)
    for (i in letters.indices) {
        if (letters[i] != letters[letters.length - i-1]) {
            return false
        }
    }
    return true
}

fun countApplesAndOranges(s: Int, t: Int, a: Int, b: Int, apples: Array<Int>, oranges: Array<Int>): Unit {
    // 1- calculate thrown distances for apples and oranges
    // 2- calculate amount of apples and oranges in house's range

    apples.size

    val thrownApples = apples.map { apple -> apple + a }
    val thrownOranges = oranges.map { orange -> orange + b }

    val numberOfApples = thrownApples.count { it in s..t }
    val numberOfOranges = thrownOranges.count { it in s..t }

    println(numberOfApples)
    println(numberOfOranges)
}


fun main() {
    val code = "0ab9ba()"

    val result = isAlphabeticPalindrome(code)

    println(if (result) 1 else 0)
}
