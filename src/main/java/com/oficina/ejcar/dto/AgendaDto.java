package com.oficina.ejcar.dto;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;

import com.oficina.ejcar.modelo.Agenda;


import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

public class AgendaDto {
    
    private Long id;


    //@NotNull(message =  "O campo deve ser preenchido")
    //@FutureOrPresent(message = "A data deve ser atual ou futura")
    private LocalDate dataEntrada;


    //@NotNull(message =  "O campo deve ser preenchido")
    //@FutureOrPresent(message = "A data deve ser atual ou futura")
    private LocalDate dataSaida;


    //@NotNull(message =  "O campo deve ser preenchido")
    //@Future(message = "O horário deve ser futuro")
    private LocalTime horarioEntrada;


    //@NotNull(message =  "O campo deve ser preenchido")
    //@Future(message = "O horário deve ser futuro")
    private LocalTime horarioSaida;

    private Long idUsuario;

    private VeiculoDto veiculoDto;
  

    @Deprecated
    public AgendaDto() {
    }
  
    public AgendaDto(LocalDate dataEntrada, LocalDate dataSaida, LocalTime horarioEntrada, LocalTime horarioSaida,
            Long idUsuario, VeiculoDto veiculoDto) {
        this.dataEntrada = dataEntrada;
        this.dataSaida = dataSaida;
        this.horarioEntrada = horarioEntrada;
        this.horarioSaida = horarioSaida;
        this.idUsuario = idUsuario;
        this.veiculoDto = veiculoDto;
    }
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
    
    public LocalDate getDataEntrada() {
        return dataEntrada;
    }

    public void setDataEntrada(LocalDate dataEntrada) {
        this.dataEntrada = dataEntrada;
    }
    
    public LocalDate getDataSaida() {
        return dataSaida;
    }

    public void setDataSaida(LocalDate dataSaida) {
        this.dataSaida = dataSaida;
    }

    public LocalTime getHorarioEntrada() {
        return horarioEntrada;
    }
    
    public void setHorarioEntrada(LocalTime horarioEntrada) {
        this.horarioEntrada = horarioEntrada;
    }

    public LocalTime getHorarioSaida() {
        return horarioSaida;
    }
    
    public void setHorarioSaida(LocalTime horarioSaida) {
        this.horarioSaida = horarioSaida;
    }
    
    public Long getIdUsuario() {
        return idUsuario;
    }
    
    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }
    
    public VeiculoDto getVeiculoDto() {
        return veiculoDto;
    }
    
    public void setVeiculoDto(VeiculoDto veiculoDto) {
        this.veiculoDto = veiculoDto;
    }
    
    public Agenda novaAgenda() {
        return new Agenda(dataEntrada, dataSaida, horarioEntrada, horarioSaida, veiculoDto.novoVeiculo());
    }

    @Override
    public String toString() {
        return "AgendaDto [id=" + id + ", dataEntrada=" + dataEntrada + ", dataSaida=" + dataSaida + ", horarioEntrada="
                + horarioEntrada + ", horarioSaida=" + horarioSaida + ", idUsuario=" + idUsuario + ", veiculoDto="
                + veiculoDto + "]";
    }    
}