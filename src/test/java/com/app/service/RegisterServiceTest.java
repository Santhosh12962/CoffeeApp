package com.app.service;

import com.app.entity.Register;
import com.app.repository.RegisterRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class RegisterServiceTest {

    @Mock
    private RegisterRepository registerRepository;

    @InjectMocks
    private RegisterService registerService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAddRegister_NewUser() {
        Register newUser = new Register();
        newUser.setUserId(1);
        newUser.setUserName("santhosh");
        newUser.setPassword("Password@1234");
        newUser.setEmail("santhosh@example.com");

        when(registerRepository.findByUserName("santhosh")).thenReturn(null);
        when(registerRepository.save(any(Register.class))).thenReturn(newUser);

        String result = registerService.addRegister(newUser);
        assertEquals("ok", result);
        verify(registerRepository, times(1)).save(any(Register.class));
    }

    
    @Test
    void testAddRegister_NullUserName() {
        Register newUser = new Register();
        newUser.setUserId(3);
        newUser.setUserName(null);
        newUser.setPassword("pass");
        newUser.setEmail("nulluser@example.com");

        when(registerRepository.findByUserName(null)).thenReturn(null);
        when(registerRepository.save(any(Register.class))).thenReturn(newUser);

        String result = registerService.addRegister(newUser);
        assertEquals("ok", result);
    }
}

