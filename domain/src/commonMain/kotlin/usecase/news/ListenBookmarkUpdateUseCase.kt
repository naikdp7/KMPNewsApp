package usecase.news

import kotlinx.coroutines.flow.Flow
import model.NewsModel
import repository.NewsRepository
import usecase.base.BaseListenUseCase
import usecase.base.BaseUseCase
import usecase.base.BaseUseCaseParam

open class ListenBookmarkUpdateUseCase(private val newsRepository: NewsRepository) :
    BaseListenUseCase<ListenBookmarkUpdateUseCaseParam, Flow<List<NewsModel>>>() {
    override fun execute(param: ListenBookmarkUpdateUseCaseParam): Flow<List<NewsModel>> {
        return newsRepository.getAllBookMarks()
    }

}

class ListenBookmarkUpdateUseCaseParam() : BaseUseCaseParam() {
    override fun verify(): Boolean {
        return true
    }
}