package com.oficina.ejcar.modelo;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Agenda implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate dataEntrada;
    private LocalDate dataSaida;
    private LocalTime horarioEntrada;
    private LocalTime horarioSaida;


    @ManyToOne
    @JoinColumn(name = "fk_veiculo")
    private Veiculo veiculo;
   
    @Deprecated
    public Agenda() {
    }

    public Agenda(LocalDate dataEntrada, LocalDate dataSaida, LocalTime horarioEntrada, LocalTime horarioSaida,
            Veiculo veiculo) {
        this.dataEntrada = dataEntrada;
        this.dataSaida = dataSaida;
        this.horarioEntrada = horarioEntrada;
        this.horarioSaida = horarioSaida;
        this.veiculo = veiculo;        
    }

    public static long getSerialversionuid() {
        return serialVersionUID;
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

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        result = prime * result + ((dataEntrada == null) ? 0 : dataEntrada.hashCode());
        result = prime * result + ((dataSaida == null) ? 0 : dataSaida.hashCode());
        result = prime * result + ((horarioEntrada == null) ? 0 : horarioEntrada.hashCode());
        result = prime * result + ((horarioSaida == null) ? 0 : horarioSaida.hashCode());
        result = prime * result + ((veiculo == null) ? 0 : veiculo.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Agenda other = (Agenda) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        if (dataEntrada == null) {
            if (other.dataEntrada != null)
                return false;
        } else if (!dataEntrada.equals(other.dataEntrada))
            return false;
        if (dataSaida == null) {
            if (other.dataSaida != null)
                return false;
        } else if (!dataSaida.equals(other.dataSaida))
            return false;
        if (horarioEntrada == null) {
            if (other.horarioEntrada != null)
                return false;
        } else if (!horarioEntrada.equals(other.horarioEntrada))
            return false;
        if (horarioSaida == null) {
            if (other.horarioSaida != null)
                return false;
        } else if (!horarioSaida.equals(other.horarioSaida))
            return false;
        if (veiculo == null) {
            if (other.veiculo != null)
                return false;
        } else if (!veiculo.equals(other.veiculo))
            return false;
        return true;
    }
}