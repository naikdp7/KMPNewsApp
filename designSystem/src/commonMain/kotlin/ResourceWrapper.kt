import kmpnewsapp.designsystem.generated.resources.Res
import kmpnewsapp.designsystem.generated.resources.back_icon
import kmpnewsapp.designsystem.generated.resources.bookmark
import kmpnewsapp.designsystem.generated.resources.bookmark_filled
import kmpnewsapp.designsystem.generated.resources.bookmarks
import kmpnewsapp.designsystem.generated.resources.browse
import kmpnewsapp.designsystem.generated.resources.category
import kmpnewsapp.designsystem.generated.resources.discoverThingsOfThisWorld
import kmpnewsapp.designsystem.generated.resources.home
import kmpnewsapp.designsystem.generated.resources.logo_icon
import kmpnewsapp.designsystem.generated.resources.news_node
import kmpnewsapp.designsystem.generated.resources.profile
import kmpnewsapp.designsystem.generated.resources.recommendedForYou
import kmpnewsapp.designsystem.generated.resources.savedArticles
import kmpnewsapp.designsystem.generated.resources.search
import kmpnewsapp.designsystem.generated.resources.sf_pro_black
import kmpnewsapp.designsystem.generated.resources.sf_pro_bold
import kmpnewsapp.designsystem.generated.resources.sf_pro_heavy
import kmpnewsapp.designsystem.generated.resources.sf_pro_light
import kmpnewsapp.designsystem.generated.resources.sf_pro_medium
import kmpnewsapp.designsystem.generated.resources.sf_pro_regular
import kmpnewsapp.designsystem.generated.resources.sf_pro_semibold
import kmpnewsapp.designsystem.generated.resources.sf_pro_thin
import kmpnewsapp.designsystem.generated.resources.sf_pro_ultralight
import kmpnewsapp.designsystem.generated.resources.share_icon

object ResourceWrapper {
    object StringResource {
        val browse = Res.string.browse
        val newsNode = Res.string.news_node
        val discoverThingsOfThisWorld = Res.string.discoverThingsOfThisWorld
        val search = Res.string.search
        val bookmarks = Res.string.bookmarks
        val savedArticles=Res.string.savedArticles
        val recommendedForYou=Res.string.recommendedForYou
    }

    object DrawableResource {
        val search = Res.drawable.search
        val bookmark = Res.drawable.bookmark
        val bookmarkFilled = Res.drawable.bookmark_filled
        val home = Res.drawable.home
        val logoIcon = Res.drawable.logo_icon
        val profile = Res.drawable.profile
        val category = Res.drawable.category
        val backArrow = Res.drawable.back_icon
        val shareIcon = Res.drawable.share_icon
    }

    object FontResource {
        val black = Res.font.sf_pro_black
        val bold = Res.font.sf_pro_bold
        val heavy = Res.font.sf_pro_heavy
        val light = Res.font.sf_pro_light
        val medium = Res.font.sf_pro_medium
        val regular = Res.font.sf_pro_regular
        val semiBold = Res.font.sf_pro_semibold
        val thin = Res.font.sf_pro_thin
        val ultraLight = Res.font.sf_pro_ultralight
    }
}