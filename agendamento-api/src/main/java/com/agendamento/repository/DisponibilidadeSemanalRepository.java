package com.agendamento.repository;

import com.agendamento.entity.DisponibilidadeSemanal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DisponibilidadeSemanalRepository extends JpaRepository<DisponibilidadeSemanal,Integer> {
    List<DisponibilidadeSemanal> findByProfissionalId(Integer profissionalId);

    List<DisponibilidadeSemanal> id(Integer id);
}
