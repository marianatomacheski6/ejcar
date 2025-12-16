package com.oficina.ejcar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.oficina.ejcar.modelo.Agenda;
import com.oficina.ejcar.modelo.Login;

public interface LoginRepository extends JpaRepository<Login, Long> {
    
       @Query ( value = "select * from login where telefone like ?", nativeQuery =   true )
    public Login findByIdLogin(Long id);

       public Login findByUsuario(String usuario);

}