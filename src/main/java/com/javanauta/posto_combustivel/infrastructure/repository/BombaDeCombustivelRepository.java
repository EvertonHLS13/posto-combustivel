package com.javanauta.posto_combustivel.infrastructure.repository;

import com.javanauta.posto_combustivel.infrastructure.entities.BombasDeCombustivel;
import com.javanauta.posto_combustivel.infrastructure.entities.TiposDeCombustivel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BombaDeCombustivelRepository extends JpaRepository<BombasDeCombustivel, Integer> {
    List<BombasDeCombustivel> id(Integer id);
}
