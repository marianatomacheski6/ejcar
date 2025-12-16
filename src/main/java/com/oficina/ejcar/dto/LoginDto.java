package com.oficina.ejcar.dto;

import com.oficina.ejcar.modelo.Login;


public class LoginDto {

    private Long id;

    
    // @Size(min = 3, max = 50, message ="Usuario deve ter entre 3 e 100 caracteres")
    private String usuario;

    // @Size(min = 8, max = 8, message ="Usuario deve ter uma senha de 8 caracteres!")
    private String senha;

    private String email;

    // @Min(value = 11, message = "O telefone está inválido, deve ter 11 números!")
    // private String telefone;
    //private Long idUsuario;


    @Deprecated
    public LoginDto() {
    }

    public LoginDto(String usuario, String senha) {
        this.usuario = usuario;
        this.senha = senha;        
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }   

    public Login novoLogin() {
        return new Login(this.usuario, this.senha);
    }
    
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
    @Override
    public String toString() {
        return "LoginDto [id=" + id + ", usuario=" + usuario + ", senha=" + senha + ", email=" + email + "]";
    }

    public void retiraEspacos() {
        this.usuario = this.usuario.trim();
        this.senha = this.senha.trim();        
    }
    
}