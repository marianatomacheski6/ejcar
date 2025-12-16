package com.oficina.ejcar.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.oficina.ejcar.modelo.Veiculo;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {

    @Query ( value = "select * from veiculo where placa like ?", nativeQuery =   true )
    public Veiculo findByPlaca(String placa);

    
    // @Query ( value = "select * from veiculo where id like ?", nativeQuery =   true )
    // public Optional<Veiculo> findById(String placa);

    // @Query ( value = "select * from veiculo where id = ?", nativeQuery =   true )
    // public Veiculo buscaPorId(Long id);


    
}
