// `test/GetMinimumDaysTest.kt`
import org.junit.jupiter.api.Assertions.assertArrayEquals
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class GetMinimumDaysTest {

    @Test
    fun `returns 0 when k is 0`() {
        val result = getMinimumDays(arrayOf(10, 20), arrayOf(2, 5), 0)
        assertEquals(0, result)
    }

    @Test
    fun `returns size when k is greater than taskLoad size`() {
        val taskLoad = arrayOf(10, 20)
        val dailyProcessing = arrayOf(2, 5)

        val result = getMinimumDays(taskLoad, dailyProcessing, 5)

        assertEquals(2, result)
    }

    @Test
    fun `computes ceiling days and returns k-th smallest`() {
        // days: ceil(10/3)=4, ceil(5/2)=3, ceil(8/4)=2 -> sorted [2,3,4]
        val result = getMinimumDays(arrayOf(10, 5, 8), arrayOf(3, 2, 4), 2)
        assertEquals(3, result)
    }

    @Test
    fun `handles exact division`() {
        // days: 8/4=2, 9/3=3 -> sorted [2,3]
        val result = getMinimumDays(arrayOf(8, 9), arrayOf(4, 3), 1)
        assertEquals(2, result)
    }

    @Test
    fun `returns maximum when k equals size`() {
        // days: ceil(1/2)=1, ceil(10/3)=4, ceil(6/6)=1 -> sorted [1,1,4]
        val result = getMinimumDays(arrayOf(1, 10, 6), arrayOf(2, 3, 6), 3)
        assertEquals(4, result)
    }

}