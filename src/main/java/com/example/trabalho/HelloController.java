package com.example.trabalho;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/myapp")
    public String home() {
        return "Testando primeira versão.";
    }
}
