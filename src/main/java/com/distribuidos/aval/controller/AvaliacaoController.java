package com.distribuidos.aval.controller;

import com.distribuidos.aval.entity.Avaliacao;
import com.distribuidos.aval.service.AvaliacaoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/avaliacoes")
public class AvaliacaoController {

    private final AvaliacaoService avaliacaoService;

    public AvaliacaoController(AvaliacaoService avaliacaoService) {
        this.avaliacaoService = avaliacaoService;
    }

    // GET /avaliacoes/user/{userId}
    @GetMapping("/user/{userId}")
    public List<Avaliacao> listarPorUsuario(@PathVariable Long userId) {
        return avaliacaoService.listarPorUsuario(userId);
    }
}