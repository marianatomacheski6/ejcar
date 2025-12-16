package com.oficina.ejcar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.oficina.ejcar.modelo.Orcamento;
import com.oficina.ejcar.modelo.Servico;

public interface ServicoRepository extends JpaRepository<Servico, Long>{
    @Query ( value = "select * from servico where codigo = ?", nativeQuery =   true )
    public Servico findByServico(String codigo);

    // @Query ( value = "select * from servico where id = ?", nativeQuery =   true )
    // public Servico findById(Long id );
}
