import androidx.compose.ui.unit.Dp

expect class ScreenConfiguration() {
    val screenWidthDp: Int
    val screenHeightDp: Int
    val bottomPaddingDp:Dp
}