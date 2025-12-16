// package com.oficina.ejcar.controller;

// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.CrossOrigin;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;
// import org.springframework.web.client.RestTemplate;

// import com.oficina.ejcar.dto.CepDto;

// @RestController
// @RequestMapping("/cep")
// @CrossOrigin("*")
// public class CepController {
    

//     @GetMapping("/{cep}")
//     public ResponseEntity<?> buscarCep(@PathVariable String cep) {
//         try {
//             // Remove qualquer caractere não numérico
//             String cepLimpo = cep.replaceAll("\\D", "");

//             // URL da BrasilAPI (pode usar também ViaCEP se quiser)
//             String url = "https://brasilapi.com.br/api/cep/v1/" + cepLimpo;

//             RestTemplate restTemplate = new RestTemplate();

//             // Faz a requisição e mapeia automaticamente para o CepDto
//             CepDto cepDto = restTemplate.getForObject(url, CepDto.class);

//             return ResponseEntity.ok(cepDto);

//         } catch (Exception e) {
//             return ResponseEntity.badRequest().body("Erro ao consultar o CEP: " + e.getMessage());
//         }
//     }
// }

