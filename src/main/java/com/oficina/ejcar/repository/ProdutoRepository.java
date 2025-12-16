package com.oficina.ejcar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.oficina.ejcar.modelo.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    @Query ( value = "select * from produto where nome like ?", nativeQuery =   true )
    public Produto findByProduto(String nome);

}
