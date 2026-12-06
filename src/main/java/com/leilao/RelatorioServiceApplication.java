package com.leilao;

import com.leilao.common.EventoDTO;

import org.springframework.aot.hint.annotation.RegisterReflectionForBinding;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@RegisterReflectionForBinding(EventoDTO.class)
public class RelatorioServiceApplication {

    public static void main(String[] args) {

        SpringApplication.run(
                RelatorioServiceApplication.class,
                args
        );
    }
}