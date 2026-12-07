package com.agendamento.controller;

import com.agendamento.dto.LoginRequestDTO;
import com.agendamento.entity.Cliente;
import com.agendamento.repository.ClienteRepository;
import com.agendamento.security.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final ClienteRepository clienteRepository;
    private final PasswordEncoder passwordEncoder;
    public AuthController(AuthenticationManager authenticationManager, JwtService jwtService,ClienteRepository clienteRepository,PasswordEncoder passwordEncoder){
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.clienteRepository = clienteRepository;
        this.passwordEncoder = passwordEncoder;
    }
    @PostMapping("/login")
    public ResponseEntity<String> login (@RequestBody LoginRequestDTO dados){
        //cria um objeto com os dados que o usuario mandou
        var autenticacao = new UsernamePasswordAuthenticationToken(dados.getEmail(),dados.getSenha());
        //verifica se o email e senha esta certo. (se errado lança um exception e se certo continua)
        authenticationManager.authenticate(autenticacao);
        //gera o token se estiver certo.
        String token = jwtService.gerarToken(dados.getEmail(), "PROFISSIONAL");
        //retorna o token para quem fez o login
        return ResponseEntity.ok(token);
    }
    @PostMapping("/cliente/login")
    public ResponseEntity<String> loginCliente(@RequestBody LoginRequestDTO dados){
        String email = dados.getEmail();
        Optional<Cliente> cliente = clienteRepository.findByEmail(email);
        if(cliente.isEmpty()){
            return ResponseEntity.status(401).build();
        }
        String senhaDigitada = dados.getSenha();
        String hashSalvo = cliente.get().getSenha();
        if (!passwordEncoder.matches(senhaDigitada,hashSalvo)){
            return ResponseEntity.status(401).build();
        }
        String token = jwtService.gerarToken(dados.getEmail(),"CLIENTE");
        return ResponseEntity.ok(token);
    }
}

