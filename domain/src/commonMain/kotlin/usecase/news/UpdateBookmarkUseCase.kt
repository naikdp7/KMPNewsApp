package usecase.news

import model.NewsModel
import repository.NewsRepository
import usecase.base.BaseUseCase
import usecase.base.BaseUseCaseParam

open class UpdateBookmarkUseCase(private val newsRepository: NewsRepository) :
    BaseUseCase<UpdateBookmarkUseCaseParam, NewsModel>() {
    override suspend fun execute(param: UpdateBookmarkUseCaseParam): NewsModel {
        return newsRepository.updateBookMark(param.newsModel)
    }
}

class UpdateBookmarkUseCaseParam(val newsModel: NewsModel) : BaseUseCaseParam() {
    override fun verify(): Boolean {
        return true
    }
}