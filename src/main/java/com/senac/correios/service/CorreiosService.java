package com.senac.correios.service;

import com.senac.correios.dto.EnderecoResponse; // 1. Importa o DTO correto
import com.senac.correios.interfac.ViaCepClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class CorreiosService {

    @Autowired
    private ViaCepClient viaCepClient;
    public EnderecoResponse buscarEnderecoPorCep(String cep) {
        ResponseEntity<EnderecoResponse> response = viaCepClient.findByCep(cep);

        return response.getBody();
    }
}