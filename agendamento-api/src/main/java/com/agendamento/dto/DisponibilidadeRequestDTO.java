package com.agendamento.dto;

import jakarta.validation.constraints.NotNull;

import java.time.DayOfWeek;
import java.time.LocalTime;

public class DisponibilidadeRequestDTO {
    @NotNull(message = "O dia da semana é obrigatório!")
    private DayOfWeek diaSemana;
    @NotNull(message = "O horario do inicio é obrigatório!")
    private LocalTime horaInicio;
    @NotNull(message = "O horario do final é obrigatório!")
    private LocalTime horaFim;

//Getters e Setters


    public DayOfWeek getDiaSemana() {
        return diaSemana;
    }

    public void setDiaSemana(DayOfWeek diaSemana) {
        this.diaSemana = diaSemana;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalTime getHoraFim() {
        return horaFim;
    }

    public void setHoraFim(LocalTime horaFim) {
        this.horaFim = horaFim;
    }
}
