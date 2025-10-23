package com.senac.correios.interfac;

import com.senac.correios.CorreiosApplication;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Component
@FeignClient(name = "correios", url = "localhost:8080", path = "/listar")
public interface ProjetoFeignClient {
    @GetMapping(value = "/{id}")
    public ResponseEntity<CorreiosApplication> findById(@PathVariable Integer id);
}
