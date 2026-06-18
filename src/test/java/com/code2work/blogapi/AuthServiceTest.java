package com.code2work.blogapi;

import com.code2work.blogapi.dto.RegisterRequest;
import com.code2work.blogapi.entity.Role;
import com.code2work.blogapi.entity.User;
import com.code2work.blogapi.repository.UserRepository;
import com.code2work.blogapi.service.AuthService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("AuthService (Mockito) testleri")
class AuthServiceTest {

    @Mock private UserRepository userRepository;
    @Mock private PasswordEncoder passwordEncoder;
    @InjectMocks private AuthService authService;

    private RegisterRequest req(String u, String p, Role r) {
        RegisterRequest rq = new RegisterRequest();
        rq.setUsername(u); rq.setPassword(p); rq.setRole(r);
        return rq;
    }

    @Test
    @DisplayName("register: şifre hash'lenir")
    void register_encodesPassword() {
        when(userRepository.existsByUsername("ali")).thenReturn(false);
        when(passwordEncoder.encode("secret")).thenReturn("HASHED");
        when(userRepository.save(any(User.class))).thenAnswer(i -> i.getArgument(0));
        User u = authService.register(req("ali", "secret", Role.MEMBER));
        assertEquals("HASHED", u.getPassword());
        verify(passwordEncoder).encode("secret");
    }

    @Test
    @DisplayName("register: şifre düz metin saklanmaz")
    void register_passwordNotPlaintext() {
        when(userRepository.existsByUsername("veli")).thenReturn(false);
        when(passwordEncoder.encode("123456")).thenReturn("$2a$hash");
        when(userRepository.save(any(User.class))).thenAnswer(i -> i.getArgument(0));
        User u = authService.register(req("veli", "123456", Role.MEMBER));
        assertNotEquals("123456", u.getPassword());
    }

    @Test
    @DisplayName("register: rolü doğru atar")
    void register_setsRole() {
        when(userRepository.existsByUsername("admin")).thenReturn(false);
        when(passwordEncoder.encode(any())).thenReturn("x");
        when(userRepository.save(any(User.class))).thenAnswer(i -> i.getArgument(0));
        User u = authService.register(req("admin", "pw", Role.ADMIN));
        assertEquals(Role.ADMIN, u.getRole());
    }

    @Test
    @DisplayName("register: dup kullanıcı adı hata, kaydetmez")
    void register_duplicate_throws() {
        when(userRepository.existsByUsername("dup")).thenReturn(true);
        assertThrows(IllegalArgumentException.class, () -> authService.register(req("dup", "pw", Role.MEMBER)));
        verify(userRepository, never()).save(any());
    }
}
