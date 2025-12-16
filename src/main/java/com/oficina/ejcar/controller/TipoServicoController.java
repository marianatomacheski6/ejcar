package com.oficina.ejcar.controller;

import java.net.URI;
import java.util.HashMap;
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

import com.oficina.ejcar.dto.ServicoDto;
import com.oficina.ejcar.dto.TipoServicoDto;
import com.oficina.ejcar.modelo.Produto;
import com.oficina.ejcar.modelo.Servico;
import com.oficina.ejcar.modelo.TipoServico;
import com.oficina.ejcar.modelo.Usuario;
import com.oficina.ejcar.repository.TipoServicoRepository;
import com.oficina.ejcar.repository.UsuarioRepository;


@RestController
@CrossOrigin("*")
@RequestMapping( value = "/tipo_servico")
public class TipoServicoController {

    @Autowired
    private TipoServicoRepository tipoServicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PermissaoUtilController permissaoUtilController;

    @PostMapping(value = "/cadtiposervico")
    public ResponseEntity<?> cadtiposervico(@PathVariable Long idUsuario,  @RequestBody TipoServicoDto tipoServicoDto) {

        ResponseEntity<?> erro = permissaoUtilController.verificarPermissao(tipoServicoDto.getIdUsuario(),
        "cadTipoServico", "cadastrar o Tipo Servico");
        if (erro != null) {
        return erro;
        }

        TipoServico tipoServicoBanco = tipoServicoRepository.findByModalidadeServico(tipoServicoDto.getModalidadeServico());

                // 2) se o professor não existe então cria o professor
            
                if (tipoServicoBanco == null) {
        
                    // usa o helper do DTO para criar a entidade (ainda não persistida)
                    tipoServicoBanco = tipoServicoDto.novoTipoServico();
        
                    // salva no banco e recebe o professor com id
                    tipoServicoRepository.save(tipoServicoBanco);
        
                } else {
                    System.out.println("Já está cadastrado");
                }
                
        

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                                            .path("/id")
                                            .buildAndExpand(tipoServicoBanco.getId())
                                            .toUri();

        return ResponseEntity.created(uri).body(tipoServicoBanco);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        tipoServicoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<TipoServico> buscarTipoServicoPorId(@PathVariable Long id){
        Optional<TipoServico> tipoServicoBanco = tipoServicoRepository.findById(id);
        return ResponseEntity.ok(tipoServicoBanco.get());
    }

    @PutMapping("/{id}")
    public ResponseEntity<TipoServico> atualizarTipoServico(@PathVariable Long id, @RequestBody TipoServico tipoServicoDto){
        TipoServico tipoServico = tipoServicoRepository.findById(id).get();

        tipoServico.setModalidadeServico(tipoServicoDto.getModalidadeServico());

        tipoServicoRepository.save(tipoServico);
        return ResponseEntity.ok(tipoServico);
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