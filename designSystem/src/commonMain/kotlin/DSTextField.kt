import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.material.TextFieldDefaults
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import kmpnewsapp.designsystem.generated.resources.Res
import kmpnewsapp.designsystem.generated.resources.search
import kmpnewsapp.designsystem.generated.resources.news_node
import org.jetbrains.compose.resources.painterResource

@Composable
fun DSTextField(
    placeHolder: String,
    searchQuery: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        colors = TextFieldDefaults.outlinedTextFieldColors(
            focusedBorderColor = primaryMedium(),
            unfocusedBorderColor = tertiaryLighter(),
            cursorColor = tertiaryLight(),
        ),
        value = searchQuery,
        onValueChange = onValueChange,
        shape = RoundedCornerShape(16),
        placeholder = {
            Text(
                text = placeHolder
            )
        },
        leadingIcon = {
            Image(
                painter = painterResource(Res.drawable.search),
                contentDescription = "App Logo",
                modifier = Modifier.height(20.dp).width(20.dp),
            )
        },
        singleLine = true,
        keyboardActions = KeyboardActions(
            onSearch = {

            }
        ),
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Text,
            imeAction = ImeAction.Search
        ),
        trailingIcon = {
            AnimatedVisibility(
                visible = searchQuery.isNotBlank()
            ) {
                IconButton(
                    onClick = {
                        onValueChange("")
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close",
                    )
                }
            }
        },
        modifier = modifier
            .background(
                shape = RoundedCornerShape(16),
                color = tertiaryLighter()
            )
            .minimumInteractiveComponentSize()
    )
}