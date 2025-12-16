package com.oficina.ejcar.controller;

import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.HashMap;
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

import com.oficina.ejcar.dto.VistoriaDto;
import com.oficina.ejcar.modelo.Servico;
import com.oficina.ejcar.modelo.Usuario;
import com.oficina.ejcar.modelo.Vistoria;
import com.oficina.ejcar.repository.ServicoRepository;
import com.oficina.ejcar.repository.UsuarioRepository;
import com.oficina.ejcar.repository.VistoriaRepository;




@RestController
@CrossOrigin("*")
@RequestMapping( value = "/vistoria")
public class VistoriaController {

    @Autowired
    private VistoriaRepository vistoriaRepository;

    @Autowired
    private ServicoRepository servicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PermissaoUtilController permissaoUtilController;

    
    @PostMapping(value = "/insert")
    public ResponseEntity<?> insert(@RequestBody VistoriaDto vistoriaDto) {

        //String base64Image = vistoriaDto.getImagemBase64().split(",")[1];
        //byte[] imageBytes = Base64.getDecoder().decode(base64Image);

    // =========================================================================
        // 🚨 SOLUÇÃO ROBUSTA: Variável final deve ser atribuída apenas uma vez.
        final byte[] imageBytes;
        
        // Processamento do Base64
        final String base64Full = vistoriaDto.getImagemBase64(); // Tornar final para segurança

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



    Usuario usuarioLogado = usuarioRepository.findByIdUsuario(vistoriaDto.getIdUsuario());

        if( usuarioLogado != null ){
            if(usuarioLogado.getCadVistoria().equals("N")){
                return ResponseEntity.badRequest().body("Você não tem permissão para cadastrar a Vistoria!");
            }
    }

    ResponseEntity<?> erro = permissaoUtilController.verificarPermissao(vistoriaDto.getIdUsuario(),
                                "cadVistoria", "cadastrar a Vistoria");
            if (erro != null) {
                return erro;
            }


    // validação simples com if/else e .trim()
    // if (vistoriaDto.getFluxo() == null || vistoriaDto.getFluxo().equals("")) {
    //     return ResponseEntity.badRequest().body("O fluxo não pode estar em branco!");
    // }
    
    // if (vistoriaDto.getServico() == null || vistoriaDto.getServico().equals("")) {
    //     return ResponseEntity.badRequest().body("O servico não pode estar em branco!");
    // }

    // if (vistoriaDto.isTermo() == false) {
    //     return ResponseEntity.badRequest().body("O termo tem que ser aceito!");
    // }
    
    vistoriaDto.retiraEspacos();

    Servico servico = servicoRepository.findById( vistoriaDto.getServico().getId() )                                    
        .orElseGet( () -> servicoRepository.save(vistoriaDto.getServico().novoServico() ) );

        // System.out.println(vistoriaDto.getImagemBase64().substring(0, 50)); 


    // 3) verfica se a materia existe (pela lógica do seu repositório)
        return  Optional.ofNullable(                              
            
        vistoriaRepository.findByIdVistoria( vistoriaDto.getId() ) )
            
            .map(m -> ResponseEntity.status(HttpStatus.CONFLICT).body(m))
            
            .orElseGet( () -> { 
                
                Vistoria vistoriaNova = vistoriaDto.novaVistoria();

                // 🚨 AJUSTE 2: GRAVAR OS BYTES DA ASSINATURA NO OBJETO VISTORIA
                // Assumindo que Vistoria tem um setter para o campo que armazena a assinatura (ex: setAssinaturaBytes)
                vistoriaNova.setAssinatura(imageBytes); // Mude 'setAssinatura' para o nome correto do seu setter

                vistoriaNova.setServico(servico);
                
                Vistoria vistoriaSalva = vistoriaRepository.save( vistoriaNova );

                URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                        .path("/{id}")
                        .buildAndExpand(vistoriaSalva.getId())
                        .toUri();
                return ResponseEntity.created(uri).body(vistoriaSalva);
                
            } );
        } 


    @GetMapping(value = "/{id}")
    public ResponseEntity<?> buscarId(@PathVariable Long id, @RequestBody VistoriaDto vistoriaDto) {

        Usuario usuarioLogado = usuarioRepository.findByIdUsuario(vistoriaDto.getIdUsuario());

        if( usuarioLogado != null ){
            if(usuarioLogado.getCadVistoria().equals("N")){
                return ResponseEntity.badRequest().body("Você não tem permissão para cadastrar a Vistoria!");
            }
    }

    ResponseEntity<?> erro = permissaoUtilController.verificarPermissao(vistoriaDto.getIdUsuario(),
                                "cadVistoria", "cadastrar a Vistoria");
            if (erro != null) {
                return erro;
            }

       Vistoria vistoriaBanco =  vistoriaRepository.findByIdVistoria(id);
        return ResponseEntity.ok(vistoriaBanco);
    
    }

    
    @DeleteMapping( value = "/{id}")
   public ResponseEntity<?> delete(@PathVariable Long id,  @RequestBody VistoriaDto vistoriaDto) {
    
    Usuario usuarioLogado = usuarioRepository.findByIdUsuario(vistoriaDto.getIdUsuario());

    if( usuarioLogado != null ){
        if(usuarioLogado.getCadVistoria().equals("N")){
            return ResponseEntity.badRequest().body("Você não tem permissão para cadastrar a Vistoria!");
        }
}

    ResponseEntity<?> erro = permissaoUtilController.verificarPermissao(vistoriaDto.getIdUsuario(),
                            "cadVistoria", "cadastrar a Vistoria");
        if (erro != null) {
            return erro;
        } 

       vistoriaRepository.deleteById(id);      
       return ResponseEntity.noContent().build();
   }


    @PutMapping("/{id}")
    public ResponseEntity<Vistoria> atualizarVistoria(@PathVariable Long id, @RequestBody VistoriaDto vistoriaDto) {
        Vistoria vistoria = vistoriaRepository.findById(id).get(); 

        Usuario usuarioLogado = usuarioRepository.findByIdUsuario(vistoriaDto.getIdUsuario());

        vistoria.setStep(vistoriaDto.getStep());
        vistoria.setMacaco(vistoriaDto.getMacaco());
        vistoria.setChaveDeRoda(vistoriaDto.getChaveDeRoda());
        vistoria.setOutro(vistoriaDto.getOutro());
        vistoria.setEquipamentos(vistoriaDto.getEquipamentos());


        ResponseEntity<?> erro = permissaoUtilController.verificarPermissao(vistoriaDto.getIdUsuario(),
                            "cadVistoria", "cadastrar a Vistoria");
        if (erro != null) {
            return (ResponseEntity<Vistoria>) erro;
        }

        vistoriaRepository.save(vistoria);

        return ResponseEntity.ok(vistoria);
    }


    @GetMapping(value = "/termo")
    public ResponseEntity<Vistoria> buscarTermo(@PathVariable Long id) {
       Vistoria vistoriaBanco =  vistoriaRepository.findByIdVistoria(id);
        return ResponseEntity.ok(vistoriaBanco);
    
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


   