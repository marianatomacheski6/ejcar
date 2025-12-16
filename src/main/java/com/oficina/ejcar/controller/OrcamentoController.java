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

import com.oficina.ejcar.dto.OrcamentoDto;
import com.oficina.ejcar.dto.ResponsavelDto;
import com.oficina.ejcar.dto.VeiculoDto;
import com.oficina.ejcar.modelo.Orcamento;
import com.oficina.ejcar.modelo.Produto;
import com.oficina.ejcar.modelo.Responsavel;
import com.oficina.ejcar.modelo.Seguro;
import com.oficina.ejcar.modelo.Servico;
import com.oficina.ejcar.modelo.Usuario;
import com.oficina.ejcar.modelo.Veiculo;
import com.oficina.ejcar.repository.OrcamentoRepository;
import com.oficina.ejcar.repository.ProdutoRepository;
import com.oficina.ejcar.repository.ServicoRepository;
import com.oficina.ejcar.repository.UsuarioRepository;
import com.oficina.ejcar.repository.VeiculoRepository;

import jakarta.validation.Valid;

@RestController
@CrossOrigin("*")
@RequestMapping( value = "/orcamento")
public class OrcamentoController {

    @Autowired
    private OrcamentoRepository orcamentoRepository;

    @Autowired
    private VeiculoRepository veiculoRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private ServicoRepository servicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PermissaoUtilController permissaoUtilController;

    // @PostMapping(value = "/insert")
    // public ResponseEntity<?> insert(@RequestBody OrcamentoDto orcamentoDto) {

    //     Orcamento orcamento = orcamentoDto.novoOrcamento();
    //     orcamentoRepository.save(orcamento);
    //     System.out.println(orcamento.toString());
    //     URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/id").buildAndExpand(orcamento.getId()).toUri();
    //     return ResponseEntity.created(uri).body(orcamento);
    // }

    @PostMapping(value = "/cadorcamento")
    public ResponseEntity<?> cadorca(@RequestBody OrcamentoDto orcamentoDto) {

        
        ResponseEntity<?> erro = permissaoUtilController.verificarPermissao(orcamentoDto.getIdUsuario(),
                                "cadOrcamento", "cadastrar o Orcamento");
            if (erro != null) {
                return erro;
            }

            Veiculo veiculo = veiculoRepository.findById( orcamentoDto.getVeiculoDto().getId() )                                   
                        .orElseGet( () -> veiculoRepository.save(orcamentoDto.getVeiculoDto().novoVeiculo() ));

            Produto produto = produtoRepository.findById( orcamentoDto.getProdutoDto().getId() )                                   
                        .orElseGet( () -> produtoRepository.save(orcamentoDto.getProdutoDto().novoProduto() ));

            Servico servico = servicoRepository.findById( orcamentoDto.getServicoDto().getId() )                                   
                        .orElseGet( () -> servicoRepository.save(orcamentoDto.getServicoDto().novoServico() ));
                        

        Orcamento orcamentoBanco = orcamentoRepository.findByCodigoOrcamento(orcamentoDto.getCodigoOrcamento());

                // 2) se o professor não existe então cria o professor
            
                if (orcamentoBanco == null) {
        
                    // usa o helper do DTO para criar a entidade (ainda não persistida)
                    orcamentoBanco = orcamentoDto.novoOrcamento();

                    orcamentoBanco.setVeiculo(veiculo);
        
                    // salva no banco e recebe o professor com id
                    orcamentoRepository.save(orcamentoBanco);
        
                } else {
                    System.out.println("Já está cadastrado");
                }
                
        

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                                            .path("/id")
                                            .buildAndExpand(orcamentoBanco.getId())
                                            .toUri();

        return ResponseEntity.created(uri).body(orcamentoBanco);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id, @RequestBody OrcamentoDto orcamentoDto) {

        ResponseEntity<?> erro = permissaoUtilController.verificarPermissao(orcamentoDto.getIdUsuario(),
                                "cadOrcamento", "Deletar o Orcamento");
            if (erro != null) {
                return erro;
            }

            // Verifica se o Orcamento existe
        if (!orcamentoRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Orcamento não encontrado para exclusão.");
        }


        orcamentoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Orcamento> buscarOrcamentoPorId(@PathVariable Long id){
        Optional<Orcamento> orcamentoBanco = orcamentoRepository.findById(id);
        return ResponseEntity.ok(orcamentoBanco.get());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizarOrcamento(@PathVariable Long id, @RequestBody OrcamentoDto orcamentoDto){

        ResponseEntity<?> erro = permissaoUtilController.verificarPermissao(orcamentoDto.getIdUsuario(),
                                "cadOrcamento", "Atualizar o Orcamento");
            if (erro != null) {
                return erro;
            }


        Orcamento orcamento = orcamentoRepository.findById(id).get();

        orcamento.setMaoDeObra(orcamentoDto.getMaoDeObra());

        orcamentoRepository.save(orcamento);
        return ResponseEntity.ok(orcamento);
    }

    @GetMapping(value = "/tabelaOrcamento")
    public List<Orcamento> listarProdutos() {
        return orcamentoRepository.findAll();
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
