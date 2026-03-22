import kotlin.test.Test
import kotlin.test.assertEquals

class CountResponseTimeRegressionsTest {

    @Test
    fun `no regressions for single or equal values`() {
        assertEquals(0, countElementsGreaterThenAverageOfPreviousElements(arrayOf(100)))
        assertEquals(0, countElementsGreaterThenAverageOfPreviousElements(arrayOf(100, 100)))
    }

    @Test
    fun `one clear regression`() {
        // Conceptually: avg before index 1 is 100, 200 > 100 -> expect 1 regression
        assertEquals(1, countElementsGreaterThenAverageOfPreviousElements(arrayOf(100, 200)))
    }

    @Test
    fun `multiple regressions in mixed sequence`() {
        // [100, 200, 150, 300]
        // Intended: 2 regressions (based on previous reasoning)
        assertEquals(2, countElementsGreaterThenAverageOfPreviousElements(arrayOf(100, 200, 150, 300)))
    }
}
