package com.oficina.ejcar.dto;

import java.util.Arrays;

import com.oficina.ejcar.modelo.Servico;
import com.oficina.ejcar.modelo.Usuario;
import com.oficina.ejcar.modelo.Vistoria;

import jakarta.validation.constraints.NotEmpty;

public class VistoriaDto {
    
    private Long id;

    // @NotEmpty(message = "O Campo não pode estar vazio")
    private String fluxo;

    private char step;
    private char chaveDeRoda;
    private char macaco;
    private String outro;
    private ServicoDto servico;
    private boolean termo;
    private char equipamentos;
    private Long idUsuario;
    private byte[] assinatura;
    private String imagemBase64;
    

    @Deprecated
    public VistoriaDto() {
    }



    public VistoriaDto(String fluxo, char step,
            char chaveDeRoda, char macaco, String outro, ServicoDto servico, boolean termo, char equipamentos,
            Long idUsuario, byte[] assinatura) {
        this.fluxo = fluxo;
        this.step = step;
        this.chaveDeRoda = chaveDeRoda;
        this.macaco = macaco;
        this.outro = outro;
        this.servico = servico;
        this.termo = termo;
        this.equipamentos = equipamentos;
        this.idUsuario = idUsuario;
        this.assinatura = assinatura;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFluxo() {
        return fluxo;
    }

    public void setFluxo(String fluxo) {
        this.fluxo = fluxo;
    }

    public char getStep() {
        return step;
    }

    public void setStep(char step) {
        this.step = step;
    }

    public char getChaveDeRoda() {
        return chaveDeRoda;
    }

    public void setChaveDeRoda(char chaveDeRoda) {
        this.chaveDeRoda = chaveDeRoda;
    }

    public char getMacaco() {
        return macaco;
    }

    public void setMacaco(char macaco) {
        this.macaco = macaco;
    }

    public String getOutro() {
        return outro;
    }

    public void setOutro(String outro) {
        this.outro = outro;
    }

    public ServicoDto getServico() {
        return servico;
    }

    public void setServico(ServicoDto servico) {
        this.servico = servico;
    }

    public boolean isTermo() {
        return termo;
    }

    public void setTermo(boolean termo) {
        this.termo = termo;
    }

    public char getEquipamentos() {
        return equipamentos;
    }

    public void setEquipamentos(char equipamentos) {
        this.equipamentos = equipamentos;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public byte[] getAssinatura() {
        return assinatura;
    }
    
    public void setAssinatura(byte[] assinatura) {
        this.assinatura = assinatura;
    }
    
    public String getImagemBase64() {
        return imagemBase64;
    }



    public void setImagemBase64(String imagemBase64) {
        this.imagemBase64 = imagemBase64;
    }
    


    @Override
    public String toString() {
        return "VistoriaDto [id=" + id + ", fluxo=" + fluxo + ", step=" + step + ", chaveDeRoda=" + chaveDeRoda
                + ", macaco=" + macaco + ", outro=" + outro + ", servico=" + servico + ", termo=" + termo
                + ", equipamentos=" + equipamentos + ", idUsuario=" + idUsuario + ", assinatura="
                + Arrays.toString(assinatura) + ", imagemBase64=" + imagemBase64 + "]";
    }


    public void retiraEspacos() {
        this.fluxo = this.fluxo.trim();
        this.servico = this.servico;
        this.termo = this.termo;
    }


    public Vistoria novaVistoria() {
        return new Vistoria(fluxo, step, chaveDeRoda, macaco, outro, termo, equipamentos, assinatura, servico.novoServico());
    }




}
