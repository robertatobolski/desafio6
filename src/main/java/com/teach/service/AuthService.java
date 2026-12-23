package com.teach.service;

import com.teach.dto.req.RegisterReqDTO;
import com.teach.model.User;
import com.teach.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void register(RegisterReqDTO data) {
        if (userRepository.findByUsername(data.username()).isPresent()) {
            throw new IllegalArgumentException("Username already exists");
        }

        String encryptedPassword = passwordEncoder.encode(data.password());

        User user = new User(
                null,
                encryptedPassword,
                data.username()
        );

        userRepository.save(user);
    }
}