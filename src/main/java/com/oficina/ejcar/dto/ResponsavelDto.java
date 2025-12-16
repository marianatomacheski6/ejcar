package com.oficina.ejcar.dto;

import com.oficina.ejcar.modelo.Responsavel;
import com.oficina.ejcar.modelo.Veiculo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;



public class ResponsavelDto {

    private Long id;

    @NotBlank(message = "O nome não pode estar vazio")
    @Size(min = 2,  max = 100, message = "A nome deve ter entre 2 e 100 caracteres")
    private String nome;

    @NotBlank(message = "O telefone não pode estar vazio")
    @Pattern(regexp = "^(\\(?\\d{2}\\)?\\s?)?(\\d{4,5}\\-?\\d{4})$", message = "Formato de telefone inválido")
    private String telefone;

    @NotBlank(message = "O endereço não pode estar vazio")
    @Size(min = 5, max = 200, message = "O endereço deve ter entre 5 e 200 caracteres")
    private String endereco;

    @NotBlank(message = "O CEP não pode estar vazio")
    @Pattern(regexp = "^\\d{5}-?\\d{3}$", message = "CEP inválido. Use o formato 00000-000 ou apenas números")
    private String cep;

    @NotBlank(message = "O CPF não pode estar vazio")
    @Pattern(regexp = "^(\\d{3}\\.?\\d{3}\\.?\\d{3}\\-?\\d{2})$", message = "CPF inválido. Use 11 números, com ou sem pontuação")
    private String cpf;


    private Long idUsuario;
    private VeiculoDto veiculoDto;

    @Deprecated
    public ResponsavelDto() {
    }

    public ResponsavelDto(String nome, String telefone, String endereco, String cep, String cpf, VeiculoDto veiculoDto) {
        this.nome = nome;
        this.telefone = telefone;
        this.endereco = endereco;
        this.cep = cep;
        this.cpf = cpf;
        this.veiculoDto = veiculoDto;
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
    
    public String getEndereco() {
        return endereco;
    }
    
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
    
    public String getCep() {
        return cep;
    }
    
    public void setCep(String cep) {
        this.cep = cep;
    }
    
    public String getCpf() {
        return cpf;
    }
    
    public void setCpf(String cpf) {
        this.cpf = cpf;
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
    

    public Responsavel novoResponsavel() {
        //Veiculo novoVeiculo = veiculoDto.novoVeiculo();               

        return new Responsavel(nome, telefone, endereco, cep, cpf, null);
    }


    @Override
    public String toString() {
        return "ResponsavelDto [id=" + id + ", nome=" + nome + ", telefone=" + telefone + ", endereco=" + endereco
                + ", cep=" + cep + ", cpf=" + cpf + ", idUsuario=" + idUsuario + ", veiculoDto=" + veiculoDto + "]";
    }

    public void retiraEspacos() {
        this.nome = this.nome.trim();
        this.telefone = this.telefone.trim();
        this.endereco = this.endereco.trim();
        this.cep = this.cep.trim();
        this.cpf = this.cpf.trim();
    }
    
}
