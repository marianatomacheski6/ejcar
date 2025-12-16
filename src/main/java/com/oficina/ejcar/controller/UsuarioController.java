package com.oficina.ejcar.controller;

import java.net.URI;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.oficina.ejcar.dto.LoginDto;
import com.oficina.ejcar.dto.ResponsavelDto;
import com.oficina.ejcar.dto.UsuarioDto;
import com.oficina.ejcar.modelo.Login;
import com.oficina.ejcar.modelo.Responsavel;
import com.oficina.ejcar.modelo.Usuario;
import com.oficina.ejcar.repository.UsuarioRepository;

import jakarta.validation.Valid;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@CrossOrigin("*")
@RequestMapping(value = "/usuario")
public class UsuarioController{

    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @PostMapping("/insert")
    public ResponseEntity<?> insert(@RequestBody @Valid UsuarioDto usuarioDto) {

    System.out.println("====================================================");
    System.out.println("====================================================");
    System.out.println("====================================================");
    System.out.println(usuarioDto.toString());
    System.out.println("====================================================");
    System.out.println("====================================================");
    System.out.println("====================================================");


    //String base64Image = vistoriaDto.getImagemBase64().split(",")[1];
        //byte[] imageBytes = Base64.getDecoder().decode(base64Image);

    // =========================================================================
        //SOLUÇÃO ROBUSTA: Variável final deve ser atribuída apenas uma vez.
        final byte[] imageBytes;
        
        // Processamento do Base64
        final String base64Full = usuarioDto.getImagemBase64(); // Tornar final para segurança

        // Bloco Try-Catch para garantir que imageBytes seja atribuído
        try {
            if (base64Full != null && !base64Full.trim().isEmpty()) {
                
                // Log para debug
                System.out.println("=====================================================");
                System.out.println("Iniciando decodificação da assinatura.");

                String base64Image = base64Full.split(",")[1];
                imageBytes = Base64.getDecoder().decode(base64Image); 
                
                System.out.println("Assinatura convertida. Tamanho do array: " + imageBytes.length + " bytes.");
                System.out.println("=====================================================");

            } else {
                // Se for nulo ou vazio (canvas limpo), atribui NULL
                imageBytes = null;
                System.out.println("Assinatura está vazia (NULL ou String vazia).");
            }
        } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
            // Se houver erro de decodificação ou split, retorna erro imediatamente
            System.err.println("Erro ao decodificar Base64 da assinatura: " + e.getMessage());
            return ResponseEntity.badRequest().body("Formato da assinatura Base64 inválido!");
        }
        // O compilador agora garante que imageBytes sempre terá um valor (bytes decodificados, ou null)
        // antes de prosseguir, respeitando a regra 'final'.
        // =========================================================================



        System.out.println("=====================================================");
        System.out.println("=====================================================");
        System.out.println("=====================================================");
        System.out.println(imageBytes);
        System.out.println("=====================================================");
        System.out.println("=====================================================");
        System.out.println("=====================================================");






    // validação simples com if/else e .trim()
    // if (usuarioDto.getNome() == null || usuarioDto.getNome().equals("")) {
    //     return ResponseEntity.badRequest().body("O nome não pode estar em branco!");
    // }

    // if (usuarioDto.getEmail() == null || usuarioDto.getEmail().equals("")) {
    //     return ResponseEntity.badRequest().body("O email não pode estar em branco!");
    // }

    // if (usuarioDto.getUser() == null ||usuarioDto.getUser().equals("")) {
    //     return ResponseEntity.badRequest().body("O user não pode estar em branco!");
    // }

    
    // if (usuarioDto.getPassword() == null ||usuarioDto.getPassword().equals("")) {
    //     return ResponseEntity.badRequest().body("O password não pode estar em branco!");
    // }

        usuarioDto.retiraEspacos();


        Usuario usuarioBanco = usuarioRepository.findByEmail(usuarioDto.getEmail());

        // 2) se o professor não existe então cria o professor
    
