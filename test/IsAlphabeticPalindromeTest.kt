import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Test

class IsAlphabeticPalindromeTest {
    @Test
    fun testEmptyString() {
        assertTrue(isAlphabeticPalindrome(""))
    }

    @Test
    fun testOnlySymbolsAndDigits() {
        assertTrue(isAlphabeticPalindrome("1234!@#$")) // No letters, should be true
    }

    @Test
    fun testSimplePalindrome() {
        assertTrue(isAlphabeticPalindrome("AbBa"))
    }

    @Test
    fun testPalindromeWithSymbols() {
        assertTrue(isAlphabeticPalindrome("A!b@B#a"))
    }

    @Test
    fun testNotPalindrome() {
        assertFalse(isAlphabeticPalindrome("abcde"))
    }

    @Test
    fun testMixedCasePalindrome() {
        assertTrue(isAlphabeticPalindrome("AbaBa"))
    }

    @Test
    fun testPalindromeWithDigitsAndSymbols() {
        assertTrue(isAlphabeticPalindrome("0ab9ba()"))
    }

    @Test
    fun testSingleLetter() {
        assertTrue(isAlphabeticPalindrome("x"))
    }

    @Test
    fun testTwoDifferentLetters() {
        assertFalse(isAlphabeticPalindrome("ab"))
    }

    @Test
    fun testLongPalindrome() {
        assertTrue(isAlphabeticPalindrome("A man, a plan, a canal: Panama"))
    }

    @Test
    fun testLongNonPalindrome() {
        assertFalse(isAlphabeticPalindrome("This is not a palindrome!"))
    }
}

