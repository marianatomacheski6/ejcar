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

import com.oficina.ejcar.dto.AgendaDto;
import com.oficina.ejcar.modelo.Agenda;
import com.oficina.ejcar.modelo.Seguro;
import com.oficina.ejcar.modelo.Usuario;
import com.oficina.ejcar.modelo.Veiculo;
import com.oficina.ejcar.repository.AgendaRepository;
import com.oficina.ejcar.repository.UsuarioRepository;
import com.oficina.ejcar.repository.VeiculoRepository;

import jakarta.validation.Valid;

    
@RestController
@CrossOrigin("*")
@RequestMapping(value = "/agenda") 
public class AgendaController {

    @Autowired
    private AgendaRepository agendaRepository;

    // @Autowired
    // private UsuarioRepository usuarioRepository;

    @Autowired
    private VeiculoRepository veiculoRepository;

    @Autowired
    private PermissaoUtilController permissaoUtilController;

    @GetMapping( value =  "/agenda")
    public List<Agenda> agendarTodos(){
        return agendaRepository.findAll();
    }


    @PostMapping(value = "/cadagenda")
    public ResponseEntity<?> cadagenda(@Valid @RequestBody AgendaDto agendaDto) {

        ResponseEntity<?> erro = permissaoUtilController.verificarPermissao(agendaDto.getIdUsuario(),
        "cadAgenda", "cadastrar Agenda");
            if (erro != null) {
            return erro;
        }


        // 2) se o veiculo não existe então cria o veiculo
        Veiculo veiculo = veiculoRepository.findById( agendaDto.getVeiculoDto().getId() )                                    
                        .orElseGet( () -> veiculoRepository.save( agendaDto.getVeiculoDto().novoVeiculo() ));

        System.out.println("Passou do veiculo");

        // 3) verfica se o veiculo existe (pela lógica do seu repositório)
        return  Optional.ofNullable(                              
                        
            agendaRepository.findByAgendaVeiculo( agendaDto.getDataEntrada(), agendaDto.getVeiculoDto().getId() ) )           
                        
            .map(m -> ResponseEntity.badRequest().body(m))
                        
            .orElseGet( () -> { 
                            
            Agenda agendaNova = agendaDto.novaAgenda();

            agendaNova.setVeiculo(veiculo);
                            
            Agenda agendaSalva = agendaRepository.save( agendaNova );

            URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(agendaSalva.getId())
                .toUri();
            return ResponseEntity.created(uri).body(agendaSalva);
                            
        });        
    }

    
    @DeleteMapping( value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { 
        agendaRepository.deleteById(id);      
       return ResponseEntity.noContent().build();
   }

     @PutMapping("/{id}")
    public ResponseEntity<Agenda> atualizarResponsavel(@PathVariable Long id, @RequestBody Agenda agendaAtualizada) {
        Agenda agenda = agendaRepository.findById(id).get(); 

        agenda.setDataEntrada(agendaAtualizada.getDataEntrada());
        agenda.setDataSaida(agendaAtualizada.getDataSaida());
        agenda.setHorarioEntrada(agendaAtualizada.getHorarioEntrada());
        agenda.setHorarioSaida(agendaAtualizada.getHorarioSaida());

        agendaRepository.save(agenda);

        return ResponseEntity.ok(agenda);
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