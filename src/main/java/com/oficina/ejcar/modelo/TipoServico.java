package com.oficina.ejcar.modelo;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class TipoServico implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String modalidadeServico;

    @Deprecated
    public TipoServico() {
    }

    public TipoServico(String modalidadeServico) {
        this.modalidadeServico = modalidadeServico;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getModalidadeServico() {
        return modalidadeServico;
    }
    
    public void setModalidadeServico(String modalidadeServico) {
        this.modalidadeServico = modalidadeServico;
    }
    

    @Override
    public String toString() {
        return "TipoServico [id=" + id + ", modalidadeServico=" + modalidadeServico + "]";
    }


    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        result = prime * result + ((modalidadeServico == null) ? 0 : modalidadeServico.hashCode());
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
        TipoServico other = (TipoServico) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        if (modalidadeServico == null) {
            if (other.modalidadeServico != null)
                return false;
        } else if (!modalidadeServico.equals(other.modalidadeServico))
            return false;
        return true;
    }
}
