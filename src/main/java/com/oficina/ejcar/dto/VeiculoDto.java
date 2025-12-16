package com.oficina.ejcar.dto;

import com.oficina.ejcar.modelo.Seguro;
import com.oficina.ejcar.modelo.Veiculo;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;


public class VeiculoDto {

    private Long id;

    @NotBlank(message = "A placa não pode estar vazia")
    @Size(min = 3,  max = 100, message = "A placa deve ter entre 3 e 100 caracteres")
    private String placa; 


    @NotBlank(message = "O modelo é obrigatório")
    @Size(min = 2, max = 100, message = "O modelo deve ter entre 2 e 100 caracteres")
    private String modelo;


    @NotBlank(message = "O ano deve ser informado")
    @Min(value = 1900, message = "O ano deve ser maior que 1900")
    @Max(value = 2100, message = "O ano deve ser válido")
    private String ano; 


    @NotBlank(message = "A cor é obrigatória")
    @Size(min = 3, max = 30, message = "A cor deve ter entre 3 e 30 caracteres")
    @Pattern(regexp = "^[A-Za-zÀ-ÿ ]+$", message = "A cor deve conter apenas letras")
    private String cor;


    @NotBlank(message = "A chassi é obrigatória")
    @Size(min = 17, max = 17, message = "O chassi deve conter exatamente 17 caracteres")
    @Pattern(regexp = "^[A-HJ-NPR-Z0-9]{17}$", message = "O chassi deve conter 17 caracteres sendo, somente letras e números, sem I, O ou Q")
    private String chassi; 

    private Long idUsuario;
    private SeguroDto seguroDto;
    
    @Deprecated
    public VeiculoDto() {
    }
    
    public VeiculoDto(String placa, String modelo, String ano, String cor, String chassi, SeguroDto seguroDto) {        
        this.placa = placa;
        this.modelo = modelo;
        this.ano = ano;
        this.cor = cor;
        this.chassi = chassi;
        this.seguroDto = seguroDto;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getPlaca() {
        return placa;
    }
    
    public void setPlaca(String placa) {
        this.placa = placa;
    }
    
    public String getModelo() {
        return modelo;
    }
    
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    
    public String getAno() {
        return ano;
    }
    
    public void setAno(String ano) {
        this.ano = ano;
    }
    
    public String getCor() {
        return cor;
    }
    
    public void setCor(String cor) {
        this.cor = cor;
    }
    
    public String getChassi() {
        return chassi;
    }
    
    public void setChassi(String chassi) {
        this.chassi = chassi;
    }
    
    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }
 
    public SeguroDto getSeguroDto() {
        return seguroDto;
    }

    public void setSeguroDto(SeguroDto seguroDto) {
        this.seguroDto = seguroDto;
    }

    public Veiculo novoVeiculo(){
        return new Veiculo(placa, modelo, ano, cor, chassi,null);
    }



    @Override
    public String toString() {
        return "VeiculoDto [id=" + id + ", placa=" + placa + ", modelo=" + modelo + ", ano=" + ano + ", cor=" + cor
                + ", chassi=" + chassi + ", idUsuario=" + idUsuario + ", seguroDto=" + seguroDto + "]";
    }

    public void retiraEspacos() {
        this.placa = this.placa.trim();
        this.ano = this.ano.trim();
        this.cor = this.cor.trim();
        this.chassi = this.chassi.trim();
        this.modelo = this.modelo.trim();
    }

}