        if (usuarioBanco == null) {

            // usa o helper do DTO para criar a entidade (ainda não persistida)
            usuarioBanco = usuarioDto.novoUsuario();

            usuarioBanco.setAssinatura(imageBytes);

            // salva no banco e recebe o professor com id
            usuarioRepository.save(usuarioBanco);

        } else {
            System.out.println("Já está cadastrado");

            
            Map<String, String> response = new HashMap<>();
            response.put("mensagem", "Usuario já cadastrado");
            return ResponseEntity.badRequest().body(response); // <-- status 400
            


            //return ResponseEntity.badRequest().body("O usuário já está cadastrado!");
    
        }
       
  
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                                            .path("/{id}")
                                            .buildAndExpand(usuarioBanco.getId())
                                            .toUri();
        return ResponseEntity.created(uri).body(usuarioBanco);        
}


    // BUSCAR POR NOME
    @PostMapping("/buscarPorNome")
    public ResponseEntity<?> buscarPorNome(@RequestBody UsuarioDto usuarioDto) {

        System.out.println("===============================================");
        System.out.println("===============================================");
        System.out.println("===============================================");
        System.out.println(usuarioDto.toString());
        System.out.println("===============================================");
        System.out.println("===============================================");
        System.out.println(usuarioDto.getNome());
        System.out.println("===============================================");


        Usuario usuario = usuarioRepository.findByNome(usuarioDto.getNome(), usuarioDto.getEmail());

        if (usuario == null) {
            Map<String, String> response = new HashMap<>();
            response.put("mensagem", "Usuário já existe com este e-mail");
            return ResponseEntity.badRequest().body(response); // <-- status 400
        }
      
        return ResponseEntity.ok(usuario);
    }




    //busca por id não esta dando certo//
    @GetMapping(value = "/id")
        public ResponseEntity<Usuario> findByIdUsuario(@PathVariable Long id) {
            Usuario usuarioDoBanco = usuarioRepository.findByIdUsuario(id);
            return ResponseEntity.ok().body(usuarioDoBanco);
    }

    @PostMapping("/deletar")
    public ResponseEntity<?> deletar(@Valid @RequestBody UsuarioDto usuarioDto) {

        System.out.println("===============================================");
        System.out.println("CHAMOU O DELETAR");
        System.out.println("===============================================");
        System.out.println(usuarioDto.toString());
        System.out.println("===============================================");
        System.out.println("===============================================");
        System.out.println(usuarioDto.getNome());
        System.out.println("===============================================");


        
        if (!usuarioRepository.existsById(usuarioDto.getId())) {
            return ResponseEntity.notFound().build();
        } else {
            usuarioRepository.deleteById(usuarioDto.getId());
        }

       
        Map<String, String> response = new HashMap<>();
        response.put("mensagem", "Usuario deletado com sucesso");
        return ResponseEntity.badRequest().body(response); // <-- status 400       

      
    }


    @GetMapping(value = "/{usuario}")
        public ResponseEntity<Usuario> findByUser(@PathVariable String usuario) {
            Usuario usuarioDoBanco = usuarioRepository.findByUser(usuario);
            return ResponseEntity.ok().body(usuarioDoBanco);
    }


    @PostMapping("/atualizar")
    public ResponseEntity<?> atualizar(@RequestBody UsuarioDto usuarioDto) {

        System.out.println("======================================================");
        System.out.println("======================================================");
        System.out.println("======================================================");
        System.out.println(usuarioDto.toString());
        System.out.println("======================================================");
        System.out.println("======================================================");
        System.out.println("======================================================");

        // =========================================================================
        //SOLUÇÃO ROBUSTA: Variável final deve ser atribuída apenas uma vez.
        final byte[] imageBytes;
        
        // Processamento do Base64
        final String base64Full = usuarioDto.getImagemBase64(); // Tornar final para segurança

        // Bloco Try-Catch para garantir que imageBytes seja atribuído
        try {
            if (base64Full != null && !base64Full.trim().isEmpty()) {
                
                // Log para debug
                System.out.println("=====================================================");
                System.out.println("Iniciando decodificação da assinatura.");

                String base64Image = base64Full.split(",")[1];
                imageBytes = Base64.getDecoder().decode(base64Image); 
                
                System.out.println("Assinatura convertida. Tamanho do array: " + imageBytes.length + " bytes.");
                System.out.println("=====================================================");

            } else {
                // Se for nulo ou vazio (canvas limpo), atribui NULL
                imageBytes = null;
                System.out.println("Assinatura está vazia (NULL ou String vazia).");
            }
        } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
            // Se houver erro de decodificação ou split, retorna erro imediatamente
            System.err.println("Erro ao decodificar Base64 da assinatura: " + e.getMessage());
            return ResponseEntity.badRequest().body("Formato da assinatura Base64 inválido!");
        }
        // O compilador agora garante que imageBytes sempre terá um valor (bytes decodificados, ou null)
        // antes de prosseguir, respeitando a regra 'final'.
        // =========================================================================



        
        Optional<Usuario> usuarioBanco = usuarioRepository.findById(usuarioDto.getId());

        if (!usuarioBanco.isPresent()) {

            System.out.println("======================================================");
            System.out.println("======================================================");
            System.out.println("======================================================");
            System.out.println("Entrou no isPresent");
            System.out.println("======================================================");
            System.out.println("======================================================");
            System.out.println("======================================================");



            return ResponseEntity.notFound().build();
        }

        Usuario usuario = usuarioBanco.get();
        usuario.setNome(usuarioDto.getNome());
        usuario.setEmail(usuarioDto.getEmail());
        usuario.setUser(usuarioDto.getUser());
        usuario.setPassword(usuarioDto.getPassword());
        usuario.setCpf(usuarioDto.getCpf());

        usuario.setAssinatura(imageBytes);


        System.out.println("======================================================");
        System.out.println("======================================================");
        System.out.println("======================================================");
        System.out.println(usuario.toString());
        System.out.println("======================================================");
        System.out.println("======================================================");
        System.out.println("======================================================");





        usuarioRepository.save(usuario);

        if (usuario != null) {
            Map<String, String> response = new HashMap<>();
            response.put("mensagem", "Responsável alterado com sucesso");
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
