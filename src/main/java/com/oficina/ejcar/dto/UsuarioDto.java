package com.oficina.ejcar.dto;

import java.util.Arrays;

import com.oficina.ejcar.modelo.Usuario;
import com.oficina.ejcar.modelo.Vistoria;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public class UsuarioDto{

    private Long id;
    private String nome;

    // @Email(message = "E-mail inválido")
    private String email;

    // @Size(min = 3, max = 50, message ="Usuario deve ter entre 3 e 100 caracteres")
    private String user;

    // @Size(min = 8, max = 8, message ="A senha deve ter 8 caracteres")
    private String password;

    // @Size(min = 14, max = 14, message ="CPF inválido, revise a formatação dele!")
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
    private Long idUsuario;
    //private byte[] assinatura;
    private String imagemBase64;

    
    @Deprecated
    public UsuarioDto() {
    }

    public UsuarioDto(String nome, String email, String user, String password,  String cpf, String cadResponsavel, String cadVeiculo, String cadOrcamento, String cadSeguro, String cadAgenda,
            String cadServico, String cadVistoria, String cadProduto, String cadTipoServico, Long idUsuario
            ) {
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

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }
      
    public String getImagemBase64() {
        return imagemBase64;
    }

    public void setImagemBase64(String imagemBase64) {
        this.imagemBase64 = imagemBase64;
    }
    
    
    @Override
    public String toString() {
        return "UsuarioDto [id=" + id + ", nome=" + nome + ", email=" + email + ", user=" + user + ", password="
                + password + ", cpf=" + cpf + ", cadResponsavel=" + cadResponsavel + ", cadVeiculo=" + cadVeiculo
                + ", cadOrcamento=" + cadOrcamento + ", cadSeguro=" + cadSeguro + ", cadAgenda=" + cadAgenda
                + ", cadServico=" + cadServico + ", cadVistoria=" + cadVistoria + ", cadProduto=" + cadProduto
                + ", cadTipoServico=" + cadTipoServico + ", idUsuario=" + idUsuario + ", imagemBase64=" + imagemBase64 + "]";
    }


    public void retiraEspacos() {
        this.nome = this.nome.trim();
        this.email = this.email.trim();
        this.user = this.user.trim();
        this.password = this.password.trim();
        
    }

    public Usuario novoUsuario () {
        return new Usuario(nome, email, user, password, cpf, cadResponsavel, cadVeiculo, 
        cadOrcamento, cadSeguro, cadAgenda, cadServico, cadVistoria, cadProduto, cadTipoServico, null);  
    
    }

    


}


