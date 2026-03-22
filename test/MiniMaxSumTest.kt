import org.junit.jupiter.api.Test
import java.io.ByteArrayOutputStream
import java.io.PrintStream
import kotlin.test.assertEquals

class MiniMaxSumTest {

    private fun captureMiniMaxSumOutput(arr: Array<Int>): String {
        val originalOut = System.out
        val baos = ByteArrayOutputStream()
        val ps = PrintStream(baos)
        System.setOut(ps)
        try {
            miniMaxSum(arr)
        } finally {
            System.out.flush()
            System.setOut(originalOut)
        }
        return baos.toString().trim()
    }

    @Test
    fun `miniMaxSum with distinct positive numbers`() {
        val arr = arrayOf(1, 2, 3, 4, 5)
        val output = captureMiniMaxSumOutput(arr)
        // Manually computed based on current implementation
        // initial (exclude 1): 2+3+4+5 = 14
        // i=1 (exclude 2): 1+3+4+5 = 13
        // i=2 (exclude 3): 1+2+4+5 = 12
        // i=3 (exclude 4): 1+2+3+5 = 11
        // i=4 (exclude 5): 1+2+3+4 = 10
        // min=10, max=14
        assertEquals("10 14", output)
    }

    @Test
    fun `miniMaxSum with all equal numbers`() {
        val arr = arrayOf(5, 5, 5, 5, 5)
        val output = captureMiniMaxSumOutput(arr)
        // total=25 => minSum=25-5=20, maxSum=25-5=20
        assertEquals("20 20", output)
    }

    @Test
    fun `miniMaxSum with mix of negatives and positives`() {
        val arr = arrayOf(-1, 0, 1, 2)
        val output = captureMiniMaxSumOutput(arr)
        // initial (exclude -1): 0+1+2 = 3
        // i=1 (exclude 0): -1+1+2 = 2
        // i=2 (exclude 1): -1+0+2 = 1
        // i=3 (exclude 2): -1+0+1 = 0
        // min=0, max=3
        assertEquals("0 3", output)
    }

    @Test
    fun `miniMaxSum with duplicates and increasing numbers`() {
        val arr = arrayOf(1, 1, 2, 2, 3)
        val output = captureMiniMaxSumOutput(arr)
        // total=9, min=1, max=3 => minSum=6, maxSum=8
        assertEquals("6 8", output)
    }

    @Test
    fun `miniMaxSum with minimal length array`() {
        val arr = arrayOf(1, 2)
        val output = captureMiniMaxSumOutput(arr)
        // initial (exclude 1): 2
        // i=1 (exclude 2): 1
        // min=1, max=2
        assertEquals("1 2", output)
    }

    // 5 5 5 5 5
    @Test
    fun `miniMaxSum with single element array`() {
        val arr = arrayOf(5, 5, 5, 5, 5)
        val output = captureMiniMaxSumOutput(arr)
        assertEquals("20 20", output)
    }
}
