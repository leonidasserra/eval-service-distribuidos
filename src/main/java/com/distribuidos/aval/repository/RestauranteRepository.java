package com.distribuidos.aval.repository;

import com.distribuidos.aval.entity.Restaurante;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface RestauranteRepository extends JpaRepository<Restaurante, Long> {
}