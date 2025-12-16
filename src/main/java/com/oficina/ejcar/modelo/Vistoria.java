package com.oficina.ejcar.modelo;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Vistoria implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fluxo;
    private char step;
    private char chaveDeRoda;
    private char macaco;
    private String outro;
    private boolean termo;
    private char equipamentos;
    private byte[] assinatura;
    private String imagemBase64;
    private Long idUsuario;

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    @ManyToOne
    @JoinColumn(name = "fk_servico")
    private Servico servico;

    @Deprecated
    public Vistoria() {
    }

    public Vistoria(String fluxo, char step, char chaveDeRoda, char macaco, String outro, boolean termo,
            char equipamentos, byte[] assinatura, Servico servico) {
        this.fluxo = fluxo;
        this.step = step;
        this.chaveDeRoda = chaveDeRoda;
        this.macaco = macaco;
        this.outro = outro;
        this.termo = termo;
        this.equipamentos = equipamentos;
        this.assinatura = assinatura;
        this.servico = servico;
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

    public byte[] getAssinatura() {
        return assinatura;
    }

    public void setAssinatura(byte[] assinatura) {
        this.assinatura = assinatura;
    }

    public Servico getServico() {
        return servico;
    }
    
    public void setServico(Servico servico) {
        this.servico = servico;
    }
    
    @Override
    public String toString() {
        return "Vistoria [id=" + id + ", fluxo=" + fluxo + ", step=" + step + ", chaveDeRoda=" + chaveDeRoda
                + ", macaco=" + macaco + ", outro=" + outro + ", termo=" + termo + ", equipamentos=" + equipamentos
                + ", assinatura=" + assinatura + ", servico=" + servico + ", idUsuario=" + idUsuario + "]";
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        result = prime * result + ((fluxo == null) ? 0 : fluxo.hashCode());
        result = prime * result + step;
        result = prime * result + chaveDeRoda;
        result = prime * result + macaco;
        result = prime * result + ((outro == null) ? 0 : outro.hashCode());
        result = prime * result + (termo ? 1231 : 1237);
        result = prime * result + equipamentos;
        result = prime * result + ((assinatura == null) ? 0 : assinatura.hashCode());
        result = prime * result + ((servico == null) ? 0 : servico.hashCode());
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
        Vistoria other = (Vistoria) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        if (fluxo == null) {
            if (other.fluxo != null)
                return false;
        } else if (!fluxo.equals(other.fluxo))
            return false;
        if (step != other.step)
            return false;
        if (chaveDeRoda != other.chaveDeRoda)
            return false;
        if (macaco != other.macaco)
            return false;
        if (outro == null) {
            if (other.outro != null)
                return false;
        } else if (!outro.equals(other.outro))
            return false;
        if (termo != other.termo)
            return false;
        if (equipamentos != other.equipamentos)
            return false;
        if (assinatura == null) {
            if (other.assinatura != null)
                return false;
        } else if (!assinatura.equals(other.assinatura))
            return false;
        if (servico == null) {
            if (other.servico != null)
                return false;
        } else if (!servico.equals(other.servico))
            return false;
        if (idUsuario == null) {
            if (other.idUsuario != null)
                return false;
        } else if (!idUsuario.equals(other.idUsuario))
            return false;
        return true;
    }


    
    

    
}