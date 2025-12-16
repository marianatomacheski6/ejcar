package com.oficina.ejcar.controller;

import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.CrossOrigin;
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

import com.oficina.ejcar.dto.ResponsavelDto;
import com.oficina.ejcar.dto.VeiculoDto;
import com.oficina.ejcar.modelo.Responsavel;
import com.oficina.ejcar.modelo.Usuario;
import com.oficina.ejcar.modelo.Veiculo;
import com.oficina.ejcar.repository.ResponsavelRepository;
import com.oficina.ejcar.repository.UsuarioRepository;
import com.oficina.ejcar.repository.VeiculoRepository;

import jakarta.validation.Valid;

@RestController
@CrossOrigin("*")
@RequestMapping(value = "/responsavel")
public class ResponsavelController {

    @Autowired
    private ResponsavelRepository responsavelRepository;

    @Autowired
    private VeiculoRepository veiculoRepository;

    @Autowired
    private PermissaoUtilController permissaoUtilController;


    @GetMapping( value =  "/listaresponsavel")
    public List<Responsavel> listaTodos(){
        return responsavelRepository.findAll();
    }

    @GetMapping( value = "/consultapornome/{nome}" )
    public ResponseEntity <Responsavel> buscarpornome(@PathVariable String nome ) {
        Responsavel responsavelBanco =  responsavelRepository.findByNome(nome);
        return ResponseEntity.ok(responsavelBanco);
    }

    @PostMapping( value = "/{id}" )
    public ResponseEntity <?> buscarresponsavel(@PathVariable Long id,  @RequestBody ResponsavelDto responsavelDto) {

        ResponseEntity<?> erro = permissaoUtilController.verificarPermissao(responsavelDto.getIdUsuario(),
        "cadResponsavel", "cadastrar o Responsável");
        if (erro != null) {
            return erro;
        }

        Responsavel professorBanco =  responsavelRepository.findByResponsavelId(id);
        return ResponseEntity.ok(professorBanco);
    }

    @DeleteMapping(value =  "/{id}") //Método de delete 
    public ResponseEntity<Void> delete( @PathVariable Long id){
        responsavelRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

     @PutMapping("/{id}")
    public ResponseEntity<Responsavel> atualizarResponsavel(@PathVariable Long id, @RequestBody Responsavel responsavelAtualizado) {
        Responsavel responsavel = responsavelRepository.findById(id).get(); 

        responsavel.setNome(responsavelAtualizado.getNome());
        responsavel.setTelefone(responsavelAtualizado.getTelefone());
        responsavel.setEndereco(responsavelAtualizado.getEndereco());
        responsavel.setCep(responsavelAtualizado.getCep());
        responsavel.setCpf(responsavelAtualizado.getCpf());


        responsavelRepository.save(responsavel);

        return ResponseEntity.ok(responsavel);
    }

    @PostMapping(value = "/cadresp")
    public ResponseEntity<?> cadresp( @Valid  @RequestBody ResponsavelDto responsavelDto) {


        System.out.println("==============================================");
        System.out.println("==============================================");
        System.out.println("==============================================");
        System.out.println(responsavelDto.toString());
        System.out.println("==============================================");
        System.out.println("==============================================");
        System.out.println("==============================================");

        ResponseEntity<?> erro = permissaoUtilController.verificarPermissao(responsavelDto.getIdUsuario(),
        "cadResponsavel", "cadastrar o Responsável");
        if (erro != null) {
            return erro;
        }

   // 2) se o veiculo não existe então cria o veiculo
    Veiculo veiculo = veiculoRepository.findById( responsavelDto.getVeiculoDto().getId() )                                    
                    .orElseGet( () -> veiculoRepository.save(responsavelDto.getVeiculoDto().novoVeiculo() ));

    // 3) verfica se o responsavel existe (pela lógica do seu repositório)
        return  Optional.ofNullable(                              
                        
                        responsavelRepository.findByNome( responsavelDto.getNome() ) )
                        
                        .map(m -> ResponseEntity.badRequest().body(m))
                        
                        .orElseGet( () -> { 
                            
                            Responsavel responsavelNovo = responsavelDto.novoResponsavel();

                            responsavelNovo.setVeiculo(veiculo);
                            
                            Responsavel responsaveSalvo = responsavelRepository.save( responsavelNovo );

                            URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                                    .path("/{id}")
                                    .buildAndExpand(responsaveSalvo.getId())
                                    .toUri();
                            return ResponseEntity.created(uri).body(responsaveSalvo);      
                        });                     

     }

     @GetMapping( value = "/responsavelveiculo" )
    public ResponseEntity <Responsavel> responsavelveiculo(@RequestBody VeiculoDto veiculoDto ) {
        Responsavel responsavelBanco =  responsavelRepository.findByResponsavel(veiculoDto.getId());
        return ResponseEntity.ok(responsavelBanco);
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
