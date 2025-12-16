package com.oficina.ejcar.modelo;


import java.io.Serializable;
import java.util.Arrays;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;


@Entity
public class Usuario implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String user;
    private String password;
    private String cpf;
    private String cadResponsavel = "S";
    private String cadVeiculo = "N";
    private String cadOrcamento = "N"; 
    private String cadSeguro = "S";
    private String cadAgenda = "N";
    private String cadServico = "N";
    private String cadVistoria = "N";
    private String cadProduto = "N";
    private String cadTipoServico = "N";
    @Lob
    private byte[] assinatura;
    //private String imagemBase64;
    private Long idUsuario;
    
    
    @Deprecated
    public Usuario() {
    }
    
    public Usuario(String nome, String email, String user, String password, String cpf, String cadResponsavel,
    String cadVeiculo, String cadOrcamento, String cadSeguro, String cadAgenda, String cadServico,
    String cadVistoria, String cadProduto, String cadTipoServico, byte[] assinatura) {
        this.nome = nome;
        this.email = email;
        this.user = user;
        this.password = password;
        this.cpf = cpf;
        this.cadResponsavel = cadResponsavel;
        this.cadVeiculo = cadVeiculo;
        this.cadOrcamento = cadOrcamento;
        this.cadSeguro = cadSeguro;
        this.cadAgenda = cadAgenda;
        this.cadServico = cadServico;
        this.cadVistoria = cadVistoria;
        this.cadProduto = cadProduto;
        this.cadTipoServico = cadTipoServico;
        this.assinatura = assinatura;
        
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
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getUser() {
        return user;
    }
    
    public void setUser(String user) {
        this.user = user;
    }

    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getCadResponsavel() {
        return cadResponsavel;
    }

    public void setCadResponsavel(String cadResponsavel) {
        this.cadResponsavel = cadResponsavel;
    }

    public String getCadVeiculo() {
        return cadVeiculo;
    }

    public void setCadVeiculo(String cadVeiculo) {
        this.cadVeiculo = cadVeiculo;
    }

    public String getCadOrcamento() {
        return cadOrcamento;
    }

    public void setCadOrcamento(String cadOrcamento) {
        this.cadOrcamento = cadOrcamento;
    }

    public String getCadSeguro() {
        return cadSeguro;
    }

    public void setCadSeguro(String cadSeguro) {
        this.cadSeguro = cadSeguro;
    }

    public String getCadAgenda() {
        return cadAgenda;
    }

    public void setCadAgenda(String cadAgenda) {
        this.cadAgenda = cadAgenda;
    }

    public String getCadServico() {
        return cadServico;
    }

    public void setCadServico(String cadServico) {
        this.cadServico = cadServico;
    }

    public String getCadVistoria() {
        return cadVistoria;
    }

    public void setCadVistoria(String cadVistoria) {
        this.cadVistoria = cadVistoria;
    }

    public String getCadProduto() {
        return cadProduto;
    }

    public void setCadProduto(String cadProduto) {
        this.cadProduto = cadProduto;
    }

    public String getCadTipoServico() {
        return cadTipoServico;
    }

    public void setCadTipoServico(String cadTipoServico) {
        this.cadTipoServico = cadTipoServico;
    }

    public byte[] getAssinatura() {
        return assinatura;
    }

    public void setAssinatura(byte[] assinatura) {
        this.assinatura = assinatura;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }
    
    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }
    
   
    
    
    @Override
    public String toString() {
        return "Usuario [id=" + id + ", nome=" + nome + ", email=" + email + ", user=" + user + ", password=" + password
                + ", cpf=" + cpf + ", cadResponsavel=" + cadResponsavel + ", cadVeiculo=" + cadVeiculo
                + ", cadOrcamento=" + cadOrcamento + ", cadSeguro=" + cadSeguro + ", cadAgenda=" + cadAgenda
                + ", cadServico=" + cadServico + ", cadVistoria=" + cadVistoria + ", cadProduto=" + cadProduto
                + ", cadTipoServico=" + cadTipoServico + ", assinatura=" + Arrays.toString(assinatura)
                + ", idUsuario=" + idUsuario + "]";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((nome == null) ? 0 : nome.hashCode());
        result = prime * result + ((email == null) ? 0 : email.hashCode());
        result = prime * result + ((user == null) ? 0 : user.hashCode());
        result = prime * result + ((password == null) ? 0 : password.hashCode());
        result = prime * result + ((cpf == null) ? 0 : cpf.hashCode());
        result = prime * result + ((cadResponsavel == null) ? 0 : cadResponsavel.hashCode());
        result = prime * result + ((cadVeiculo == null) ? 0 : cadVeiculo.hashCode());
        result = prime * result + ((cadOrcamento == null) ? 0 : cadOrcamento.hashCode());
        result = prime * result + ((cadSeguro == null) ? 0 : cadSeguro.hashCode());
        result = prime * result + ((cadAgenda == null) ? 0 : cadAgenda.hashCode());
        result = prime * result + ((cadServico == null) ? 0 : cadServico.hashCode());
        result = prime * result + ((cadVistoria == null) ? 0 : cadVistoria.hashCode());
        result = prime * result + ((cadProduto == null) ? 0 : cadProduto.hashCode());
        result = prime * result + ((cadTipoServico == null) ? 0 : cadTipoServico.hashCode());
        result = prime * result + Arrays.hashCode(assinatura);      
        result = prime * result + ((idUsuario == null) ? 0 : idUsuario.hashCode());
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
        Usuario other = (Usuario) obj;
        if (nome == null) {
            if (other.nome != null)
                return false;
        } else if (!nome.equals(other.nome))
            return false;
        if (email == null) {
            if (other.email != null)
                return false;
        } else if (!email.equals(other.email))
            return false;
        if (user == null) {
            if (other.user != null)
                return false;
        } else if (!user.equals(other.user))
            return false;
        if (password == null) {
            if (other.password != null)
                return false;
        } else if (!password.equals(other.password))
            return false;
        if (cpf == null) {
            if (other.cpf != null)
                return false;
        } else if (!cpf.equals(other.cpf))
            return false;
        if (cadResponsavel == null) {
            if (other.cadResponsavel != null)
                return false;
        } else if (!cadResponsavel.equals(other.cadResponsavel))
            return false;
        if (cadVeiculo == null) {
            if (other.cadVeiculo != null)
                return false;
        } else if (!cadVeiculo.equals(other.cadVeiculo))
            return false;
        if (cadOrcamento == null) {
            if (other.cadOrcamento != null)
                return false;
        } else if (!cadOrcamento.equals(other.cadOrcamento))
            return false;
        if (cadSeguro == null) {
            if (other.cadSeguro != null)
                return false;
        } else if (!cadSeguro.equals(other.cadSeguro))
            return false;
        if (cadAgenda == null) {
            if (other.cadAgenda != null)
                return false;
        } else if (!cadAgenda.equals(other.cadAgenda))
            return false;
        if (cadServico == null) {
            if (other.cadServico != null)
                return false;
        } else if (!cadServico.equals(other.cadServico))
            return false;
        if (cadVistoria == null) {
            if (other.cadVistoria != null)
                return false;
        } else if (!cadVistoria.equals(other.cadVistoria))
            return false;
        if (cadProduto == null) {
            if (other.cadProduto != null)
                return false;
        } else if (!cadProduto.equals(other.cadProduto))
            return false;
        if (cadTipoServico == null) {
            if (other.cadTipoServico != null)
                return false;
        } else if (!cadTipoServico.equals(other.cadTipoServico))
            return false;
        if (!Arrays.equals(assinatura, other.assinatura))
            return false;        
        if (idUsuario == null) {
            if (other.idUsuario != null)
                return false;
        } else if (!idUsuario.equals(other.idUsuario))
            return false;
        return true;
    }
    
}
