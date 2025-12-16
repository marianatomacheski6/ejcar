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

import com.oficina.ejcar.dto.ProdutoDto;
import com.oficina.ejcar.dto.ResponsavelDto;
import com.oficina.ejcar.dto.UsuarioDto;
import com.oficina.ejcar.modelo.Produto;
import com.oficina.ejcar.modelo.Responsavel;
import com.oficina.ejcar.modelo.TipoServico;
import com.oficina.ejcar.modelo.Usuario;
import com.oficina.ejcar.modelo.Veiculo;
import com.oficina.ejcar.repository.ProdutoRepository;
import com.oficina.ejcar.repository.UsuarioRepository;

@RestController
@CrossOrigin("*")
@RequestMapping( value = "/produto" )
public class ProdutoController {
    
    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PermissaoUtilController permissaoUtilController;

    // @PostMapping(value = "/insert")
    // public ResponseEntity<?> insert(@RequestBody ProdutoDto produtoDto) {

    //     Produto produto = produtoDto.novoProduto();
    //     produtoRepository.save(produto);
    //     System.out.println(produto.toString());
    //     URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/id").buildAndExpand(produto.getId()).toUri();
    //     return ResponseEntity.created(uri).body(produto);
    // }

    @PostMapping(value = "/cadproduto")
    public ResponseEntity<?> cadproduto(@RequestBody ProdutoDto produtoDto) {


        System.out.println("===============================================");
        System.out.println("chamou o cadastrar veiculo");
        System.out.println("===============================================");
        System.out.println(produtoDto.toString());
        System.out.println("===============================================");
        System.out.println("===============================================");

        ResponseEntity<?> erro = permissaoUtilController.verificarPermissao(produtoDto.getIdUsuario(),
                            "cadProduto", "cadastrar o Produto");

        if (erro != null) {
            System.out.println("===============================================");
            System.out.println( erro );
            System.out.println("===============================================");
            return erro;
        }
        
        System.out.println("===============================================");
        System.out.println("continuando após erro null");
        System.out.println("===============================================");
        
        return  Optional.ofNullable(                              
                        
            produtoRepository.findByProduto( produtoDto.getNome() ) )           
                        
            .map(m -> ResponseEntity.badRequest().body(m))
                        
            .orElseGet( () -> { 
                            
            Produto produtoNovo = produtoDto.novoProduto();
                           
            Produto produtoSalvo = produtoRepository.save( produtoNovo );

            URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand( produtoSalvo.getId() )
                .toUri();
            return ResponseEntity.created(uri).body( produtoSalvo );
                            
        });        
    }


    // BUSCAR POR NOME
    @PostMapping("/buscarPorNome")
    public ResponseEntity<?> buscarPorNome(@RequestBody ProdutoDto produtoDto) {

        System.out.println("===============================================");
        System.out.println("===============================================");
        System.out.println("===============================================");
        System.out.println(produtoDto.toString());
        System.out.println("===============================================");
        System.out.println("===============================================");
       


        Produto produto = produtoRepository.findByProduto(produtoDto.getNome() );

        if (produto == null) {
            Map<String, String> response = new HashMap<>();
            response.put("mensagem", "Produto não cadastrado");
            return ResponseEntity.badRequest().body(response); // <-- status 400
        }
      
        return ResponseEntity.ok(produto);
    }

    @PostMapping(value = "/deletar")
    public ResponseEntity<?> delete(@RequestBody ProdutoDto produtoDto) {
        System.out.println("===============================================");
        System.out.println("CHAMOU O DELETAR");
        System.out.println("===============================================");
        System.out.println(produtoDto.toString());
        System.out.println("===============================================");
        System.out.println("===============================================");
       

        
        if (!usuarioRepository.existsById(produtoDto.getId())) {
            return ResponseEntity.notFound().build();
        } else {
            produtoRepository.deleteById(produtoDto.getId());
        }

       
        Map<String, String> response = new HashMap<>();
        response.put("mensagem", "Produto deletado com sucesso");
        return ResponseEntity.badRequest().body(response); // <-- status 400       

    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Produto> buscarProdutoPorId(@PathVariable Long id){
        Optional<Produto> produtoBanco = produtoRepository.findById(id);
        return ResponseEntity.ok(produtoBanco.get());
    }

    @GetMapping(value = "/lista")
    public List<Produto> findAll() {
        return produtoRepository.findAll();
    }

    @PostMapping("/alterar")
    public ResponseEntity<?> atualizar(@RequestBody Produto produtoDto){
        
        System.out.println("======================================================");
        System.out.println("======================================================");
        System.out.println("======================================================");
        System.out.println(produtoDto.toString());
        System.out.println("======================================================");
        System.out.println("======================================================");
        System.out.println("======================================================");

        
        Optional<Produto> produtoBanco = produtoRepository.findById(produtoDto.getId());

        if (!produtoBanco.isPresent()) {

            System.out.println("======================================================");
            System.out.println("======================================================");
            System.out.println("======================================================");
            System.out.println("Entrou no isPresent");
            System.out.println("======================================================");
            System.out.println("======================================================");
            System.out.println("======================================================");

            return ResponseEntity.notFound().build();
        }

        Produto produto = produtoBanco.get();
        produto.setNome(produtoDto.getNome());

        System.out.println("======================================================");
        System.out.println("======================================================");
        System.out.println("======================================================");
        System.out.println(produto.toString());
        System.out.println("======================================================");
        System.out.println("======================================================");
        System.out.println("======================================================");

        produtoRepository.save(produto);

        if (produto != null) {
            Map<String, String> response = new HashMap<>();
            response.put("mensagem", "Produto alterado com sucesso");
            return ResponseEntity.badRequest().body(response); // <-- status 400
        }

        return ResponseEntity.ok(produto);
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

