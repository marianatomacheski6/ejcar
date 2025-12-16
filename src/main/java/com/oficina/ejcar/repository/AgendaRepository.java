package com.oficina.ejcar.repository;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.oficina.ejcar.modelo.Agenda;

public interface AgendaRepository extends JpaRepository<Agenda, Long> {
       
    @Query ( value = "select * from agenda where data_entrada like ?", nativeQuery =   true )
    public Agenda findBydataEntrada(LocalDate dataEntrada);

    @Query ( value = "select * from agenda where data_entrada = ? and fk_veiculo = ?", nativeQuery =   true )
    public Agenda findByAgendaVeiculo(LocalDate dataEntrada, Long idVeiculo);

}
