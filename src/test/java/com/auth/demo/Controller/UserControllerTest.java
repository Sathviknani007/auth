
package com.auth.demo.Controller;

import com.auth.demo.Services.AuthService;
import com.auth.demo.dto.SignInRequest;

import org.testng.annotations.Test;
import org.junit.jupiter.api.BeforeEach;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserControllerTest {

    private AuthService authService;
    private UserController userController;

    @BeforeEach
    void setUp() {
        authService = mock(AuthService.class);
        userController = new UserController(authService);
    }

    // SIGNIN TEST CASES

    @Test
    void signin_ShouldReturnCreated_WhenRegistrationSuccessful() {

        SignInRequest request = new SignInRequest();

        when(authService.register(request)).thenReturn(true);

        ResponseEntity<String> response =
                userController.signin(request);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("User registered successfully", response.getBody());

        verify(authService, times(1)).register(request);
    }

    @Test
    void signin_ShouldReturnConflict_WhenUsernameAlreadyExists() {

        SignInRequest request = new SignInRequest();

        when(authService.register(request)).thenReturn(false);

        ResponseEntity<String> response =
                userController.signin(request);

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertEquals("Username already exists", response.getBody());

        verify(authService, times(1)).register(request);
    }


    // LOGIN TEST CASES

    @Test
    void login_ShouldReturnOk_WhenCredentialsAreValid() {

        SignInRequest request = new SignInRequest();

        when(authService.login(request)).thenReturn(true);

        ResponseEntity<String> response =
                userController.login(request);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Login successful", response.getBody());

        verify(authService, times(1)).login(request);
    }

    @Test
    void login_ShouldReturnUnauthorized_WhenCredentialsAreInvalid() {

        SignInRequest request = new SignInRequest();

        when(authService.login(request)).thenReturn(false);

        ResponseEntity<String> response =
                userController.login(request);

        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
        assertEquals("Invalid username or password", response.getBody());

        verify(authService, times(1)).login(request);
    }
}
