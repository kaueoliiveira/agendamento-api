package com.agendamento.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public class AgendamentoProfissionalRequestDTO {
    @NotNull(message = "O id do serviço é obrigatório!")
    private Integer servicoId;
    @NotNull(message = "A data e hora de início são obrigatórias!")
    private LocalDateTime dataHoraInicio;
    @NotBlank(message = "O nome é obrigatório!")
    private String nomeAvulso;
    @Size(min = 10, max = 15, message = "O telefone deve ter entre 10 e 15 dígitos!")
    private String telefoneAvulso;
    private boolean encaixe;

//Getters e Setters


    public Integer getServicoId() {
        return servicoId;
    }

    public void setServicoId(Integer servicoId) {
        this.servicoId = servicoId;
    }

    public String getNomeAvulso() {
        return nomeAvulso;
    }

    public void setNomeAvulso(String nomeAvulso) {
        this.nomeAvulso = nomeAvulso;
    }

    public String getTelefoneAvulso() {
        return telefoneAvulso;
    }

    public void setTelefoneAvulso(String telefoneAvulso) {
        this.telefoneAvulso = telefoneAvulso;
    }

    public boolean isEncaixe() {
        return encaixe;
    }

    public void setEncaixe(boolean encaixe) {
        this.encaixe = encaixe;
    }

    public LocalDateTime getDataHoraInicio() {
        return dataHoraInicio;
    }

    public void setDataHoraInicio(LocalDateTime dataHoraInicio) {
        this.dataHoraInicio = dataHoraInicio;
    }

//Construtores


    public AgendamentoProfissionalRequestDTO() {
    }
}
