package com.oficina.ejcar.controller;

import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.Map;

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


import com.oficina.ejcar.dto.VeiculoDto;
import com.oficina.ejcar.modelo.Responsavel;
import com.oficina.ejcar.modelo.Seguro;
import com.oficina.ejcar.modelo.Usuario;
import com.oficina.ejcar.modelo.Veiculo;
import com.oficina.ejcar.repository.VeiculoRepository;

import jakarta.validation.Valid;

import com.oficina.ejcar.repository.SeguroRepository;
import com.oficina.ejcar.repository.UsuarioRepository;

@RestController
@CrossOrigin("*")
@RequestMapping(value = "/veiculo") 
public class VeiculoController {

    @Autowired
    private VeiculoRepository veiculoRepository;

    @Autowired
    private SeguroRepository seguroRepository;


    @Autowired
    private PermissaoUtilController permissaoUtilController;

    @GetMapping(value = "/lista")
    public List<Veiculo> findAll() {
        return veiculoRepository.findAll();
    }

    @PostMapping( value = "/placa" )
    public ResponseEntity <?> placa(@RequestBody VeiculoDto veiculoDto ) {

        ResponseEntity<?> erro = permissaoUtilController.verificarPermissao(veiculoDto.getIdUsuario(),
        "cadVeiculo", "buscar o Veiculo");

        if (erro != null) {
            return erro;
        }

        Veiculo veiculoBanco =  veiculoRepository.findByPlaca(veiculoDto.getPlaca());
       
        System.out.println("===============================================");
        System.out.println("===============================================");
        System.out.println("===============================================");
        System.out.println(veiculoDto.toString());
        System.out.println("===============================================");
        System.out.println("===============================================");
       

        if (veiculoBanco == null) {
            Map<String, String> response = new HashMap<>();
            response.put("mensagem", "Veículo não cadastrado");
            return ResponseEntity.badRequest().body(response); // <-- status 400
        }
      
        return ResponseEntity.ok(veiculoBanco);

    }

    @GetMapping( value = "/{id}" )
    public ResponseEntity <Veiculo> buscarveiculo(@PathVariable Long id) {
        Optional<Veiculo> veiculoBanco =  veiculoRepository.findById(id);
        return ResponseEntity.ok(veiculoBanco.get());
    }

    @PostMapping(value =  "/deletar") //Método de delete 
    public ResponseEntity<?> delete(@RequestBody VeiculoDto veiculoDto) {

        
        ResponseEntity<?> erro = permissaoUtilController.verificarPermissao(veiculoDto.getIdUsuario(),
                            "cadVeiculo", "deletar o Veiculo");
        if (erro != null) {
            return erro;
        }

         System.out.println("===============================================");
        System.out.println("===============================================");
        System.out.println("===============================================");
        System.out.println(veiculoDto.toString());
        System.out.println("===============================================");
        System.out.println("===============================================");
       
        
        if (!veiculoRepository.existsById(veiculoDto.getId())) {
            return ResponseEntity.notFound().build();
        } else {
            veiculoRepository.deleteById(veiculoDto.getId());
        }

       
        Map<String, String> response = new HashMap<>();
        response.put("mensagem", "Veículo deletado com sucesso");
        return ResponseEntity.badRequest().body(response); // <-- status 400       
    }
    

    @PostMapping("/atualizar")
    public ResponseEntity<?> atualizar(@RequestBody VeiculoDto veiculoDto) {
        Optional<Veiculo> veiculoOptional = veiculoRepository.findById(veiculoDto.getId());

        if (!veiculoOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        Veiculo veiculo = veiculoOptional.get();

        veiculo.setModelo(veiculoDto.getModelo());
        veiculo.setAno(veiculoDto.getAno());
        veiculo.setChassi(veiculoDto.getAno());
        veiculo.setCor(veiculoDto.getCor());
        veiculo.setPlaca(veiculoDto.getPlaca());
        veiculo.setSeguro(veiculoDto.getSeguroDto().novoSeguro());

       
        veiculoRepository.save(veiculo);

        if (veiculo != null) {
            Map<String, String> response = new HashMap<>();
            response.put("mensagem", "Veículo alterado com sucesso");
            return ResponseEntity.badRequest().body(response); // <-- status 400
        }

        return ResponseEntity.ok(veiculo);
    }

    @PostMapping(value = "/cadveiculo")
    public ResponseEntity<?> cadveiculo( @Valid @RequestBody VeiculoDto veiculoDto) {

        System.out.println("===============================================");
        System.out.println("chamou o cadastrar veiculo");
        System.out.println("===============================================");
        System.out.println(veiculoDto.toString());
        System.out.println("===============================================");
        System.out.println("===============================================");


        ResponseEntity<?> erro = permissaoUtilController.verificarPermissao(veiculoDto.getIdUsuario(),
                            "cadVeiculo", "cadastrar o Veiculo");

                         
        if (erro != null) {
            System.out.println("===============================================");
            System.out.println( erro );
            System.out.println("===============================================");
            return erro;
        }
        
        System.out.println("===============================================");
        System.out.println("continuando após erro null");
        System.out.println("===============================================");
      
        // 2) se o veiculo não existe então cria o veiculo
        Seguro seguro = seguroRepository.findByNome( veiculoDto.getSeguroDto().getNome() )                                    
                        .orElseGet( () -> seguroRepository.save(veiculoDto.getSeguroDto().novoSeguro() ));

        System.out.println("Passou da seguradora");

        // 3) verfica se o veiculo existe (pela lógica do seu repositório)
        return  Optional.ofNullable(                              
                        
            veiculoRepository.findByPlaca( veiculoDto.getPlaca() ) )           
                        
            .map(m -> ResponseEntity.badRequest().body(m))
                        
            .orElseGet( () -> { 
                            
            Veiculo veiculoNovo = veiculoDto.novoVeiculo();

            veiculoNovo.setSeguro(seguro);
                            
            Veiculo veiculoSalvo = veiculoRepository.save( veiculoNovo );

            URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(veiculoSalvo.getId())
                .toUri();
            return ResponseEntity.created(uri).body(veiculoSalvo);
                            
        });        

        //veiculoDto.retiraEspacos();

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
