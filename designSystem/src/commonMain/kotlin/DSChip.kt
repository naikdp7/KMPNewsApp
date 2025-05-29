import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ChipDefaults
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.FilterChip
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun AppChip(viewModel: AppChipViewModel, onClick: () -> Unit) {
    val isSelected = viewModel.isSelected.collectAsState().value
    FilterChip(

        colors = ChipDefaults.filterChipColors(
            contentColor = isSelected.let {
                if (it) Color.White else tertiaryMedium()
            },
            backgroundColor = isSelected.let {
                if (it) primaryMedium() else tertiaryLighter()
            },
        ),
        shape = RoundedCornerShape(corner = CornerSize(16.dp)),
        onClick = {
            if (!isSelected) {
                viewModel.onSelected()
                onClick.invoke()
            }
        },
        selected = isSelected,
        content = {
            val style = isSelected.let {
                if (it) h6SemiBold() else h6Medium()
            }
            Text(viewModel.label, style = style)
        }
    )
}

class AppChipViewModel(isSelected: Boolean = false, val label: String,val value:String) {
    private val _isSelected = MutableStateFlow(isSelected)
    var isSelected: StateFlow<Boolean> = _isSelected.asStateFlow()

    fun onSelected() {
        _isSelected.value = !_isSelected.value
    }

    fun deselect() {
        _isSelected.value = false
    }
}