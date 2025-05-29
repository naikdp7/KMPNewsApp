package usecase.news

import model.NewsModel
import repository.NewsRepository
import usecase.base.BaseUseCase
import usecase.base.BaseUseCaseParam

open class GetRecommendedNewsUseCase(private val newsRepository: NewsRepository) :
    BaseUseCase<GetRecommendedNewsUseCaseParam, List<NewsModel>>() {
    override suspend fun execute(param: GetRecommendedNewsUseCaseParam): List<NewsModel> {
        return newsRepository.getRecommendedNews(param.category)
    }

}

class GetRecommendedNewsUseCaseParam(val category: String) : BaseUseCaseParam() {
    override fun verify(): Boolean {
        return true
    }
}