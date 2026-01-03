package com.distribuidos.aval.service;

import com.distribuidos.aval.entity.Avaliacao;
import com.distribuidos.aval.entity.Restaurante;
import com.distribuidos.aval.repository.AvaliacaoRepository;
import com.distribuidos.aval.repository.RestauranteRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
// import java.util.UUID; // <--- REMOVA ISSO SE O RESTAURANTE TAMBÉM FOR LONG
// Se o Restaurante ID for UUID, mantenha. Se for Long, mude também.
// Vou assumir que Restaurante ID é Long baseado nos inserts anteriores.

@Service
public class AvaliacaoService {

    private final AvaliacaoRepository avaliacaoRepo;
    private final RestauranteRepository restauranteRepo;

    public AvaliacaoService(AvaliacaoRepository avaliacaoRepo, RestauranteRepository restauranteRepo) {
        this.avaliacaoRepo = avaliacaoRepo;
        this.restauranteRepo = restauranteRepo;
    }

    // Mudei de UUID para Long para bater com o Auth Service
    public List<Avaliacao> listarPorUsuario(Long userId) {
        return avaliacaoRepo.findByUsuarioId(userId);
    }

    @Transactional
    // Ajustei o tipo do restauranteId para Long (confirme se sua entidade Restaurante usa Long ou UUID)
    public Avaliacao adicionarAvaliacao(Long restauranteId, Avaliacao novaAvaliacao) {
        
        Restaurante restaurante = restauranteRepo.findById(restauranteId)
                .orElseThrow(() -> new RuntimeException("Restaurante não encontrado"));
        
        novaAvaliacao.setRestaurante(restaurante);

        // VALIDAÇÃO EXTRA: O erro estava acontecendo porque isso chegava null
        if (novaAvaliacao.getUsuarioId() == null) {
            throw new IllegalArgumentException("O ID do usuário é obrigatório para avaliar!");
        }

        Avaliacao salva = avaliacaoRepo.save(novaAvaliacao);

        atualizarMediaAsync(restauranteId);

        return salva;
    }

    @Async
    public void atualizarMediaAsync(Long restauranteId) {
        try {
            Double media = avaliacaoRepo.obterMediaPorRestaurante(restauranteId);
            if (media != null) {
                Restaurante r = restauranteRepo.findById(restauranteId).orElse(null);
                if (r != null) {
                    r.setMediaAvaliacoes(media);
                    restauranteRepo.save(r);
                }
            }
        } catch (Exception e) {
            System.err.println("Erro ao atualizar média: " + e.getMessage());
        }
    }
}