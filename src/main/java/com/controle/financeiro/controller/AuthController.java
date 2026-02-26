package com.controle.financeiro.controller;


//Criamos endpoint POST /auth/register
//Recebe JSON com email e senha
//Chama o UserService

import com.controle.financeiro.dto.LoginDTO;
import com.controle.financeiro.dto.RegisterDTO;
import com.controle.financeiro.dto.TokenDTO;
import com.controle.financeiro.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService service;

    public AuthController(UserService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody RegisterDTO dto) {
        service.register(dto);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/login")
    public ResponseEntity<TokenDTO> login(@RequestBody LoginDTO dto) {
        String token = service.login(dto);
        return ResponseEntity.ok(new TokenDTO(token));
    }
}
