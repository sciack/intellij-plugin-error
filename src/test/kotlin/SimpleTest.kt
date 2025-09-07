import com.intellij.icons.AllIcons
import com.intellij.testFramework.fixtures.BasePlatformTestCase
import com.intellij.ui.components.JBLabel
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class SimpleTest: BasePlatformTestCase() {

    @BeforeEach
    fun before() {
        super.setUp()
    }

    @Test
    fun simpleTest() {
        val icon = AllIcons.Actions.Copy
        val label = JBLabel("Label")
        label.icon = icon
    }


}