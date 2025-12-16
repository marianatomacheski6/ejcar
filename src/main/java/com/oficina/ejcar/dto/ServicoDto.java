package com.oficina.ejcar.dto;

import java.util.Date;

import com.oficina.ejcar.modelo.Servico;

public class ServicoDto {
    
    public static Servico novoServico;
    private Long id;

    // @NotNull(message = "o campo é obrigatório")
    private String funcionario;

    // @NotNull(message = "o campo Servico Realizado é obrigatório")
    private String servicoRealizado;

    private Date data;   

    private String codigo;

    private Long idUsuario;
    

    
    @Deprecated
    public ServicoDto() {
    }
   
    public ServicoDto(String funcionario, String servicoRealizado, Date data, String codigo, Long idUsuario) {
        this.funcionario = funcionario;
        this.servicoRealizado = servicoRealizado;
        this.data = data;
       
        this.codigo = codigo;
        this.idUsuario = idUsuario;
    }

    public Servico novoServico(){
        return new Servico(funcionario, servicoRealizado, data, codigo);
    }
        
    public static Servico getNovoServico() {
        return novoServico;
    }

    public static void setNovoServico(Servico novoServico) {
        ServicoDto.novoServico = novoServico;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(String funcionario) {
        this.funcionario = funcionario;
    }

    public String getServicoRealizado() {
        return servicoRealizado;
    }

    public void setServicoRealizado(String servicoRealizado) {
        this.servicoRealizado = servicoRealizado;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }   

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    @Override
    public String toString() {
        return "ServicoDto [id=" + id + ", funcionario=" + funcionario + ", servicoRealizado=" + servicoRealizado
                + ", data=" + data + ", orcamento=" + ", codigo=" + codigo
                + ", idUsuario=" + idUsuario + "]";
    }
}
