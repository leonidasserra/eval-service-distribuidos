package com.distribuidos.aval.controller;

import com.distribuidos.aval.entity.Avaliacao;
import com.distribuidos.aval.entity.Restaurante;
import com.distribuidos.aval.service.AvaliacaoService;
import com.distribuidos.aval.service.RestauranteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/restaurantes") // Define o prefixo base
public class RestauranteController {

    private final RestauranteService restauranteService;
    private final AvaliacaoService avaliacaoService;

    public RestauranteController(RestauranteService restauranteService, AvaliacaoService avaliacaoService) {
        this.restauranteService = restauranteService;
        this.avaliacaoService = avaliacaoService;
    }

    @GetMapping
    public List<Restaurante> listarTodos() {
        return restauranteService.listarTodos();
    }

    @GetMapping("/{id}")
    public Restaurante buscarPorId(@PathVariable Long id) {
        return restauranteService.buscarPorId(id);
    }

    @PostMapping
    public Restaurante criar(@RequestBody Restaurante restaurante) {
        return restauranteService.criar(restaurante);
    }

    // Endpoint aninhado: Criar avaliação para este restaurante
    @PostMapping("/{id}/avaliacoes")
    public Avaliacao avaliar(@PathVariable Long id, @RequestBody Avaliacao avaliacao) {
        return avaliacaoService.adicionarAvaliacao(id, avaliacao);
    }
}