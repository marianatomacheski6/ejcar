package com.oficina.ejcar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.oficina.ejcar.modelo.Responsavel;

public interface ResponsavelRepository extends JpaRepository<Responsavel, Long> {
    
      @Query ( value = "select * from responsavel where nome like ?", nativeQuery =   true )
    public Responsavel findByNome(String nome);


    @Query ( value = "select * from responsavel where id = ?", nativeQuery =   true )
    public Responsavel findByResponsavelId(Long id);

    @Query ( value = "select * from responsavel resp inner join veiculo v where resp.fk_veiculo = v.id = ?", nativeQuery =   true )
    public Responsavel findByResponsavel(Long id);


}
