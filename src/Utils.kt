import java.math.BigInteger
import java.security.MessageDigest
import kotlin.io.path.Path
import kotlin.io.path.readLines

/**
 * Reads lines from the given input txt file.
 */
fun readInput(name: String) = Path("src/$name.txt").readLines()

/**
 * Call directly from the top-level main in DayNN.kt
 */
fun readDayInputs(): Pair<List<String>, List<String>> {
    val caller = StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE).callerClass
    val day = caller.simpleName.removeSuffix("Kt")
    require(day.matches(Regex("Day[0-9]{2}"))) { "Expected DayNN.kt, got $caller" }

    val path = "${day.lowercase()}/$day"
    return readInput("${path}_test") to readInput(path)
}

/**
 * Converts string to md5 hash.
 */
fun String.md5() = BigInteger(1, MessageDigest.getInstance("MD5").digest(toByteArray()))
    .toString(16)
    .padStart(32, '0')

/**
 * The cleaner shorthand for printing output.
 */
fun Any?.println() = println(this)
