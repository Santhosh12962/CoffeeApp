package com.app.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import com.app.entity.Register;
import com.app.repository.RegisterRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class LoginServiceTest {

    @Mock
    private RegisterRepository registerRepository;

    @InjectMocks
    private LoginService loginService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testValidateLogin_Success() {
        Register user = new Register();
        user.setUserName("john");
        user.setPassword("secret");

        when(registerRepository.findByUserName("john")).thenReturn(user);

        String result = loginService.validateLogin("john", "secret");
        assertEquals("ok", result);
    }

    @Test
    void testValidateLogin_IncorrectPassword() {
        Register user = new Register();
        user.setUserName("john");
        user.setPassword("secret");

        when(registerRepository.findByUserName("john")).thenReturn(user);

        String result = loginService.validateLogin("john", "wrongpass");
        assertEquals("Incorrect password", result);
    }

    @Test
    void testValidateLogin_UserNotFound() {
        when(registerRepository.findByUserName("unknown")).thenReturn(null);

        String result = loginService.validateLogin("unknown", "any");
        assertEquals("Not Found", result);
    }

    @Test
    void testValidateLogin_CaseSensitivePassword() {
        Register user = new Register();
        user.setUserName("john");
        user.setPassword("Secret123"); 

        when(registerRepository.findByUserName("john")).thenReturn(user);

        String result = loginService.validateLogin("john", "secret123");
        assertEquals("Incorrect password", result);
    }

    @Test
    void testValidateLogin_EmptyPasswordProvided() {
        Register user = new Register();
        user.setUserName("john");
        user.setPassword("secret");

        when(registerRepository.findByUserName("john")).thenReturn(user);

        String result = loginService.validateLogin("john", "");
        assertEquals("Incorrect password", result);
    }

    @Test
    void testValidateLogin_EmptyUsernameProvided() {
        when(registerRepository.findByUserName("")).thenReturn(null);

        String result = loginService.validateLogin("", "secret");
        assertEquals("Not Found", result);
    }

   

    @Test
    void testValidateLogin_NullUserReturned() {
        when(registerRepository.findByUserName("john")).thenReturn(null);

        String result = loginService.validateLogin("john", "secret");
        assertEquals("Not Found", result);
    }

    @Test
    void testValidateLogin_ValidUserWithSpecialCharsPassword() {
        Register user = new Register();
        user.setUserName("alice");
        user.setPassword("p@ssw0rd!");

        when(registerRepository.findByUserName("alice")).thenReturn(user);

        String result = loginService.validateLogin("alice", "p@ssw0rd!");
        assertEquals("ok", result);
    }
}
