package usecase.news

import model.NewsModel
import repository.NewsRepository
import usecase.base.BaseUseCase
import usecase.base.BaseUseCaseParam

open class GetUpdatedNewsUseCase(private val newsRepository: NewsRepository) :
    BaseUseCase<GetUpdatedNewsUseCaseParam, List<NewsModel>>() {
    override suspend fun execute(param: GetUpdatedNewsUseCaseParam): List<NewsModel> {
        return newsRepository.getUpdatedNews(param.category)
    }
}

class GetUpdatedNewsUseCaseParam(val category:String) : BaseUseCaseParam(reloading = true) {
    override fun verify(): Boolean {
        return true
    }
}