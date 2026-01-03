package com.distribuidos.aval.service;

import com.distribuidos.aval.entity.Restaurante;
import com.distribuidos.aval.repository.RestauranteRepository;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class RestauranteService {

    private final RestauranteRepository restauranteRepo;

    public RestauranteService(RestauranteRepository restauranteRepo) {
        this.restauranteRepo = restauranteRepo;
    }

    public Restaurante criar(Restaurante r) {
        return restauranteRepo.save(r);
    }

    public List<Restaurante> listarTodos() {
        return restauranteRepo.findAll();
    }

    public Restaurante buscarPorId(Long id) {
        return restauranteRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Restaurante não encontrado"));
    }
    
    // Método auxiliar para ser usado por outros services se necessário
    public void salvar(Restaurante r) {
        restauranteRepo.save(r);
    }
}