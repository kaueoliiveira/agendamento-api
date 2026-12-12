package com.agendamento.controller;

import com.agendamento.dto.DisponibilidadeRequestDTO;
import com.agendamento.dto.DisponibilidadeResponseDTO;
import com.agendamento.exception.ProfissionalNaoEncontradoException;
import com.agendamento.service.DisponibilidadeSemanalService;
import com.agendamento.service.ProfissionalService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/profissionais/me/disponibilidades")
public class DisponibilidadeSemanalController {
    private final DisponibilidadeSemanalService disponibilidadeSemanalService;
    private final ProfissionalService profissionalService;

    public DisponibilidadeSemanalController(DisponibilidadeSemanalService disponibilidadeSemanalService, ProfissionalService profissionalService) {
        this.disponibilidadeSemanalService = disponibilidadeSemanalService;
        this.profissionalService = profissionalService;
    }

    @PostMapping
    public ResponseEntity<DisponibilidadeResponseDTO> salvar(@Valid @RequestBody DisponibilidadeRequestDTO dados) {
        Integer profissionalId = getProfissionalAutenticado();
        DisponibilidadeResponseDTO resposta = disponibilidadeSemanalService.salvar(dados, profissionalId);
        return ResponseEntity.status(201).body(resposta);
    }

    @GetMapping
    public ResponseEntity<List<DisponibilidadeResponseDTO>> listar() {
        Integer profissionalId = getProfissionalAutenticado();
        List<DisponibilidadeResponseDTO> disponibilidades = disponibilidadeSemanalService.listar(profissionalId);
        return ResponseEntity.status(200).body(disponibilidades);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Integer id){
        Integer profissionalId = getProfissionalAutenticado();
        boolean excluir = disponibilidadeSemanalService.excluir(id, profissionalId);
        if (!excluir) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();

    }

    private Integer getProfissionalAutenticado() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return profissionalService.buscarPorEmail(email)
                .orElseThrow(() -> new ProfissionalNaoEncontradoException("Profissional não encontrado")).getId();
    }
}
