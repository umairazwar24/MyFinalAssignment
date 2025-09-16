package com.example.myfinalassignment

import com.example.myfinalassignment.model.LoginResponse
import com.example.myfinalassignment.network.ApiService
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.mockito.Mockito
import retrofit2.Call
import retrofit2.Response

class LoginViewModelTest {

    private val mockApiService = Mockito.mock(ApiService::class.java)

    @Test
    fun `test successful login returns keypass`() = runBlocking {
        // Arrange
        val username = "Umair"
        val password = "4665267"
        val expectedKeypass = "fitness"

        val fakeResponse = Response.success(LoginResponse(keypass = expectedKeypass))

        // Create a mocked Call<LoginResponse>
        val mockCall = Mockito.mock(Call::class.java) as Call<LoginResponse>
        Mockito.`when`(mockCall.execute()).thenReturn(fakeResponse)

        // Make ApiService return our mock Call
        Mockito.`when`(mockApiService.login(username, password)).thenReturn(mockCall)

        // Act
        val result = mockApiService.login(username, password).execute().body()

        // Assert
        assertNotNull(result)
        assertEquals(expectedKeypass, result?.keypass)
    }
}
