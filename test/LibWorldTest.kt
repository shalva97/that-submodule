import kotlin.test.Test
import kotlin.test.assertTrue

class LibWorldTest {
    @Test
    fun doTest() {
        assertTrue(getWorld().contains("Submodule some new text here"))
    }
}
