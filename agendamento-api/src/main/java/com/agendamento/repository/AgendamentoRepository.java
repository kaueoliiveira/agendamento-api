package com.agendamento.repository;

import com.agendamento.entity.Agendamento;
import com.agendamento.entity.StatusAgendamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface AgendamentoRepository extends JpaRepository<Agendamento,Integer> {
    boolean existsByProfissionalIdAndStatusNotAndDataHoraInicioLessThanAndDataHoraFimGreaterThan(
            Integer profissionalId,
            StatusAgendamento status,
            LocalDateTime fim,
            LocalDateTime inicio);
}
