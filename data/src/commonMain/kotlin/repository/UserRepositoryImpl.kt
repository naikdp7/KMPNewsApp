package repository

class UserRepositoryImpl() : UserRepository() {
    override fun login(): String {
        return "Login Success"
    }
}