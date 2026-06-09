package br.unipar.frameworks.controller;

import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/debug")
@Profile("dev")  // Carregado apenas no perfil de desenvolvimento
public class DebugController {

    @GetMapping("/config")
    public Map<String, String> config() {
        return Map.of(
                "database", "H2 em memória",
                "h2Console", "/h2-console",
                "profile", "lab",
                "warning", "Endpoint disponível apenas em DEV"
        );
    }

    @GetMapping("/error-example")
    public String errorExample() {
        throw new RuntimeException("Erro interno simulado (apenas DEV)");
    }
}