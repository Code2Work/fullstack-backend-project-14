package com.code2work.blogapi.service;

import com.code2work.blogapi.dto.RegisterRequest;
import com.code2work.blogapi.entity.User;
import com.code2work.blogapi.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/** Kayıt iş mantığı — şifreyi BCrypt ile hash'leyip kaydeder. */
@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User register(RegisterRequest request) {
        // TODO 1: Kullanıcı adı zaten varsa IllegalArgumentException fırlat.
        // TODO 2: Şifreyi passwordEncoder.encode(...) ile hash'le (düz metin SAKLAMA).
        // TODO 3: new User(username, hash, role) → userRepository.save(...) → döndür.
        return null; // TODO
    }
}
