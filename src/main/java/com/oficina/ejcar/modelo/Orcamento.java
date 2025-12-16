package com.oficina.ejcar.modelo;

import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Orcamento implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private BigDecimal maoDeObra;
    private String codigoOrcamento;
    private String chassi;
    
    @ManyToOne
    @JoinColumn(name = "fk_veiculo")
    private Veiculo veiculo; 

    @ManyToOne
    @JoinColumn(name = "fk_servico")
    private Servico servico; 

    @ManyToOne
    @JoinColumn(name = "fk_produto")
    private Produto produto; 


    @Deprecated
    public Orcamento() {
    }

    public Orcamento(BigDecimal maoDeObra, String codigoOrcamento, String chassi, Veiculo veiculo, Servico servico,
            Produto produto) {
        this.maoDeObra = maoDeObra;
        this.codigoOrcamento = codigoOrcamento;
        this.chassi = chassi;
        this.veiculo = veiculo;
        this.servico = servico;
        this.produto = produto;
    }
    
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getMaoDeObra() {
        return maoDeObra;
    }

    public void setMaoDeObra(BigDecimal maoDeObra) {
        this.maoDeObra = maoDeObra;
    }

    public String getCodigoOrcamento() {
        return codigoOrcamento;
    }

    public void setCodigoOrcamento(String codigoOrcamento) {
        this.codigoOrcamento = codigoOrcamento;
    }

    public String getChassi() {
        return chassi;
    }

    public void setChassi(String chassi) {
        this.chassi = chassi;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }

    public Servico getServico() {
        return servico;
    }

    public void setServico(Servico servico) {
        this.servico = servico;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }
    
    @Override
    public String toString() {
        return "Orcamento [id=" + id + ", maoDeObra=" + maoDeObra + ", codigoOrcamento=" + codigoOrcamento + ", chassi="
                + chassi + ", veiculo=" + veiculo + ", servico=" + servico + ", produto=" + produto + "]";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        result = prime * result + ((maoDeObra == null) ? 0 : maoDeObra.hashCode());
        result = prime * result + ((codigoOrcamento == null) ? 0 : codigoOrcamento.hashCode());
        result = prime * result + ((chassi == null) ? 0 : chassi.hashCode());
        result = prime * result + ((veiculo == null) ? 0 : veiculo.hashCode());
        result = prime * result + ((servico == null) ? 0 : servico.hashCode());
        result = prime * result + ((produto == null) ? 0 : produto.hashCode());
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
        Orcamento other = (Orcamento) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        if (maoDeObra == null) {
            if (other.maoDeObra != null)
                return false;
        } else if (!maoDeObra.equals(other.maoDeObra))
            return false;
        if (codigoOrcamento == null) {
            if (other.codigoOrcamento != null)
                return false;
        } else if (!codigoOrcamento.equals(other.codigoOrcamento))
            return false;
        if (chassi == null) {
            if (other.chassi != null)
                return false;
        } else if (!chassi.equals(other.chassi))
            return false;
        if (veiculo == null) {
            if (other.veiculo != null)
                return false;
        } else if (!veiculo.equals(other.veiculo))
            return false;
        if (servico == null) {
            if (other.servico != null)
                return false;
        } else if (!servico.equals(other.servico))
            return false;
        if (produto == null) {
            if (other.produto != null)
                return false;
        } else if (!produto.equals(other.produto))
            return false;
        return true;
    }

    
}

