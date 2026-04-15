package br.com.amy.exercs_spring_boot.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/primeiro")
public class PrimeiroController {

    @GetMapping
    public String olaMundo() {
        return "Olá Mundo!";
    }

    @GetMapping("/bom-dia")
    public String bomDia() {
        return "Bom dia!!!!";
    }

    @GetMapping("dia-de-hoje")
    public String queDiaEhHoje() {
        return "Hoje é: " + LocalDateTime.now();
    }
}
