import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class FindSmallestMissingPositiveTest {
    @Test
    fun testEmptyInputReturnsOne() {
        assertEquals(1, findSmallestMissingPositive(arrayOf()))
    }

    @Test
    fun testAllNegativesReturnsOne() {
        assertEquals(1, findSmallestMissingPositive(arrayOf(-3, -2, -1)))
    }

    @Test
    fun testAllPositivesNoGaps() {
        assertEquals(4, findSmallestMissingPositive(arrayOf(1, 2, 3)))
    }

    @Test
    fun testAllPositivesWithGaps() {
        assertEquals(3, findSmallestMissingPositive(arrayOf(1, 2, 4, 5)))
    }

    @Test
    fun testUnsortedInput() {
        assertEquals(2, findSmallestMissingPositive(arrayOf(3, 4, -1, 1)))
    }

    @Test
    fun testDuplicates() {
        assertEquals(3, findSmallestMissingPositive(arrayOf(1, 1, 2, 2)))
    }

    @Test
    fun testLargeGap() {
        assertEquals(2, findSmallestMissingPositive(arrayOf(1, 1000)))
    }

    @Test
    fun testContainsZero() {
        assertEquals(3, findSmallestMissingPositive(arrayOf(0, 2, 2, 1, 1)))
    }

    @Test
    fun testSingleElementPositive() {
        assertEquals(1, findSmallestMissingPositive(arrayOf(2)))
    }

    @Test
    fun testSingleElementNegative() {
        assertEquals(1, findSmallestMissingPositive(arrayOf(-1)))
    }

    @Test
    fun testMixedValues() {
        assertEquals(1, findSmallestMissingPositive(arrayOf(7, 8, 9, 11, 12)))
    }

    @Test
    fun testAlreadyMissingOne() {
        assertEquals(1, findSmallestMissingPositive(arrayOf(2, 3, 4)))
    }

    @Test
    fun testAllConsecutiveExceptOne() {
        assertEquals(4, findSmallestMissingPositive(arrayOf(1, 2, 3, 5)))
    }

    @Test
    fun testLargeInput() {
        val size = 10000
        val arr = (1..size).toMutableList().toTypedArray()
        arr[4999] = size + 1 // Remove 5000
        assertEquals(5000, findSmallestMissingPositive(arr))
    }
}

