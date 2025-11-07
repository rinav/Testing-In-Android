package dev.rinav.myapplication.mockito

class UserRepository {

    // some sample users
    private val users = listOf<User>(
        User(id = 1, name = "Ram", email = "ram@mail.com", password = "ram123"),
        User(id = 2, name = "Rahul", email = "rahul@mail.com", password = "rahul456"),
        User(id = 3, name = "Arun", email = "arun@mail.com", password = "arun789"),
    )

    fun loginUser(
        email: String,
        password: String
    ): LOGIN_STATUS {
        //fetch from some api
        val users = users.filter { user -> user.email == email }
        return if (users.size == 1) {
            if (users[0].password == password) {
                LOGIN_STATUS.SUCCESS
            } else {
                LOGIN_STATUS.INVALID_PASSWORD
            }
        } else {
            LOGIN_STATUS.INVALID_USER
        }
    }
}