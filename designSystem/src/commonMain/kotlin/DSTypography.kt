import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import kmpnewsapp.designsystem.generated.resources.Res
import kmpnewsapp.designsystem.generated.resources.sf_pro_bold
import kmpnewsapp.designsystem.generated.resources.sf_pro_medium
import kmpnewsapp.designsystem.generated.resources.sf_pro_regular
import kmpnewsapp.designsystem.generated.resources.sf_pro_semibold
import org.jetbrains.compose.resources.Font

/*
h1=24
h2=22.5
h3=20
h4=16
h5=14
h6=12
 */
//h1 =24
@Composable
fun h1Normal() = TextStyle(
    fontWeight = FontWeight.Normal,
    fontSize = 24.sp,
    fontFamily = FontFamily(Font(resource = Res.font.sf_pro_regular))
)

@Composable
fun h1SemiBold() = TextStyle(
    fontWeight = FontWeight.SemiBold,
    fontSize = 24.sp,
    fontFamily = FontFamily(Font(resource = Res.font.sf_pro_semibold))
)

@Composable
fun h1Medium() = TextStyle(
    fontWeight = FontWeight.Medium,
    fontSize = 24.sp,
    fontFamily = FontFamily(Font(resource = Res.font.sf_pro_medium))
)

@Composable
fun h1Bold() = TextStyle(
    fontWeight = FontWeight.Bold,
    fontSize = 24.sp,
    fontFamily = FontFamily(Font(resource = Res.font.sf_pro_bold))
)


//h2 =22.5
@Composable
fun h2Normal() = TextStyle(
    fontWeight = FontWeight.Normal,
    fontSize = 22.5.sp,
    fontFamily = FontFamily(Font(resource = Res.font.sf_pro_regular))
)
@Composable
fun h2SemiBold() = TextStyle(
    fontWeight = FontWeight.SemiBold,
    fontSize = 22.5.sp,
    fontFamily = FontFamily(Font(resource = Res.font.sf_pro_semibold))
)
@Composable
fun h2Medium() = TextStyle(
    fontWeight = FontWeight.Medium,
    fontSize = 22.5.sp,
    fontFamily = FontFamily(Font(resource = Res.font.sf_pro_medium))
)
@Composable
fun h2Bold() = TextStyle(
    fontWeight = FontWeight.Bold,
    fontSize = 22.5.sp,
    fontFamily = FontFamily(Font(resource = Res.font.sf_pro_bold))
)

//h3 =20
@Composable
fun h3Normal() = TextStyle(
    fontWeight = FontWeight.Normal,
    fontSize = 20.sp,
    fontFamily = FontFamily(Font(resource = Res.font.sf_pro_regular))
)
@Composable
fun h3SemiBold() = TextStyle(
    fontWeight = FontWeight.SemiBold,
    fontSize = 20.sp,
    fontFamily = FontFamily(Font(resource = Res.font.sf_pro_semibold))
)
@Composable
fun h3Medium() = TextStyle(
    fontWeight = FontWeight.Medium,
    fontSize = 20.sp,
    fontFamily = FontFamily(Font(resource = Res.font.sf_pro_medium))
)
@Composable
fun h3Bold() = TextStyle(
    fontWeight = FontWeight.Bold,
    fontSize = 20.sp,
    fontFamily = FontFamily(Font(resource = Res.font.sf_pro_bold))
)

//h4 =16
@Composable
fun h4Normal() = TextStyle(
    fontWeight = FontWeight.Normal,
    fontSize = 16.sp,
    fontFamily = FontFamily(Font(resource = Res.font.sf_pro_regular))
)
@Composable
fun h4SemiBold() = TextStyle(
    fontWeight = FontWeight.SemiBold,
    fontSize = 16.sp,
    fontFamily = FontFamily(Font(resource = Res.font.sf_pro_semibold))
)
@Composable
fun h4Medium() = TextStyle(
    fontWeight = FontWeight.Medium,
    fontSize = 16.sp,
    fontFamily = FontFamily(Font(resource = Res.font.sf_pro_medium))
)
@Composable
fun h4Bold() = TextStyle(
    fontWeight = FontWeight.Bold,
    fontSize = 16.sp,
    fontFamily = FontFamily(Font(resource = Res.font.sf_pro_bold))
)

//h5 =14
@Composable
fun h5Normal() = TextStyle(
    fontWeight = FontWeight.Normal,
    fontSize = 14.sp,
    fontFamily = FontFamily(Font(resource = Res.font.sf_pro_regular))
)
@Composable
fun h5SemiBold() = TextStyle(
    fontWeight = FontWeight.SemiBold,
    fontSize = 14.sp,
    fontFamily = FontFamily(Font(resource = Res.font.sf_pro_semibold))
)
@Composable
fun h5Medium() = TextStyle(
    fontWeight = FontWeight.Medium,
    fontSize = 14.sp,
    fontFamily = FontFamily(Font(resource = Res.font.sf_pro_medium))
)
@Composable
fun h5Bold() = TextStyle(
    fontWeight = FontWeight.Bold,
    fontSize = 14.sp,
    fontFamily = FontFamily(Font(resource = Res.font.sf_pro_bold))
)

//h6 =12
@Composable
fun h6Normal() = TextStyle(
    fontWeight = FontWeight.Normal,
    fontSize = 12.sp,
    fontFamily = FontFamily(Font(resource = Res.font.sf_pro_regular))
)
@Composable
fun h6SemiBold() = TextStyle(
    fontWeight = FontWeight.SemiBold,
    fontSize = 12.sp,
    fontFamily = FontFamily(Font(resource = Res.font.sf_pro_semibold))
)
@Composable
fun h6Medium() = TextStyle(
    fontWeight = FontWeight.Medium,
    fontSize = 12.sp,
    fontFamily = FontFamily(Font(resource = Res.font.sf_pro_medium))
)
@Composable
fun h6Bold() = TextStyle(
    fontWeight = FontWeight.Bold,
    fontSize = 12.sp,
    fontFamily = FontFamily(Font(resource = Res.font.sf_pro_bold))
)
