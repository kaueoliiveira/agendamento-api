package com.agendamento.service;

import com.agendamento.dto.AgendamentoClienteRequestDTO;
import com.agendamento.dto.AgendamentoProfissionalRequestDTO;
import com.agendamento.dto.AgendamentoResponseDTO;
import com.agendamento.dto.ProfissionalResponseDTO;
import com.agendamento.entity.*;
import com.agendamento.exception.*;
import com.agendamento.repository.AgendamentoRepository;
import com.agendamento.repository.ClienteRepository;
import com.agendamento.repository.ProfissionalRepository;
import com.agendamento.repository.ServicoRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class AgendamentoService {
    final AgendamentoRepository agendamentoRepository;
    final ProfissionalRepository profissionalRepository;
    final ServicoRepository servicoRepository;
    final ClienteRepository clienteRepository;

    public AgendamentoService(AgendamentoRepository agendamentoRepository, ProfissionalRepository profissionalRepository, ServicoRepository servicoRepository, ClienteRepository clienteRepository) {
        this.agendamentoRepository = agendamentoRepository;
        this.profissionalRepository = profissionalRepository;
        this.servicoRepository = servicoRepository;
        this.clienteRepository = clienteRepository;
    }
    public AgendamentoResponseDTO salvarPeloCliente(AgendamentoClienteRequestDTO dados,Integer clienteId){
        Optional<Profissional> optProfissional = profissionalRepository.findById(dados.getProfissionalId());
        if(optProfissional.isEmpty()){
            throw new ProfissionalNaoEncontradoException("Profissional não encontrado!");
        }
        Optional<Servico> optServico = servicoRepository.findById(dados.getServicoId());
        if(optServico.isEmpty()){
            throw new ServicoNaoEncontradoException("Serviço não encontrado!");
        }
        if(!optServico.get().getProfissional().getId().equals(dados.getProfissionalId())){
            throw new ServicoNaoEncontradoException("Serviço não encontrado!");
        }
        Profissional profissional = optProfissional.get();
        if(profissional.getDuracaoAtendimento() == null){
            throw new HorarioInvalidoException("Este profissional ainda não configurou a duração do atendimento.");
        }
        LocalDateTime fim = dados.getDataHoraInicio().plusMinutes(profissional.getDuracaoAtendimento());
        boolean conflito = agendamentoRepository.existsByProfissionalIdAndStatusNotAndDataHoraInicioLessThanAndDataHoraFimGreaterThan(profissional.getId(),
                StatusAgendamento.CANCELADO,fim,dados.getDataHoraInicio());
        if (conflito){
            throw new ConflitoHorarioException("Já existe um agendamento neste horário.");
        }
        Optional<Cliente> optCliente = clienteRepository.findById(clienteId);
        if(optCliente.isEmpty()){
            throw new ClienteNaoEncontradoException("Cliente não encontrado!");
        }
        Agendamento agendamento = new Agendamento();
        agendamento.setProfissional(profissional);
        agendamento.setCliente(optCliente.get());
        agendamento.setServico(optServico.get());
        agendamento.setDataHoraFim(fim);
        agendamento.setDataHoraInicio(dados.getDataHoraInicio());
        agendamento.setPreco(optServico.get().getPreco());
        agendamento.setEncaixe(false);
        agendamento.setStatus(StatusAgendamento.AGENDADO);
        Agendamento salvo = agendamentoRepository.save(agendamento);
        return new AgendamentoResponseDTO(salvo);
    }
    public AgendamentoResponseDTO salvarPeloProfissional(AgendamentoProfissionalRequestDTO dados,Integer profissionalId){
        Optional<Profissional> optProfissional = profissionalRepository.findById(profissionalId);
        if(optProfissional.isEmpty()){
            throw new ProfissionalNaoEncontradoException("Profissional não encontrado!");
        }
        Profissional profissional = optProfissional.get();
        Optional<Servico> optServico = servicoRepository.findById(dados.getServicoId());
        if(profissional.getDuracaoAtendimento() == null){
            throw new HorarioInvalidoException("Este profissional ainda não configurou a duração do atendimento.");
        }
        if(optServico.isEmpty()){
            throw new ServicoNaoEncontradoException("Serviço não encontrado!");
        }
        if(!optServico.get().getProfissional().getId().equals(profissional.getId())){
            throw new ServicoNaoEncontradoException("Serviço não encontrado!");
        }
        LocalDateTime fim = dados.getDataHoraInicio().plusMinutes(profissional.getDuracaoAtendimento());
        boolean conflito = agendamentoRepository.existsByProfissionalIdAndStatusNotAndDataHoraInicioLessThanAndDataHoraFimGreaterThan(profissional.getId(),
                StatusAgendamento.CANCELADO,fim,dados.getDataHoraInicio());
        if(conflito && !dados.isEncaixe()){
            throw new ConflitoHorarioException("Já existe um agendamento neste horário.");
        }
        Agendamento agendamento = new Agendamento();
        agendamento.setEncaixe(dados.isEncaixe());
        agendamento.setPreco(optServico.get().getPreco());
        agendamento.setDataHoraInicio(dados.getDataHoraInicio());
        agendamento.setDataHoraFim(fim);
        agendamento.setProfissional(profissional);
        agendamento.setNomeAvulso(dados.getNomeAvulso());
        agendamento.setTelefoneAvulso(dados.getTelefoneAvulso());
        agendamento.setStatus(StatusAgendamento.CONFIRMADO);
        agendamento.setServico(optServico.get());
        Agendamento salvo = agendamentoRepository.save(agendamento);
        return new AgendamentoResponseDTO(salvo);

    }
}
