package usecase.news

import model.NewsModel
import repository.NewsRepository
import usecase.base.BaseUseCase
import usecase.base.BaseUseCaseParam

open class GetNewsUseCase(private val newsRepository: NewsRepository) : BaseUseCase<GetNewsUseCaseParam,List<NewsModel>>() {
    override suspend fun execute(param: GetNewsUseCaseParam): List<NewsModel> {
        return newsRepository.getNews(param.category)
    }

}

class GetNewsUseCaseParam(val category:String) : BaseUseCaseParam() {
    override fun verify(): Boolean {
        return true
    }
}