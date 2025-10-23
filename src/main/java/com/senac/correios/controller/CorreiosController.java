package com.senac.correios.controller;

import com.senac.correios.CorreiosApplication;
import com.senac.correios.interfac.ProjetoFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping()
public class CorreiosController {

    @Autowired
    ProjetoFeignClient projetoFeignClient;

    @GetMapping()
    @CrossOrigin(origins = "*")
    public ResponseEntity<CorreiosApplication> listarLugares(){
        return ResponseEntity.ok(projetoFeignClient.findById(1).getBody());
    }
}
