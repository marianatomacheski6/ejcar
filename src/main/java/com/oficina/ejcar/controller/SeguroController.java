package com.oficina.ejcar.controller;

import java.net.URI;
import java.util.HashMap;
import java.util.Optional;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.oficina.ejcar.dto.SeguroDto;
import com.oficina.ejcar.modelo.Seguro;
import com.oficina.ejcar.modelo.Usuario;
import com.oficina.ejcar.repository.SeguroRepository;
import com.oficina.ejcar.repository.UsuarioRepository;



@RestController
@RequestMapping(value = "/seguro")
public class SeguroController {
    
    @Autowired
    private SeguroRepository seguroRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PermissaoUtilController permissaoUtilController;

    // @GetMapping( value = "/consultapornome/{nome}" )
    // public ResponseEntity <Seguro> buscarpornome(@PathVariable String nome ) {
    //     Seguro seguroBanco =  seguroRepository.findByNome(nome);
    //     return ResponseEntity.ok(seguroBanco);
    // }

    @GetMapping( value = "/{id}" )
    public ResponseEntity <Seguro> buscarresponsavel(@PathVariable Long id) {
        Optional<Seguro> seguroBanco =  seguroRepository.findById(id);
        return ResponseEntity.ok(seguroBanco.get());
    }

    @DeleteMapping(value =  "/{id}") //Método de delete 
    public ResponseEntity<Void> delete( @PathVariable Long id){
        seguroRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Seguro> atualizarSeguro(@PathVariable Long id, @RequestBody Seguro seguroAtualizado) {
        Seguro seguro = seguroRepository.findById(id).get(); 

        seguro.setNome(seguroAtualizado.getNome());
        seguro.setTelefone(seguroAtualizado.getTelefone());

        seguroRepository.save(seguro);

        return ResponseEntity.ok(seguro);
    }

    // @PostMapping(value = "/cadseguro")
    // public ResponseEntity<?> cadseguro( @RequestBody SeguroDto seguroDto) {

    //     ResponseEntity<?> erro = permissaoUtilController.verificarPermissao(seguroDto.getIdUsuario(),
    //                         "cadSeguro", "cadastrar o Seguro");
    //     if (erro != null) {
    //         return erro;
    //     }
        
    //     // Usuario usuarioLogado = usuarioRepository.findByIdUsuario(idUsuario);

    //     // if( usuarioLogado != null ){
    //     //     if(usuarioLogado.getCadSeguro().equals("N")){
    //     //         return ResponseEntity.badRequest().body("Você não tem permissão para cadastrar o Seguro!");
    //     //     }
    //     // }
        

    //     if (seguroDto.getNome() == null || seguroDto.getNome().equals("")) {
    //         return ResponseEntity.badRequest().body("O nome não pode estar em branco!");
    //     }
        
    //     if (seguroDto.getTelefone() == null || seguroDto.getTelefone().equals("")) {
    //         return ResponseEntity.badRequest().body("O telefone não pode estar em branco!");
    //     }

    //     seguroDto.retiraEspaco();

    //     Seguro seguroBanco = seguroRepository.findByNome(seguroDto.getNome());

    //             // 2) se o professor não existe então cria o professor
            
    //             if (seguroBanco == null) {
        
    //                 // usa o helper do DTO para criar a entidade (ainda não persistida)
    //                 seguroBanco = seguroDto.novoSeguro();
        
    //                 // salva no banco e recebe o professor com id
    //                 seguroRepository.save(seguroBanco);
        
    //             } else {
    //                 System.out.println("Já está cadastrado");
    //             }

    //     URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
    //                                         .path("/id")
    //                                         .buildAndExpand(seguroBanco.getId())
    //                                         .toUri();

    //     return ResponseEntity.created(uri).body(seguroBanco);
 
    // }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> erros = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            erros.put(error.getField(), error.getDefaultMessage());
        });
        return ResponseEntity.badRequest().body(erros);
    }
}
