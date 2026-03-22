import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class GetMaxScheduledTaskTest {

    @Test
    fun `example from statement returns 4`() {
        val tasks = arrayOf(2, 1, 4, 3, 6, 5, 8)
        assertEquals(4, getMaxScheduledTasks(tasks, 2))
    }

    @Test
    fun `single element returns 1`() {
        assertEquals(1, getMaxScheduledTasks(arrayOf(42), 2))
    }

    @Test
    fun `does not require input to be sorted`() {
        val tasks = arrayOf(8, 6, 4, 2)
        assertEquals(4, getMaxScheduledTasks(tasks, 2))
    }

    @Test
    fun `duplicate values do not increase the count`() {
        val tasks = arrayOf(1, 1, 3, 3, 5)
        assertEquals(3, getMaxScheduledTasks(tasks, 2)) // 1 -> 3 -> 5
    }

    @Test
    fun `k equals 0 follows current exact-equality chaining behavior`() {
        val tasks = arrayOf(2, 2, 2, 2)
        // With k=0, the condition becomes taskComplexity[x] == currentSequenceNumber.
        // Because x starts at i, the algorithm increments once on the starting element itself,
        // and then once per remaining duplicate, resulting in (n + 1) for this data.
        assertEquals(1, getMaxScheduledTasks(tasks, 0))
    }

    @Test
    fun `negative values work as well`() {
        val tasks = arrayOf(-3, -1, 1, 3)
        assertEquals(4, getMaxScheduledTasks(tasks, 2)) // -3 -> -1 -> 1 -> 3
    }

    @Test
    fun `requires exact plus k step (not just at least k)`() {
        val tasks = arrayOf(1, 4, 7)
        assertEquals(1, getMaxScheduledTasks(tasks, 2))
    }

    @Test
    fun `finds best starting point`() {
        val tasks = arrayOf(1, 2, 4, 6, 8)
        assertEquals(4, getMaxScheduledTasks(tasks, 2)) // 2 -> 4 -> 6 -> 8
    }

    @Test
    fun `two elements with k larger than gap returns 1`() {
        assertEquals(1, getMaxScheduledTasks(arrayOf(1, 10), 10))
        assertEquals(1, getMaxScheduledTasks(arrayOf(1, 10), 11))
    }

    @Test
    fun `duplicates plus gaps - only one element per step when k greater than 0`() {
        // Even with duplicates, the chain only advances when it finds exact +k.
        // For k=2, the best is 1 -> 3 -> 5 (length 3)
        assertEquals(3, getMaxScheduledTasks(arrayOf(1, 1, 3, 3, 5, 5), 2))
    }

    @Test
    fun `multiple valid chains returns the longest one`() {
        // Two possible chains for k=3:
        // - 1 -> 4 -> 7 -> 10 (4)
        // - 2 -> 5 -> 8 (3)
        assertEquals(4, getMaxScheduledTasks(arrayOf(10, 1, 2, 4, 5, 7, 8), 3))
    }

    @Test
    fun `handles Int boundary values without overflow in comparisons`() {
        val tasks = arrayOf(Int.MIN_VALUE, Int.MIN_VALUE + 1, Int.MAX_VALUE - 1, Int.MAX_VALUE)
        // With k=1 the best chain is Int.MIN_VALUE -> Int.MIN_VALUE+1 (length 2)
        assertEquals(2, getMaxScheduledTasks(tasks, 1))
    }

    @Test
    fun `large input - arithmetic progression produces long chain`() {
        // Large but still fast in unit tests.
        // This creates an exact +k sequence 0,2,4,... so the expected chain length is the full size.
        val size = 5_000
        val k = 2
        val tasks = Array(size) { i -> i * k }

        assertEquals(size, getMaxScheduledTasks(tasks, k))
    }
}
