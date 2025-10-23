package com.senac.correios.service;

import com.senac.correios.CorreiosApplication;
import com.senac.correios.interfac.ProjetoFeignClient;
import org.springframework.stereotype.Service;

@Service
public class CorreiosService {

    private ProjetoFeignClient projetoFeignClient;

    public CorreiosService(ProjetoFeignClient projetoFeignClient){
        this.projetoFeignClient = projetoFeignClient;
    }

    CorreiosApplication projeto = projetoFeignClient.findById(id).getBody();
}
