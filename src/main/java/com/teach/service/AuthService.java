package com.teach.service;

import com.teach.dto.req.LoginReqDTO;
import com.teach.dto.req.RegisterReqDTO;
import com.teach.dto.res.LoginResDTO;
import com.teach.exception.UsernameAlreadyExistsException;
import com.teach.model.User;
import com.teach.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            TokenService tokenService
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    public void register(RegisterReqDTO data) {
        if (userRepository.findByUsername(data.username()).isPresent()) {
            throw new UsernameAlreadyExistsException();
        }

        String encryptedPassword = passwordEncoder.encode(data.password());

        User user = new User(
                null,
                encryptedPassword,
                data.username()
        );

        userRepository.save(user);
    }

    public LoginResDTO login(LoginReqDTO data) {
        var authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        data.username(),
                        data.password()
                )
        );

        User user = (User) authentication.getPrincipal();

        String token = tokenService.generateToken(user);

        return new LoginResDTO(token);
    }
}
