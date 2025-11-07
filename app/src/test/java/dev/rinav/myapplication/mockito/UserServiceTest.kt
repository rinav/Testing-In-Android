package dev.rinav.myapplication.mockito

import org.junit.Assert
import org.junit.Before
import org.junit.Test
import org.mockito.ArgumentMatchers.anyString
import org.mockito.Mock
import org.mockito.Mockito
import org.mockito.MockitoAnnotations

class UserServiceTest {

    @Mock
    lateinit var userRepository: UserRepository

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
    }

    @Test
    fun test_when_password_invalid_expected_correct_login_status() {
        Mockito.`when`(
            userRepository.loginUser(email = anyString(), password = anyString())
        ).thenReturn(LOGIN_STATUS.INVALID_PASSWORD)
        
        val userService = UserService(userRepository = userRepository)
        val status = userService.loginUser(email = "any@email.com", password = "password")

        Assert.assertEquals("Password is invalid", status)
    }

    @Test
    fun test_when_user_invalid_expected_correct_login_status() {

        Mockito.`when`(
            userRepository.loginUser(email = anyString(), password = anyString())
        ).thenReturn(LOGIN_STATUS.INVALID_USER)

        val userService = UserService(userRepository = userRepository)
        val status = userService.loginUser(email = "any@email.com", password = "password")

        Assert.assertEquals("User does not exist", status)
    }

}