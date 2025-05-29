// iOS-specific implementation using UIScreen
import platform.UIKit.UIScreen
import platform.CoreGraphics.CGRectGetWidth
import platform.CoreGraphics.CGRectGetHeight
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlinx.cinterop.ExperimentalForeignApi

actual class ScreenConfiguration actual constructor() {

    actual val screenWidthDp: Int
        get() = getScreenWidthDp()

    actual val screenHeightDp: Int
        get() = getScreenHeightDp()

    @OptIn(ExperimentalForeignApi::class)
    private fun getScreenWidthDp(): Int {
        val screenSize = UIScreen.mainScreen.bounds
        val width = CGRectGetWidth(screenSize)
        val scale = UIScreen.mainScreen.scale
        return (width).toInt()
    }

    @OptIn(ExperimentalForeignApi::class)
    private fun getScreenHeightDp(): Int {
        val screenSize = UIScreen.mainScreen.bounds
        val height = CGRectGetHeight(screenSize)
        val scale = UIScreen.mainScreen.scale
        return (height / scale).toInt()
    }

    actual val bottomPaddingDp: Dp
        get() = 0.dp
}
