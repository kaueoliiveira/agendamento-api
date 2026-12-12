package com.agendamento.service;

import com.agendamento.dto.DisponibilidadeRequestDTO;
import com.agendamento.dto.DisponibilidadeResponseDTO;
import com.agendamento.entity.DisponibilidadeSemanal;
import com.agendamento.entity.Profissional;
import com.agendamento.exception.HorarioInvalidoException;
import com.agendamento.exception.ProfissionalNaoEncontradoException;
import com.agendamento.repository.DisponibilidadeSemanalRepository;
import com.agendamento.repository.ProfissionalRepository;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DisponibilidadeSemanalService {
    private final DisponibilidadeSemanalRepository disponibilidadeSemanalRepository;
    private final ProfissionalRepository profissionalRepository;

    public DisponibilidadeSemanalService(DisponibilidadeSemanalRepository disponibilidadeSemanalRepository,ProfissionalRepository profissionalRepository) {
        this.disponibilidadeSemanalRepository = disponibilidadeSemanalRepository;
        this.profissionalRepository = profissionalRepository;
    }

    public DisponibilidadeResponseDTO salvar(DisponibilidadeRequestDTO dados, Integer profissionalId){
        Optional<Profissional> profissional = profissionalRepository.findById(profissionalId);
        if(profissional.isEmpty()){
            throw new ProfissionalNaoEncontradoException("Profissional não encontrado");
        }
        Profissional profissionalExis = profissional.get();
        if(!dados.getHoraInicio().isBefore(dados.getHoraFim())){
            throw new HorarioInvalidoException("Horario Invalido");
        }
        List<DisponibilidadeSemanal> existentes = disponibilidadeSemanalRepository.findByProfissionalId(profissionalExis.getId());
        for (DisponibilidadeSemanal existente : existentes){
            DayOfWeek diaSemana = existente.getDiaSemana();
            LocalTime horaInicio = existente.getHoraInicio();
            LocalTime horaFim = existente.getHoraFim();
            if(diaSemana == dados.getDiaSemana()){
                if (dados.getHoraInicio().isBefore(existente.getHoraFim())
                        && dados.getHoraFim().isAfter(existente.getHoraInicio())) {
                    throw new HorarioInvalidoException("Este horário se sobrepõe a outro já cadastrado.");
                }
            }
        }
        DisponibilidadeSemanal nova = new DisponibilidadeSemanal();
        nova.setProfissional(profissionalExis);
        nova.setDiaSemana(dados.getDiaSemana());
        nova.setHoraInicio(dados.getHoraInicio());
        nova.setHoraFim(dados.getHoraFim());
        DisponibilidadeSemanal salva = disponibilidadeSemanalRepository.save(nova);
        return new DisponibilidadeResponseDTO(salva);
    }

    public List<DisponibilidadeResponseDTO> listar(Integer profissionalID){
        List<DisponibilidadeSemanal> disponibilidade = disponibilidadeSemanalRepository.findByProfissionalId(profissionalID);
        return disponibilidade.stream().map(d -> new DisponibilidadeResponseDTO(d)).collect(Collectors.toList());
    }
    public boolean excluir(Integer id,Integer profissionalId){
        Optional<DisponibilidadeSemanal> disponibilidade = disponibilidadeSemanalRepository.findById(id);
        if(disponibilidade.isEmpty()){return false;}
        if(!disponibilidade.get().getProfissional().getId().equals(profissionalId)){
            return false;
        }
        disponibilidadeSemanalRepository.deleteById(disponibilidade.get().getId());
        return true;

    }

}
