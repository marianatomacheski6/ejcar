package com.oficina.ejcar.dto;

import com.oficina.ejcar.modelo.Seguro;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class SeguroDto {
    
    private Long id;
    
    @NotNull(message = "O nome é obrigatório")
    private String nome;

    @Size(min = 11, max = 11, message ="O telefone deve ter 11 caracteres")
    private String telefone;
    
    private Long idUsuario;
    
    
    @Deprecated
    public SeguroDto() {
    }
    
    
    public SeguroDto(String nome, String telefone) {
        this.nome = nome;
        this.telefone = telefone;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getTelefone() {
        return telefone;
    }
    
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    
    
    public Long getIdUsuario() {
        return idUsuario;
    }


    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }
    
    
    public Seguro novoSeguro() {
        return new Seguro(nome, telefone);
    }

    @Override
    public String toString() {
        return "SeguroDto [id=" + id + ", nome=" + nome + ", telefone=" + telefone + "]";
    } 

    public void retiraEspaco(){
        this.nome = this.nome.trim();
        this.telefone = this.telefone.trim();
    }
}
