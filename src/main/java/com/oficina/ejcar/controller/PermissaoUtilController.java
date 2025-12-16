package com.oficina.ejcar.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import com.oficina.ejcar.modelo.Usuario;
import com.oficina.ejcar.repository.UsuarioRepository;

@Component
public class PermissaoUtilController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public ResponseEntity<?> verificarPermissao(Long idUsuario, String campoPermissao, String acao) {

        Usuario usuario = usuarioRepository.findByIdUsuario(idUsuario);

        if (usuario == null) {
            return ResponseEntity.badRequest().body("Usuário não encontrado!");
        }

        // Verificação manual, sem reflection
        switch (campoPermissao) {
            case "cadResponsavel":
                if (!"S".equalsIgnoreCase(usuario.getCadResponsavel())) {
                    Map<String, String> response = new HashMap<>();
                    response.put("mensagem", "Você não tem permissão para " + acao + "!");
                    return ResponseEntity.badRequest().body(response); // <-- status 400
                    //return ResponseEntity.badRequest().body("Você não tem permissão para " + acao + "!");
                }
                break;

            case "cadVeiculo":
                if (!"S".equalsIgnoreCase(usuario.getCadVeiculo())) {
                    Map<String, String> response = new HashMap<>();
                    response.put("mensagem", "Você não tem permissão para " + acao + "!");
                    return ResponseEntity.badRequest().body(response); // <-- status 400                   
                }
                break;

            case "cadOrcamento":
                if (!"S".equalsIgnoreCase(usuario.getCadOrcamento())) {
                    Map<String, String> response = new HashMap<>();
                    response.put("mensagem", "Você não tem permissão para " + acao + "!");
                    return ResponseEntity.badRequest().body(response); // <-- status 400    
                }
                break;

            case "cadSeguro":
                if (!"S".equalsIgnoreCase(usuario.getCadSeguro())) {
                    Map<String, String> response = new HashMap<>();
                    response.put("mensagem", "Você não tem permissão para " + acao + "!");
                    return ResponseEntity.badRequest().body(response); // <-- status 400
                }
                break;

            case "cadAgenda":
                if (!"S".equalsIgnoreCase(usuario.getCadAgenda())) {
                    Map<String, String> response = new HashMap<>();
                    response.put("mensagem", "Você não tem permissão para " + acao + "!");
                    return ResponseEntity.badRequest().body(response); // <-- status 400
                }
                break;

            case "cadServico":
                if (!"S".equalsIgnoreCase(usuario.getCadServico())) {
                    Map<String, String> response = new HashMap<>();
                    response.put("mensagem", "Você não tem permissão para " + acao + "!");
                    return ResponseEntity.badRequest().body(response); // <-- status 400
                }
                break;

            case "cadVistoria":
                if (!"S".equalsIgnoreCase(usuario.getCadVistoria())) {
                    Map<String, String> response = new HashMap<>();
                    response.put("mensagem", "Você não tem permissão para " + acao + "!");
                    return ResponseEntity.badRequest().body(response); // <-- status 400
                }
                break;

            case "cadProduto":
                if (!"S".equalsIgnoreCase(usuario.getCadProduto())) {
                    Map<String, String> response = new HashMap<>();
                    response.put("mensagem", "Você não tem permissão para " + acao + "!");
                    return ResponseEntity.badRequest().body(response); // <-- status 400
                }
                break;

            case "cadTipoServico":
                if (!"S".equalsIgnoreCase(usuario.getCadTipoServico())) {
                    Map<String, String> response = new HashMap<>();
                    response.put("mensagem", "Você não tem permissão para " + acao + "!");
                    return ResponseEntity.badRequest().body(response); // <-- status 400
                }
                break;

            default:
                    Map<String, String> response = new HashMap<>();
                    response.put("mensagem", "Tipo de permissão inválido!");
                    return ResponseEntity.badRequest().body(response); // <-- status 400                
        }

        // Se passou por todos os testes, tem permissão
        return null;
    }
}
