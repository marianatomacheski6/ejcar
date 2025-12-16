package com.oficina.ejcar.controller;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.oficina.ejcar.dto.LoginDto;
import com.oficina.ejcar.dto.ResponsavelDto;
import com.oficina.ejcar.dto.UsuarioDto;
import com.oficina.ejcar.dto.VistoriaDto;
import com.oficina.ejcar.modelo.EmailDetails;
import com.oficina.ejcar.modelo.Login;
import com.oficina.ejcar.modelo.Responsavel;
import com.oficina.ejcar.modelo.Usuario;
import com.oficina.ejcar.modelo.Vistoria;
import com.oficina.ejcar.repository.LoginRepository;
import com.oficina.ejcar.repository.UsuarioRepository;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PutMapping;



@RestController
@CrossOrigin("*")
@RequestMapping(value = "/login")
public class LoginController {


    @Autowired
    private LoginRepository loginRepository;

    @Autowired UsuarioRepository usuarioRepository;

    //login não pode cadastrar//
    // @PostMapping(value = "/cadlogin")
    // public ResponseEntity<?> cadlogin(@RequestBody @Valid LoginDto loginDto) {

    //     // validação simples com if/else e .trim()
    //     if (loginDto.getUsuario() == null || loginDto.getUsuario().equals("")) {
    //         return ResponseEntity.badRequest().body("O usuario não pode estar em branco!");
    //     }

    //     if (loginDto.getSenha() == null || loginDto.getSenha().equals("")) {
    //         return ResponseEntity.badRequest().body("A senha não pode estar em branco!");
    //     }

    //     if (loginDto.getTelefone() == null || loginDto.getTelefone().equals("")) {
    //         return ResponseEntity.badRequest().body("O telefone não pode estar em branco!");
    //     }

    //     loginDto.retiraEspacos();


    //     Login loginBanco = loginRepository.findByIdLogin(loginDto.getId());

    //             // 2) se o professor não existe então cria o professor

    //             if (loginBanco == null) {

    //                 // usa o helper do DTO para criar a entidade (ainda não persistida)
    //                 loginBanco = loginDto.novoLogin();

    //                 // salva no banco e recebe o professor com id
    //                 loginRepository.save(loginBanco);

    //             } else {
    //                 System.out.println("Já está cadastrado");
    //
                    // } else {
    //             }

                // } else {

                //     System.out.println("Já está cadastrado");
                // }
        // EmailDetails emailDetails = new EmailDetails(
        //     alunoDoBanco.getEmail(),
        //     "Livro Emprestado",
        //     "Caro aluno, você emprestou um livro na data: " + pattern.format(emprestimo.getDataEmprestimo()) + "</br> A data de devolução é: "
        //                                                     + pattern.format(emprestimo.getDataEntrega()),
        //     null

        // );
        // emailService.sendMail(emailDetails);
    //     URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
    //                                         .path("{/id}")
    //                                         .buildAndExpand(loginBanco.getId())
    //                                         .toUri();

    //     return ResponseEntity.created(uri).body(loginBanco);
    // }


    @GetMapping(value = "/{id}")
        public ResponseEntity<Login> buscarId(@PathVariable Long id) {
            Login loginBanco = loginRepository.findByIdLogin(id);
            return ResponseEntity.ok(loginBanco);

    }



    // @DeleteMapping(value = "/{id}")
    //     public ResponseEntity<Void> delete(@PathVariable long id){
    //         loginRepository.deleteById(id);
    //         return ResponseEntity.noContent().build();

    // }



    // @PutMapping("/{id}")
    // public ResponseEntity<Login> atualizarLogin(@PathVariable Long id, @RequestBody LoginDto loginDto) {
    //     Login login = loginRepository.findById(id).get();

    //     login.setUsuario(loginDto.getUsuario());
    //     login.setSenha(loginDto.getSenha());

    //     loginRepository.save(login);

    //     return ResponseEntity.ok(login);
    // }


    @PostMapping(value = "/autenticar")
    public ResponseEntity<?> autenticar( @RequestBody LoginDto loginDto) {

        System.out.println("===============================================");
        System.out.println("===============================================");
        System.out.println("===============================================");
        System.out.println( loginDto.toString());
        System.out.println("===============================================");
        System.out.println("===============================================");
      

        Usuario usuario = usuarioRepository.findByUsuarioSenha(loginDto.getUsuario(), loginDto.getEmail(), loginDto.getSenha());
        // return ResponseEntity.noContent().build();

        if (usuario == null) {
            Map<String, String> response = new HashMap<>();
            response.put("mensagem", "Usuário não existe");
            return ResponseEntity.badRequest().body(response); // <-- status 400
        }

        return ResponseEntity.ok(usuario);

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> erros = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            erros.put(error.getField(), error.getDefaultMessage());
        });
        return ResponseEntity.badRequest().body(erros);
    }
}