import java.text.SimpleDateFormat
import java.util.Locale

/*
 * Complete the 'timeConversion' function below.
 *
 * The function is expected to return a STRING.
 * The function accepts STRING s as parameter.
 */

fun timeConversion(s: String): String {
    val inputFormat = SimpleDateFormat("hh:mm:ssa", Locale.ENGLISH)
    val outputFormat = SimpleDateFormat("HH:mm:ss", Locale.ENGLISH)

    val date = inputFormat.parse(s)
    return outputFormat.format(date)
}

fun main() {
    val s = readln()

    val result = timeConversion(s)

    println(result)
}
