package com.agendamento.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class AgendamentoClienteRequestDTO {

    @NotNull(message = "O id do profissional é obrigatório!")
    private Integer profissionalId;
    @NotNull(message = "O id do serviço é obrigatório!")
    private Integer servicoId;
    @NotNull(message = "A data e hora de início são obrigatórias!")
    @Future(message = "A data deve ser futura!")
    private LocalDateTime dataHoraInicio;

//Getters e Setters


    public Integer getProfissionalId() {
        return profissionalId;
    }

    public void setProfissionalId(Integer profissionalId) {
        this.profissionalId = profissionalId;
    }

    public Integer getServicoId() {
        return servicoId;
    }

    public void setServicoId(Integer servicoId) {
        this.servicoId = servicoId;
    }

    public LocalDateTime getDataHoraInicio() {
        return dataHoraInicio;
    }

    public void setDataHoraInicio(LocalDateTime dataHoraInicio) {
        this.dataHoraInicio = dataHoraInicio;
    }

//Construtores


    public AgendamentoClienteRequestDTO() {
    }

    public AgendamentoClienteRequestDTO(Integer profissionalId, Integer servicoId, LocalDateTime dataHoraInicio) {
        this.profissionalId = profissionalId;
        this.servicoId = servicoId;
        this.dataHoraInicio = dataHoraInicio;
    }
}
