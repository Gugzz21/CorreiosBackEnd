package com.senac.correios.interfac;

import com.senac.correios.dto.EnderecoResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Component
@FeignClient(name = "viacep", url = "https://viacep.com.br/ws")
public interface ViaCepClient {
    @GetMapping(value = "/{cep}/json/")
    public ResponseEntity<EnderecoResponse> findByCep(@PathVariable("cep") String cep);
}