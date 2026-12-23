package com.agendamento.controller;

import com.agendamento.dto.AgendamentoClienteRequestDTO;
import com.agendamento.dto.AgendamentoProfissionalRequestDTO;
import com.agendamento.dto.AgendamentoResponseDTO;
import com.agendamento.dto.ClienteResponseDTO;
import com.agendamento.entity.Agendamento;
import com.agendamento.entity.Cliente;
import com.agendamento.entity.Profissional;
import com.agendamento.exception.ClienteNaoEncontradoException;
import com.agendamento.exception.ProfissionalNaoEncontradoException;
import com.agendamento.service.AgendamentoService;
import com.agendamento.service.ClienteService;
import com.agendamento.service.ProfissionalService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
public class AgendamentoController {
    final ProfissionalService profissionalService;
    final AgendamentoService agendamentoService;
    private final ClienteService clienteService;

    public AgendamentoController(ProfissionalService profissionalService, AgendamentoService agendamentoService, ClienteService clienteService) {
        this.profissionalService = profissionalService;
        this.agendamentoService = agendamentoService;
        this.clienteService = clienteService;
    }

    @PostMapping("/clientes/me/agendamentos")
    public ResponseEntity<AgendamentoResponseDTO> marcarComoCliente(@Valid @RequestBody AgendamentoClienteRequestDTO dados){
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<ClienteResponseDTO> optCliente = clienteService.buscarPorEmail(email);
        if(optCliente.isEmpty()){
            throw new ClienteNaoEncontradoException("Cliente não encontrado!");
        }
        AgendamentoResponseDTO agendamento = agendamentoService.salvarPeloCliente(dados,optCliente.get().getId());
        return ResponseEntity.status(201).body(agendamento);
    }
    @PostMapping("/profissionais/me/agendamentos")
    public ResponseEntity<AgendamentoResponseDTO> marcarComoProfissional(@Valid @RequestBody AgendamentoProfissionalRequestDTO dados){
        Integer profissionalID  = getProfissionalAutenticado();
        AgendamentoResponseDTO agendamento = agendamentoService.salvarPeloProfissional(dados,profissionalID);
        return ResponseEntity.status(201).body(agendamento);
    }

    private Integer getProfissionalAutenticado() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return profissionalService.buscarPorEmail(email)
                .orElseThrow(() -> new ProfissionalNaoEncontradoException("Profissional não encontrado")).getId();
    }

}
