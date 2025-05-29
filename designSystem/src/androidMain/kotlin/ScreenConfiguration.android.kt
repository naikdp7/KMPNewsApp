import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

actual class ScreenConfiguration actual constructor() {
    actual val screenWidthDp: Int
        @Composable get() = LocalConfiguration.current.screenWidthDp

    actual val screenHeightDp: Int
        @Composable get() = LocalConfiguration.current.screenHeightDp
    actual val bottomPaddingDp: Dp
        get() = 20.dp
}