package com.senac.correios.controller;

import com.senac.correios.dto.EnderecoResponse;
import com.senac.correios.service.CorreiosService; // 1. Importa o Service
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cep")
public class CorreiosController {

    @Autowired
    CorreiosService correiosService;

    @GetMapping("/{cep}")
    @CrossOrigin(origins = "*")
    public ResponseEntity<EnderecoResponse> getEnderecoPorCep(@PathVariable("cep") String cep){
        EnderecoResponse endereco = correiosService.buscarEnderecoPorCep(cep);

        return ResponseEntity.ok(endereco);
    }
}