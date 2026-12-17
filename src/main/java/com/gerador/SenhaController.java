package com.gerador;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/senha")
public class SenhaController {

    @GetMapping
    public SenhaResponse gerar(
            @RequestParam int tamanho,
            @RequestParam(defaultValue = "true") boolean maiusculas,
            @RequestParam(defaultValue = "true") boolean minusculas,
            @RequestParam(defaultValue = "true") boolean numeros,
            @RequestParam(defaultValue = "false") boolean simbolos) {

        if (tamanho < 4 || tamanho > 32) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A senha deve ter de 4 a 32 caracteres.");
        }

        String senhaGerada = GeradorSenha.gerar(tamanho, maiusculas, minusculas, numeros, simbolos);
        return new SenhaResponse(senhaGerada);
    }

    public record SenhaResponse(String senha) {}
}
