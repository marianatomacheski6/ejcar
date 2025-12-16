package com.oficina.ejcar.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.oficina.ejcar.modelo.Usuario;

  
public interface UsuarioRepository extends JpaRepository<Usuario, Long>{

  @Query( value = "select * from usuario where user like ?", nativeQuery = true )   
  public Usuario findByUser(String user);

  //  public boolean existsByNome(String nome);

   @Query( value = "select * from usuario where id = ?", nativeQuery = true )
   public Usuario findByIdUsuario(Long id);

   @Query( value = "select * from usuario where email like ?", nativeQuery = true )   
   public Usuario findByEmail(String email);

   @Query( value = "select * from usuario us where us.user = ? and us.email = ? and us.password = ?;", nativeQuery = true )   
   public Usuario findByUsuarioSenha(String user, String email, String password);

  @Query( value = "select * from usuario where nome = ? and email = ?", nativeQuery = true )   
  public Usuario findByNome(String nome, String email);

  // @Query( value = "select * from usuario where id = ?", nativeQuery = true )   
  // public Optional findById(Long id);


}
