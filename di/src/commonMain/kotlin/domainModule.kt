import com.kmp.newsapp.domain.usecase.GetListUseCase
import org.koin.dsl.module
import usecase.news.GetNewsUseCase
import usecase.news.GetRecommendedNewsUseCase
import usecase.news.ListenBookmarkUpdateUseCase
import usecase.news.GetUpdatedNewsUseCase
import usecase.news.UpdateBookmarkUseCase

val useCaseModule = module {
    factory { GetListUseCase(get()) } // get() will resolve UserRepository
    factory { GetNewsUseCase(get()) } // get() will resolve UserRepository
    factory { UpdateBookmarkUseCase(get()) } // get() will resolve UserRepository
    factory { ListenBookmarkUpdateUseCase(get()) } // get() will resolve UserRepository
    factory { GetRecommendedNewsUseCase(get()) } // get() will resolve UserRepository
    factory { GetUpdatedNewsUseCase(get()) } // get() will resolve UserRepository
}