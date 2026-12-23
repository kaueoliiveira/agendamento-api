package com.agendamento.dto;

import com.agendamento.entity.Agendamento;
import com.agendamento.entity.StatusAgendamento;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AgendamentoResponseDTO {
    private Integer id;
    private String servicoNome;
    private String profissionalNome;
    private String nomeCliente;
    private LocalDateTime dataHoraInicio;
    private LocalDateTime dataHoraFim;
    private BigDecimal preco;
    private StatusAgendamento status;
    private boolean encaixe;

//Getters e Setters


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getServicoNome() {
        return servicoNome;
    }

    public void setServicoNome(String servicoNome) {
        this.servicoNome = servicoNome;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public String getProfissionalNome() {
        return profissionalNome;
    }

    public void setProfissionalNome(String profissionalNome) {
        this.profissionalNome = profissionalNome;
    }

    public LocalDateTime getDataHoraInicio() {
        return dataHoraInicio;
    }

    public void setDataHoraInicio(LocalDateTime dataHoraInicio) {
        this.dataHoraInicio = dataHoraInicio;
    }

    public LocalDateTime getDataHoraFim() {
        return dataHoraFim;
    }

    public void setDataHoraFim(LocalDateTime dataHoraFim) {
        this.dataHoraFim = dataHoraFim;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public StatusAgendamento getStatus() {
        return status;
    }

    public void setStatus(StatusAgendamento status) {
        this.status = status;
    }

    public boolean isEncaixe() {
        return encaixe;
    }

    public void setEncaixe(boolean encaixe) {
        this.encaixe = encaixe;
    }

//Construtores


    public AgendamentoResponseDTO() {
    }

    public AgendamentoResponseDTO(Agendamento agendamento){
        this.id = agendamento.getId();
        this.servicoNome = agendamento.getServico().getNome();
        this.profissionalNome = agendamento.getProfissional().getNome();
        this.nomeCliente = agendamento.getCliente() != null ? agendamento.getCliente().getNome() : agendamento.getNomeAvulso();
        this.dataHoraInicio = agendamento.getDataHoraInicio();
        this.dataHoraFim = agendamento.getDataHoraFim();
        this.preco = agendamento.getPreco();
        this.status = agendamento.getStatus();
        this.encaixe = agendamento.isEncaixe();
    }
}
