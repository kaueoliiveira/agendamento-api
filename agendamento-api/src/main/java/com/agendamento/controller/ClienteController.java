package com.agendamento.controller;

import com.agendamento.dto.ClienteAtualizacaoDTO;
import com.agendamento.dto.ClienteRequestDTO;
import com.agendamento.dto.ClienteResponseDTO;
import com.agendamento.dto.TrocaSenhaDTO;
import com.agendamento.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    public ClienteResponseDTO salvar(@Valid @RequestBody ClienteRequestDTO dados){
        return clienteService.salvar(dados);
    }

    @GetMapping("/me")
    public ResponseEntity<ClienteResponseDTO> buscarPorEmail(){
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<ClienteResponseDTO> cliente = clienteService.buscarPorEmail(email);
        if (cliente.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(cliente.get());
    }

    @DeleteMapping("/me")
    public ResponseEntity<Void> excluir(){
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<ClienteResponseDTO> cliente = clienteService.buscarPorEmail(email);
        if (cliente.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        Integer id = cliente.get().getId();
        Boolean excluir = clienteService.excluir(id);
        if(excluir){return ResponseEntity.ok().build();}
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/me")
    public ResponseEntity<ClienteResponseDTO> atualizar(@Valid @RequestBody ClienteAtualizacaoDTO dados){
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<ClienteResponseDTO> cliente = clienteService.buscarPorEmail(email);
        if(cliente.isEmpty()){return ResponseEntity.notFound().build();}
        return clienteService.atualizar(dados,cliente.get().getId()).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
    @PutMapping("/me/senha")
    public ResponseEntity<String> trocarSenha(@Valid @RequestBody TrocaSenhaDTO senhas){
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<ClienteResponseDTO> cliente = clienteService.buscarPorEmail(email);
        if(cliente.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        boolean attSenha = clienteService.trocarSenha(senhas,cliente.get().getId());
        if (!attSenha){
            return ResponseEntity.badRequest().body("Senha atual incorreta!");
        }
        return ResponseEntity.ok().build();
    }
}
