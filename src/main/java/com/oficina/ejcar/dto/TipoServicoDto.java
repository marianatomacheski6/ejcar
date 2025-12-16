package com.oficina.ejcar.dto;

import com.oficina.ejcar.modelo.TipoServico;

public class TipoServicoDto {
    
    private Long id;
    private String modalidadeServico;
    private Long idUsuario;

    
    @Deprecated
    public TipoServicoDto() {
    }
    
    public TipoServicoDto(String modalidadeServico) {
        this.modalidadeServico = modalidadeServico;
    }
    
    public TipoServico novoTipoServico(){
        return new TipoServico(modalidadeServico);
    }
    
    public String getModalidadeServico() {
        return modalidadeServico;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public void setModalidadeServico(String modalidadeServico) {
        this.modalidadeServico = modalidadeServico;
    }
    
    public Long getIdUsuario() {
        return idUsuario;
    }
    
    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }
    
    @Override
    public String toString() {
        return "TipoServicoDto [id=" + id + ", modalidadeServico=" + modalidadeServico + "]";
    }
}
