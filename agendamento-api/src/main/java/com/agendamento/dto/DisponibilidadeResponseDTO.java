package com.agendamento.dto;

import com.agendamento.entity.DisponibilidadeSemanal;

import java.time.DayOfWeek;
import java.time.LocalTime;

public class DisponibilidadeResponseDTO {
    private Integer id;
    private DayOfWeek diaSemana;
    private LocalTime horaInicio;
    private LocalTime horaFim;

//Getters e Setters


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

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

    public DisponibilidadeResponseDTO() {
    }
    public DisponibilidadeResponseDTO(DisponibilidadeSemanal disponibilidadeSemanal){
        this.id = disponibilidadeSemanal.getId();
        this.diaSemana = disponibilidadeSemanal.getDiaSemana();
        this.horaFim = disponibilidadeSemanal.getHoraFim();
        this.horaInicio = disponibilidadeSemanal.getHoraInicio();
    }
}
