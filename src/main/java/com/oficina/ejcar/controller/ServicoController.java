package com.oficina.ejcar.controller;

import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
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

import com.oficina.ejcar.dto.OrcamentoDto;
import com.oficina.ejcar.dto.ServicoDto;
import com.oficina.ejcar.modelo.Orcamento;
import com.oficina.ejcar.modelo.Produto;
import com.oficina.ejcar.modelo.Servico;
import com.oficina.ejcar.modelo.Usuario;
import com.oficina.ejcar.repository.ServicoRepository;
import com.oficina.ejcar.repository.UsuarioRepository;

@RestController
@CrossOrigin("*")
@RequestMapping( value = "/servico")
public class ServicoController {

    @Autowired
    private ServicoRepository servicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private PermissaoUtilController permissaoUtilController;
    
    @PostMapping(value = "/cadservico")
    public ResponseEntity<?> cadservico(@RequestBody ServicoDto servicoDto) {

        ResponseEntity<?> erro = permissaoUtilController.verificarPermissao(servicoDto.getIdUsuario(),
        "cadServico", "cadastrar o Servico");
        if (erro != null) {
        return erro;
        }

        Servico servicoBanco = servicoRepository.findByServico(servicoDto.getCodigo());

                // 2) se o professor não existe então cria o professor
            
                if (servicoBanco == null) {
        
                    // usa o helper do DTO para criar a entidade (ainda não persistida)
                    servicoBanco = servicoDto.novoServico();
        
                    // salva no banco e recebe o professor com id
                    servicoRepository.save(servicoBanco);
        
                } else {                     
                    Map<String, String> response = new HashMap<>();
                    response.put("mensagem", "Serviço já cadastrado");
                    return ResponseEntity.badRequest().body(response); // <-- status 400
                }
                
        

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                                            .path("/id")
                                            .buildAndExpand(servicoBanco.getId())
                                            .toUri();

        return ResponseEntity.created(uri).body(servicoBanco);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        servicoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Servico> buscarServicoPorId(@PathVariable Long id){
        Optional<Servico> servicoBanco = servicoRepository.findById(id);
        return ResponseEntity.ok(servicoBanco.get());
    }

    @GetMapping(value = "/listarServico")
    public List<Servico> findAll() {
        return servicoRepository.findAll();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Servico> atualizarServico(@PathVariable Long id, @RequestBody Servico servicoDto){
        Servico servico = servicoRepository.findById(id).get();

        servico.setFuncionario(servicoDto.getFuncionario());
        servico.setData(servicoDto.getData());
        
        
        servico.setServicoRealizado(servicoDto.getServicoRealizado());
     

        servicoRepository.save(servico);
        return ResponseEntity.ok(servico);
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
