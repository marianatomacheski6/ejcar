package com.oficina.ejcar.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.oficina.ejcar.modelo.Seguro;

public interface SeguroRepository extends JpaRepository<Seguro, Long> {

    @Query ( value = "select * from seguro where nome like ?", nativeQuery =   true )
    public Optional<Seguro> findByNome(String nome);


    @Query ( value = "select * from seguro where id like ?", nativeQuery =   true )
    public Seguro findById(String nome);


}
