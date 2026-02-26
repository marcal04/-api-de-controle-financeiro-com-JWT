package com.controle.financeiro.service;

import com.controle.financeiro.dto.LoginDTO;
import com.controle.financeiro.dto.RegisterDTO;
import com.controle.financeiro.model.User;
import com.controle.financeiro.repository.UserRepository;
import com.controle.financeiro.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UserService(UserRepository repository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public void register(RegisterDTO dto) {

        if (repository.findByEmail(dto.email()).isPresent()) {
            throw new RuntimeException("Email já cadastrado");
        }

        String encryptedPassword = passwordEncoder.encode(dto.password());

        User user = new User();
        user.setEmail(dto.email());
        user.setPassword(encryptedPassword);

        repository.save(user);
    }

    public String login(LoginDTO dto) {

        User user = repository.findByEmail(dto.email())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (!passwordEncoder.matches(dto.password(), user.getPassword())) {
            throw new RuntimeException("Senha incorreta");
        }

        return jwtService.generateToken(user);
    }
}