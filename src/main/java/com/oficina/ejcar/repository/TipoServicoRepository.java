package com.oficina.ejcar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.oficina.ejcar.modelo.Produto;
import com.oficina.ejcar.modelo.TipoServico;

public interface TipoServicoRepository extends JpaRepository<TipoServico, Long> {

    @Query ( value = "select * from tipo_servico where modalidade_servico like ?", nativeQuery =   true )
    public TipoServico findByModalidadeServico(String modalidadeServico);
    
}
