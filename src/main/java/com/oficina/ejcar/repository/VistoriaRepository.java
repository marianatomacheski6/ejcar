package com.oficina.ejcar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.oficina.ejcar.modelo.Responsavel;
import com.oficina.ejcar.modelo.Vistoria;


public interface VistoriaRepository extends JpaRepository<Vistoria, Long>{

    @Query(value  = "select * from vistoria where id like ?", nativeQuery = true ) 
    public Vistoria findByIdVistoria(Long id);




}

