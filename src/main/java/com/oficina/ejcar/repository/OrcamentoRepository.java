package com.oficina.ejcar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.oficina.ejcar.modelo.Orcamento;

public interface OrcamentoRepository extends JpaRepository<Orcamento, Long> {

    @Query ( value = "select * from orcamento where codigo_orcamento like ?", nativeQuery =   true )
    public Orcamento findByCodigoOrcamento(String codigoOrcamento);

    boolean existsByCodigoOrcamento(String codigoOrcamento);
}
