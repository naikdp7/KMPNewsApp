import database.room.dto.NewsDAO
import database.room.dto.RoomDb
import io.ktor.client.HttpClient
import network.ApiService
import network.HttpClientProvider
import org.koin.dsl.module
import repository.NewsRepository
import repository.NewsRepositoryImpl
import repository.UserRepository
import repository.UserRepositoryImpl

val dataModule = module {
    single<RoomDb>{CreateDatabase(get()).getDatabase()}
    single<NewsDAO> { get<RoomDb>().newsDAO() }
    single<HttpClient> { HttpClientProvider.create() }
    single<ApiService> { ApiService(get()) } // get() will resolve ApiService
    single<UserRepository> { UserRepositoryImpl() } // get() will resolve UserRepository
    single<NewsRepository> { NewsRepositoryImpl(get(), get()) } // get() will resolve UserRepository
}