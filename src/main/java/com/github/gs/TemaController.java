package com.github.gs;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TemaController {

@GetMapping("/info")
public Map<String, String> getInfo() {
        Map<String, String> response = new HashMap<>();
        response.put("tema", "Modelos de trabalho baseados em impacto social e sustentabilidade");
        response.put("membro1", "Guilherme Luis Engel");
        response.put("descricao", "Modelos de trabalho");
        return response;
    }
}