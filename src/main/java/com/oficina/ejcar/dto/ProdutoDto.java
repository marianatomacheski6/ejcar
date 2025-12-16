package com.oficina.ejcar.dto;

import com.oficina.ejcar.modelo.Produto;

public class ProdutoDto {
    private Long id;

    // @NotNull(message = "o campo não pode estar vazio!")
    private String nome;
    
    private Long idUsuario;

    
    @Deprecated
    public ProdutoDto() {
    }
     
    public ProdutoDto(String nome, Long idUsuario) {
        this.nome = nome;
        this.idUsuario = idUsuario;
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

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }
    
    public Produto novoProduto(){
        return new Produto(nome);
    }

    @Override
    public String toString() {
        return "ProdutoDto [id=" + id + ", nome=" + nome + ", idUsuario=" + idUsuario + "]";
    }
}
